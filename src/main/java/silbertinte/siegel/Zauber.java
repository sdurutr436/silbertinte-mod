package silbertinte.siegel;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.UUID;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.OwnableEntity;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.block.BonemealSource;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.CactusBlock;
import net.minecraft.world.level.block.CampfireBlock;
import net.minecraft.world.level.block.CandleBlock;
import net.minecraft.world.level.block.FarmlandBlock;
import net.minecraft.world.level.block.SugarCaneBlock;
import net.minecraft.world.level.block.VegetationBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.ForgeHooks;
import org.jspecify.annotations.Nullable;
import silbertinte.Element;
import silbertinte.Entdeckung;
import silbertinte.Rand;
import silbertinte.Registro;
import silbertinte.Siegel;
import silbertinte.Silbertinte;

/** Los hechizos: una tabla por elemento y tres formas (y la huella) que la reutilizan. */
final class Zauber {
    static final double ALCANCE = 24;
    private static final double RADIO = 4;

    /** Que hace un elemento sobre un ser, sobre un bloque y sobre quien lanza. */
    record Efecto(boolean benefico, BiConsumer<@Nullable Player, LivingEntity> ser, BiConsumer<Player, Impacto> bloque,
                  Consumer<Player> propio, SoundEvent sonido) {}

    record Impacto(BlockPos pos, Direction cara) {}

    /** El segundo golpe de {@code doppelt}, a la espera de su tick. */
    private record Pendiente(ServerLevel level, long cuando, Runnable golpe) {}

    private static final List<Pendiente> PENDIENTES = new ArrayList<>();
    static final int REPITE = 20;
    private static final Rand.Kraft NORMAL = Rand.Kraft.de(List.of());

    /** Cada tick del servidor: suelta los segundos golpes que tocan. */
    static void repetir() {
        if (PENDIENTES.isEmpty()) return;
        List<Pendiente> tocan = PENDIENTES.stream().filter(p -> p.level().getGameTime() >= p.cuando()).toList();
        PENDIENTES.removeAll(tocan);
        tocan.forEach(p -> p.golpe().run());
    }

    static void olvidar() {
        PENDIENTES.clear();
        Zwilling.olvidar();
    }

    static void despues(ServerLevel level, Runnable golpe) {
        PENDIENTES.add(new Pendiente(level, level.getGameTime() + REPITE, golpe));
    }


    static Efecto tabla(ServerLevel level, Element e) { return tabla(level, e, NORMAL); }

    static Efecto tabla(ServerLevel level, Element e, Rand.Kraft k) {
        Efecto f = efectos(level, e, k);
        // la tinta mancha al Loescher antes de hacerle nada
        return new Efecto(f.benefico(), (c, t) -> {
            if (t instanceof silbertinte.wesen.Loescher b) b.manchar(e);
            f.ser().accept(c, t);
        }, f.bloque(), f.propio(), f.sonido());
    }

    private static Efecto efectos(ServerLevel level, Element e, Rand.Kraft k) {
        return switch (e) {
            case SILBER -> new Efecto(false,
                (c, t) -> herir(level, c, t, 4, k),
                (c, i) -> {},
                c -> efecto(c, MobEffects.RESISTANCE, 200, 0, k),
                SoundEvents.AMETHYST_BLOCK_CHIME);
            case FEUER -> new Efecto(false,
                (c, t) -> { herir(level, c, t, 3, k); if (!k.sanft()) t.igniteForSeconds(5 * k.duracion()); },
                (c, i) -> { encender(level, c, i.pos(), true); encender(level, c, i.pos().relative(i.cara()), true); },
                c -> { c.clearFire(); c.setTicksFrozen(0); efecto(c, MobEffects.FIRE_RESISTANCE, 600, 0, k); },
                SoundEvents.FIRECHARGE_USE);
            case WASSER -> new Efecto(false,
                (c, t) -> { herir(level, c, t, 2, k); t.clearFire(); empujar(c, t, 0.9, 0.2, k); },
                (c, i) -> { mojar(level, c, i.pos()); mojar(level, c, i.pos().relative(i.cara())); },
                c -> { c.clearFire(); efecto(c, MobEffects.WATER_BREATHING, 900, 0, k); },
                SoundEvents.PLAYER_SPLASH);
            case ERDE -> new Efecto(false,
                (c, t) -> { herir(level, c, t, 2, k); efecto(t, MobEffects.SLOWNESS, 100, 6, k); t.setDeltaMovement(0, Math.min(0, t.getDeltaMovement().y), 0); },
                (c, i) -> abonar(level, c, i.pos(), k),
                c -> efecto(c, MobEffects.RESISTANCE, 300, 1, k),
                SoundEvents.GRAVEL_BREAK);
            case WIND -> new Efecto(false,
                (c, t) -> { herir(level, c, t, 1, k); empujar(c, t, 1.8, 0.7, k); },
                (c, i) -> {},
                c -> {
                    efecto(c, MobEffects.SPEED, 300, 1, k);
                    efecto(c, MobEffects.JUMP_BOOST, 300, 1, k);
                    efecto(c, MobEffects.SLOW_FALLING, 300, 0, k);
                },
                SoundEvents.BREEZE_WIND_CHARGE_BURST.value());
            case LICHT -> new Efecto(false,
                (c, t) -> { herir(level, c, t, t.isInvertedHealAndHarm() ? 7 : 2, k); efecto(t, MobEffects.GLOWING, 300, 0, k); },
                (c, i) -> alumbrar(level, c, i.pos().relative(i.cara())),
                c -> { efecto(c, MobEffects.NIGHT_VISION, 900, 0, k); alumbrar(level, c, c.blockPosition().above()); },
                SoundEvents.BEACON_ACTIVATE);
            case ORDNUNG -> new Efecto(true,
                (c, t) -> serenar(t),
                (c, i) -> ordenar(level, c, i.pos()),
                Zauber::serenar,
                SoundEvents.BELL_RESONATE);
            case ZERFALL -> new Efecto(false,
                (c, t) -> { herir(level, c, t, 2, k); if (!k.sanft()) efecto(t, MobEffects.WITHER, 120, 1, k); },
                (c, i) -> { marchitar(level, c, i.pos(), k); marchitar(level, c, i.pos().relative(i.cara()), k); },
                c -> efecto(c, MobEffects.INVISIBILITY, 300, 0, k),
                SoundEvents.WITHER_SHOOT);
            case BLITZ -> new Efecto(false,
                (c, t) -> { rayo(level, t.position(), k); herir(level, c, t, 7, k); },
                (c, i) -> rayo(level, Vec3.atBottomCenterOf(i.pos().relative(i.cara())), k),
                c -> { efecto(c, MobEffects.SPEED, 200, 2, k); efecto(c, MobEffects.HASTE, 200, 1, k); },
                SoundEvents.LIGHTNING_BOLT_THUNDER);
            case FROST -> new Efecto(false,
                (c, t) -> { herir(level, c, t, 3, k); if (!k.sanft()) t.setTicksFrozen(t.getTicksRequiredToFreeze() + Math.round(160 * k.duracion())); efecto(t, MobEffects.SLOWNESS, 100, 2, k); },
                (c, i) -> { congelar(level, c, i.pos()); congelar(level, c, i.pos().relative(i.cara())); },
                c -> {
                    c.clearFire();
                    int r = Math.round(2 * k.radio());
                    for (BlockPos p : BlockPos.betweenClosed(c.blockPosition().offset(-r, -1, -r), c.blockPosition().offset(r, -1, r)))
                        congelar(level, c, p);
                },
                SoundEvents.GLASS_BREAK);
            case METALL -> new Efecto(false,
                (c, t) -> { herir(level, c, t, 6, k); empujar(c, t, 0.6, 0.1, k); },
                (c, i) -> picar(level, c, i.pos(), k),
                c -> efecto(c, MobEffects.ABSORPTION, 600, 1, k),
                SoundEvents.ANVIL_LAND);
            case LEBEN -> new Efecto(true,
                (c, t) -> { if (t.isInvertedHealAndHarm()) herir(level, c, t, 6, k); else t.heal(6 * k.fuerza()); },
                (c, i) -> abonar(level, c, i.pos(), k),
                c -> { c.heal(6 * k.fuerza()); efecto(c, MobEffects.REGENERATION, 100, 0, k); },
                SoundEvents.BONE_MEAL_USE);
            case LEERE -> new Efecto(false,
                (c, t) -> { herir(level, c, t, 3, k); if (!k.sanft()) efecto(t, MobEffects.LEVITATION, 50, 0, k); },
                (c, i) -> saltarA(level, c, Vec3.atBottomCenterOf(i.pos().relative(i.cara()))),
                c -> avanzar(level, c, 8 * k.alcance()),
                SoundEvents.ENDERMAN_TELEPORT);
            case ZEIT -> new Efecto(false,
                (c, t) -> {
                    efecto(t, MobEffects.SLOWNESS, 200, 3, k);
                    efecto(t, MobEffects.WEAKNESS, 200, 0, k);
                    if (t instanceof AgeableMob joven && joven.isBaby()) joven.setAge(0);
                },
                (c, i) -> acelerar(level, c, i.pos(), k),
                c -> { efecto(c, MobEffects.SPEED, 300, 0, k); efecto(c, MobEffects.HASTE, 300, 1, k); },
                SoundEvents.AMETHYST_BLOCK_CHIME);
        };
    }

    /** Lanza un sello de hechizo. Devuelve false si no se pudo (huella sin suelo, sello de golem). */
    static boolean lanzar(ServerLevel level, Player c, Siegel forma, Element e) { return lanzar(level, c, forma, e, List.of()); }

    static boolean lanzar(ServerLevel level, Player c, Siegel forma, Element e, List<Rand> marcas) {
        Rand.Kraft k = Rand.Kraft.de(marcas);
        if (forma == Siegel.SPUR) {
            // La huella no se repite al pintarla, sino al saltar.
            Vec3 ojos = c.getEyePosition();
            var choque = level.clip(new ClipContext(ojos, ojos.add(c.getLookAngle().scale(c.blockInteractionRange() * k.alcance())),
                ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, c));
            return choque.getType() != HitResult.Type.MISS
                && ponerHuella(level, c, choque.getBlockPos(), choque.getDirection(), e, marcas);
        }
        if (!golpe(level, c, forma, e, marcas)) return false;
        if (k.repite()) despues(level, () -> {
            // Si quien lanzo ya no esta, no hay segundo golpe.
            if (!c.isRemoved() && c.isAlive() && c.level() == level) golpe(level, c, forma, e, marcas);
        });
        return true;
    }

    private static boolean golpe(ServerLevel level, Player c, Siegel forma, Element e, List<Rand> marcas) {
        Rand.Kraft k = Rand.Kraft.de(marcas);
        Efecto ef = tabla(level, e, k);
        Vec3 ojos = c.getEyePosition(), fin = ojos.add(c.getLookAngle().scale(ALCANCE * k.alcance()));
        switch (forma) {
            case PFEIL -> {
                ClipContext.Fluid fluido = e == Element.FROST ? ClipContext.Fluid.SOURCE_ONLY : ClipContext.Fluid.NONE;
                var choque = level.clip(new ClipContext(ojos, fin, ClipContext.Block.OUTLINE, fluido, c));
                if (choque.getType() != HitResult.Type.MISS) fin = choque.getLocation();
                LivingEntity diana = null;
                double cerca = Double.MAX_VALUE;
                for (LivingEntity t : level.getEntitiesOfClass(LivingEntity.class, new AABB(ojos, fin).inflate(1), t -> puedeAfectar(c, t, ef.benefico()))) {
                    var punto = t.getBoundingBox().inflate(0.3).clip(ojos, fin);
                    if (punto.isPresent() && punto.get().distanceToSqr(ojos) < cerca) {
                        cerca = punto.get().distanceToSqr(ojos);
                        diana = t;
                        fin = punto.get();
                    }
                }
                if (!k.still()) estela(level, e, ojos.add(0, -0.2, 0), fin);
                if (Zwilling.cruzar(level, c, ojos, fin, e, marcas)) break;
                var alcanzados = new LinkedHashSet<LivingEntity>();
                if (diana != null) alcanzados.add(diana);
                // Con breit tambien cae lo que hay junto al punto de impacto.
                if (k.radio() > 1) alcanzados.addAll(level.getEntitiesOfClass(LivingEntity.class,
                    new AABB(fin, fin).inflate(2 * (k.radio() - 1)), t -> puedeAfectar(c, t, ef.benefico())));
                alcanzados.forEach(t -> ef.ser().accept(c, t));
                if (diana == null && choque.getType() != HitResult.Type.MISS)
                    ef.bloque().accept(c, new Impacto(choque.getBlockPos(), choque.getDirection()));
            }
            case BLUETE -> {
                double radio = RADIO * k.radio();
                for (LivingEntity t : level.getEntitiesOfClass(LivingEntity.class, c.getBoundingBox().inflate(radio, 2, radio), t -> puedeAfectar(c, t, ef.benefico())))
                    ef.ser().accept(c, t);
                // El vacio y el rayo actuan en un solo punto: no se repiten por bloque.
                if (e != Element.LEERE && e != Element.BLITZ) {
                    BlockPos centro = c.blockPosition();
                    int r = Math.round(3 * k.radio());
                    for (BlockPos p : BlockPos.betweenClosed(centro.offset(-r, 0, -r), centro.offset(r, 1, r)))
                        ef.bloque().accept(c, new Impacto(p.immutable(), Direction.UP));
                    // El suelo solo se moja, hiela o abona: nada de cavar bajo los pies.
                    if (e == Element.WASSER || e == Element.FROST || e == Element.ERDE || e == Element.LEBEN || e == Element.ZEIT)
                        for (BlockPos p : BlockPos.betweenClosed(centro.offset(-r, -1, -r), centro.offset(r, -1, r)))
                            ef.bloque().accept(c, new Impacto(p.immutable(), Direction.UP));
                }
                for (int i = 0; i < 48 && !k.still(); i++) {
                    double a = i * Math.PI / 24;
                    polvo(level, e, c.position().add(Math.cos(a) * radio * 0.8, 0.3, Math.sin(a) * radio * 0.8), 2);
                }
            }
            case MANTEL -> {
                ef.propio().accept(c);
                for (int i = 0; i < 32 && !k.still(); i++) {
                    double a = i * Math.PI / 8;
                    polvo(level, e, c.position().add(Math.cos(a) * 0.6, i / 16.0, Math.sin(a) * 0.6), 1);
                }
            }
            default -> { return false; }
        }
        if (!k.still()) level.playSound(null, c.getX(), c.getY(), c.getZ(), ef.sonido(), SoundSource.PLAYERS, 0.7F, 1.2F);
        return true;
    }

    /** Pinta la huella sobre la cara de arriba de un bloque firme. */
    static boolean ponerHuella(ServerLevel level, Player p, BlockPos bloque, Direction cara, Element e) {
        return ponerHuella(level, p, bloque, cara, e, List.of());
    }

    static boolean ponerHuella(ServerLevel level, Player p, BlockPos bloque, Direction cara, Element e, List<Rand> marcas) {
        BlockPos pos = bloque.above();
        BlockState huella = Siegelkunst.spur.get().defaultBlockState().setValue(SpurBlock.ELEMENTO, e);
        if (cara != Direction.UP || !puede(level, p, pos) || !level.getBlockState(pos).canBeReplaced()
            || !level.getFluidState(pos).isEmpty() || !huella.canSurvive(level, pos)) return false;
        level.setBlockAndUpdate(pos, huella);
        if (level.getBlockEntity(pos) instanceof SpurEntidad be) {
            be.duenio = p.getUUID();
            be.marcas = marcas;
            be.setChanged();
        }
        if (!marcas.contains(Rand.STILL)) level.playSound(null, pos, SoundEvents.AMETHYST_BLOCK_CHIME, SoundSource.BLOCKS, 1, 0.8F);
        Entdeckung.descubrir(p, "spur");
        return true;
    }

    /** La huella salta. Devuelve false si quien la pisa no la dispara (su duenio, mascotas, golems). */
    static boolean saltar(ServerLevel level, @Nullable UUID duenio, LivingEntity pisa, Element e) {
        return saltar(level, duenio, pisa, e, List.of());
    }

    static boolean saltar(ServerLevel level, @Nullable UUID duenio, LivingEntity pisa, Element e, List<Rand> marcas) {
        Rand.Kraft k = Rand.Kraft.de(marcas);
        if (!golpeHuella(level, duenio, pisa, e, k)) return false;
        if (k.repite()) despues(level, () -> {
            if (pisa.isAlive() && pisa.level() == level) golpeHuella(level, duenio, pisa, e, k);
        });
        return true;
    }

    private static boolean golpeHuella(ServerLevel level, @Nullable UUID duenio, LivingEntity pisa, Element e, Rand.Kraft k) {
        if (propio(duenio, pisa)) return false;
        Player c = duenio == null ? null : level.getPlayerByUUID(duenio);
        Efecto ef = tabla(level, e, k);
        if (c != null && !puedeAfectar(c, pisa, ef.benefico())) return false;
        ef.ser().accept(c, pisa);
        if (k.radio() > 1)
            for (LivingEntity t : level.getEntitiesOfClass(LivingEntity.class, pisa.getBoundingBox().inflate(2 * (k.radio() - 1)),
                    t -> t != pisa && t.isAlive() && !propio(duenio, t) && (c == null || puedeAfectar(c, t, ef.benefico()))))
                ef.ser().accept(c, t);
        if (!k.still()) {
            for (int i = 0; i < 24; i++) polvo(level, e, pisa.position().add(0, i / 12.0, 0), 3);
            level.playSound(null, pisa.blockPosition(), ef.sonido(), SoundSource.BLOCKS, 0.7F, 1.2F);
        }
        return true;
    }

    /** El propio lanzador, sus mascotas, los golems y los soportes de armadura. */
    private static boolean propio(@Nullable UUID duenio, LivingEntity t) {
        // los golems y los Kleckslinge son de casa; el Loescher no
        if (t instanceof ArmorStand || !(t instanceof net.minecraft.world.entity.monster.Enemy) && BuiltInRegistries.ENTITY_TYPE.getKey(t.getType()).getNamespace().equals(Silbertinte.ID)) return true;
        if (duenio == null) return false;
        return t.getUUID().equals(duenio)
            || t instanceof OwnableEntity m && m.getOwnerReference() != null && m.getOwnerReference().getUUID().equals(duenio);
    }

    static boolean puedeAfectar(Player c, LivingEntity t, boolean benefico) {
        if (t == c || !t.isAlive() || t.isSpectator() || t instanceof ArmorStand) return false;
        if (benefico) return true;
        return !propio(c.getUUID(), t) && !c.isAlliedTo(t) && !(t instanceof Player otro && !c.canHarmPlayer(otro));
    }

    private static void herir(ServerLevel level, @Nullable Player c, LivingEntity t, float base, Rand.Kraft k) {
        if (k.sanft()) return;
        float cuanto = base * k.fuerza();
        t.hurtServer(level, c == null ? level.damageSources().magic() : level.damageSources().indirectMagic(c, c), cuanto);
    }

    private static void efecto(LivingEntity t, Holder<MobEffect> cual, int ticks, int nivel, Rand.Kraft k) {
        t.addEffect(new MobEffectInstance(cual, Math.round(ticks * k.duracion()), Math.max(0, Math.round((nivel + 1) * k.fuerza()) - 1),
            false, !k.still(), true));
    }

    private static void serenar(LivingEntity t) {
        t.removeAllEffects();
        t.clearFire();
        t.setTicksFrozen(0);
    }

    private static void empujar(@Nullable Player c, LivingEntity t, double base, double arriba, Rand.Kraft k) {
        double fuerza = base * k.fuerza();
        Vec3 d = c == null ? Vec3.ZERO : t.position().subtract(c.position()).multiply(1, 0, 1).normalize().scale(fuerza);
        t.push(d.x, arriba, d.z);
        t.syncVelocity = true;
    }

    private static boolean puede(ServerLevel level, Player c, BlockPos pos) {
        return c.mayBuild() && level.mayInteract(c, pos);
    }

    /** Para romper o sustituir un bloque se avisa ademas a las protecciones de Forge. */
    private static boolean puedeRomper(ServerLevel level, Player c, BlockPos pos) {
        return puede(level, c, pos)
            && !(c instanceof ServerPlayer sp && ForgeHooks.onBlockBreakEvent(level, sp.gameMode(), sp, pos) == -1);
    }

    private static void encender(ServerLevel level, Player c, BlockPos pos, boolean si) {
        BlockState s = level.getBlockState(pos);
        if ((s.getBlock() instanceof CampfireBlock || s.getBlock() instanceof CandleBlock) && puede(level, c, pos)
            && s.getValue(BlockStateProperties.LIT) != si && level.getFluidState(pos).isEmpty())
            level.setBlockAndUpdate(pos, s.setValue(BlockStateProperties.LIT, si));
    }

    private static void mojar(ServerLevel level, Player c, BlockPos pos) {
        BlockState s = level.getBlockState(pos);
        encender(level, c, pos, false);
        if (!puede(level, c, pos)) return;
        if (s.is(BlockTags.FIRE)) level.removeBlock(pos, false);
        else if (s.getBlock() instanceof FarmlandBlock) level.setBlockAndUpdate(pos, s.setValue(FarmlandBlock.MOISTURE, 7));
    }

    private static void abonar(ServerLevel level, Player c, BlockPos pos, Rand.Kraft k) {
        BlockState s = level.getBlockState(pos);
        if (s.getBlock() instanceof BonemealableBlock b && puede(level, c, pos)
            && b.isValidBonemealTarget(level, pos, s, BonemealSource.INTERACTION)) {
            if (b.isBonemealSuccess(level, level.getRandom(), pos, s, BonemealSource.INTERACTION))
                b.performBonemeal(level, level.getRandom(), pos, s, BonemealSource.INTERACTION);
            if (!k.still()) level.levelEvent(1505, pos, 8);
        }
    }

    private static void acelerar(ServerLevel level, Player c, BlockPos pos, Rand.Kraft k) {
        Block b = level.getBlockState(pos).getBlock();
        if (!(b instanceof VegetationBlock || b instanceof CactusBlock || b instanceof SugarCaneBlock) || !puede(level, c, pos)) return;
        for (int i = 0; i < 40; i++) {
            BlockState s = level.getBlockState(pos);
            if (!s.is(b) || !s.isRandomlyTicking()) break;
            s.randomTick(level, pos, level.getRandom());
        }
        if (!k.still()) level.levelEvent(1505, pos, 8);
    }

    /** Luz invisible: se quita poniendo cualquier bloque encima. */
    private static void alumbrar(ServerLevel level, Player c, BlockPos pos) {
        if (level.getBlockState(pos).isAir() && puede(level, c, pos)) level.setBlockAndUpdate(pos, Blocks.LIGHT.defaultBlockState());
    }

    private static void ordenar(ServerLevel level, Player c, BlockPos pos) {
        BlockState s = level.getBlockState(pos);
        Block limpio = s.is(Blocks.CRACKED_STONE_BRICKS) || s.is(Blocks.MOSSY_STONE_BRICKS) ? Blocks.STONE_BRICKS
            : s.is(Blocks.MOSSY_COBBLESTONE) ? Blocks.COBBLESTONE : null;
        if (limpio != null && puedeRomper(level, c, pos)) level.setBlockAndUpdate(pos, limpio.defaultBlockState());
    }

    private static void marchitar(ServerLevel level, Player c, BlockPos pos, Rand.Kraft k) {
        if (k.sanft()) return;
        BlockState s = level.getBlockState(pos);
        if ((s.is(Blocks.SHORT_GRASS) || s.is(Blocks.TALL_GRASS) || s.is(Blocks.FERN) || s.is(BlockTags.FLOWERS) && s.getBlock() instanceof VegetationBlock)
            && puedeRomper(level, c, pos)) romper(level, c, pos, false, k);
    }

    private static void romper(ServerLevel level, Player c, BlockPos pos, boolean suelta, Rand.Kraft k) {
        if (!k.still()) level.destroyBlock(pos, suelta, c);
        else { // destroyBlock suena y salpica
            BlockState s = level.getBlockState(pos);
            if (suelta) Block.dropResources(s, level, pos, null, c, ItemStack.EMPTY);
            level.removeBlock(pos, false);
        }
    }

    private static void rayo(ServerLevel level, Vec3 donde, Rand.Kraft k) {
        if (k.still()) return;
        LightningBolt r = EntityTypes.LIGHTNING_BOLT.create(level, EntitySpawnReason.TRIGGERED);
        if (r == null) return;
        r.setPos(donde);
        r.setVisualOnly(true);
        level.addFreshEntity(r);
    }

    private static void congelar(ServerLevel level, Player c, BlockPos pos) {
        BlockState s = level.getBlockState(pos);
        if (s.is(Blocks.WATER) && s.getFluidState().isSourceOfType(Fluids.WATER) && puede(level, c, pos))
            level.setBlockAndUpdate(pos, Blocks.ICE.defaultBlockState());
    }

    /** Solo terreno natural blando: nunca obra, cofres ni bloques irrompibles. */
    static boolean blando(ServerLevel level, BlockPos pos) {
        BlockState s = level.getBlockState(pos);
        float dureza = s.getDestroySpeed(level, pos);
        return dureza >= 0 && dureza <= 1.5F && !s.hasBlockEntity()
            && (s.is(BlockTags.MINEABLE_WITH_SHOVEL) || s.is(BlockTags.BASE_STONE_OVERWORLD));
    }

    private static void picar(ServerLevel level, Player c, BlockPos pos, Rand.Kraft k) {
        if (!k.sanft() && blando(level, pos) && puedeRomper(level, c, pos)) romper(level, c, pos, true, k);
    }

    /** Teletransporta solo a un hueco libre, sin liquidos y con suelo cerca. */
    static boolean saltarA(ServerLevel level, Player c, Vec3 destino) {
        AABB caja = c.getDimensions(c.getPose()).makeBoundingBox(destino);
        BlockPos pies = BlockPos.containing(destino);
        if (!level.getWorldBorder().isWithinBounds(pies) || !level.noCollision(c, caja) || level.containsAnyLiquid(caja)) return false;
        for (int i = 0; i <= 3; i++) {
            BlockPos abajo = pies.below(i);
            BlockState s = level.getBlockState(abajo);
            if (s.is(Blocks.LAVA) || s.is(Blocks.MAGMA_BLOCK) || s.is(BlockTags.FIRE) || s.is(BlockTags.CAMPFIRES)) return false;
            if (!s.getCollisionShape(level, abajo).isEmpty()) {
                c.teleportTo(destino.x, destino.y, destino.z);
                c.resetFallDistance();
                return true;
            }
        }
        return false;
    }

    /** Hasta {@code largo} bloques hacia donde se mira, sin atravesar paredes. */
    private static void avanzar(ServerLevel level, Player c, double largo) {
        Vec3 mira = c.getLookAngle(), ojos = c.getEyePosition();
        var choque = level.clip(new ClipContext(ojos, ojos.add(mira.scale(largo)), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, c));
        double tope = choque.getType() == HitResult.Type.MISS ? largo : choque.getLocation().distanceTo(ojos) - 0.5;
        for (double d = tope; d >= 1; d -= 0.5)
            if (saltarA(level, c, c.position().add(mira.scale(d)))) return;
    }

    static void polvo(ServerLevel level, Element e, Vec3 p, int cuantos) {
        level.sendParticles(new DustParticleOptions(e.color, 1.2F), p.x, p.y, p.z, cuantos, 0.08, 0.08, 0.08, 0);
    }

    private static void estela(ServerLevel level, Element e, Vec3 de, Vec3 a) {
        int pasos = (int) (de.distanceTo(a) * 3) + 1;
        for (int i = 2; i <= pasos; i++) polvo(level, e, de.lerp(a, (double) i / pasos), 1);
    }

    private Zauber() {}
}
