package silbertinte.wesen;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundBlockUpdatePacket;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.util.Mth;
import net.minecraft.world.BossEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;
import silbertinte.Element;
import silbertinte.Registro;
import silbertinte.siegel.Zwilling;

/**
 * El Borrador. Es una hoja en blanco: en blanco casi no se le puede herir. Cada tinta lo mancha y lo deja al
 * descubierto, pero la misma dos veces seguidas se la limpia. Mancharlo mientras se prepara para borrar lo deja aturdido.
 */
public class Loescher extends Monster {
    /** Lo que esta haciendo, y cuantos ticks dura. */
    public enum Akt {
        NADA(0), SALIR(60), GOLPE(20), TRAZO(32), BORRAR(50), ATURDIDO(70);

        public final int dura;

        Akt(int dura) { this.dura = dura; }
    }

    private static final EntityDataAccessor<Integer> AKT = SynchedEntityData.defineId(Loescher.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> MANCHA = SynchedEntityData.defineId(Loescher.class, EntityDataSerializers.INT);
    static final int MANCHADO = 200;
    static final double RADIO = 12, LARGO = 18;
    /** Lo que tarda el suelo en recuperar el color, y sin nadie cerca, el en marcharse. */
    private static final int BLANCO = 300, PACIENCIA = 1200;
    private static final DustParticleOptions TIZA = new DustParticleOptions(0xFFFFFF, 1.6F);

    private final ServerBossEvent barra = new ServerBossEvent(Mth.createInsecureUUID(random), getDisplayName(), BossEvent.BossBarColor.WHITE, BossEvent.BossBarOverlay.NOTCHED_6);
    /** Suelo que los jugadores ven en blanco, y hasta cuando. El mundo de verdad no cambia. */
    private final Map<BlockPos, Integer> blanco = new LinkedHashMap<>();
    /** Papeles que ha borrado: al vencerlo vuelven con su dibujo. */
    private final List<ItemStack> borrados = new ArrayList<>();
    private List<Element> llamada = List.of();
    private @Nullable Element ultima;
    private int pasado, manchado, descanso = 30, golpes, solo;
    private Vec3 rumbo = Vec3.ZERO;

    public Loescher(EntityType<? extends Loescher> tipo, Level level) {
        super(tipo, level);
        xpReward = 500;
        setPersistenceRequired();
    }

    static AttributeSupplier.Builder atributos() {
        return createMonsterAttributes().add(Attributes.MAX_HEALTH, 160).add(Attributes.ATTACK_DAMAGE, 9).add(Attributes.MOVEMENT_SPEED, .27)
            .add(Attributes.KNOCKBACK_RESISTANCE, 1).add(Attributes.FOLLOW_RANGE, 40).add(Attributes.STEP_HEIGHT, 1.5).add(Attributes.SAFE_FALL_DISTANCE, 64);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        targetSelector.addGoal(1, new HurtByTargetGoal(this));
        targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, false));
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder b) {
        super.defineSynchedData(b);
        b.define(AKT, 0);
        b.define(MANCHA, -1);
    }

    public Akt akt() { return Akt.values()[Mth.clamp(entityData.get(AKT), 0, Akt.values().length - 1)]; }

    /** El color que lleva encima, o null si esta en blanco. */
    public @Nullable Element mancha() { return entityData.get(MANCHA) < 0 ? null : Element.de(entityData.get(MANCHA)); }

    /** De 0 a 1, cuanto lleva de lo que esta haciendo. */
    public float avance(float parcial) { return akt().dura == 0 ? 0 : Math.min(1, (pasado + parcial) / akt().dura); }

    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> que) {
        super.onSyncedDataUpdated(que);
        if (AKT.equals(que)) pasado = 0;
    }

    void poner(Akt a) {
        entityData.set(AKT, a.ordinal());
        pasado = 0;
        if (a != Akt.NADA) getNavigation().stop();
    }

    /** Sale del papel, tirando de las cuatro tintas que lo han llamado. */
    void llamar(List<Element> tintas) {
        llamada = tintas;
        poner(Akt.SALIR);
        playSound(SoundEvents.WARDEN_EMERGE, 2, 1.5F);
    }

    // ---------- tinta ----------

    /** Le cae tinta de un sello o de un golem. */
    public void manchar(Element e) {
        if (!(level() instanceof ServerLevel l) || akt() == Akt.SALIR || !isAlive()) return;
        if (e == ultima) { // esa ya sabe borrarla, salvo que sea el mismo hechizo, o su eco doppelt
            if (manchado > MANCHADO - 25) return;
            manchado = 0;
            entityData.set(MANCHA, -1);
            l.sendParticles(ParticleTypes.WHITE_ASH, getX(), getY() + 2, getZ(), 40, .6, 1, .6, 0);
            playSound(SoundEvents.BRUSH_GENERIC, 1.5F, .7F);
            return;
        }
        ultima = e;
        manchado = MANCHADO;
        entityData.set(MANCHA, e.ordinal());
        l.sendParticles(new DustParticleOptions(e.color, 2), getX(), getY() + 2, getZ(), 30, .6, .9, .6, 0);
        playSound(SoundEvents.SLIME_SQUISH, 1.5F, .8F);
        if (akt() == Akt.BORRAR) {
            poner(Akt.ATURDIDO);
            playSound(SoundEvents.SHIELD_BREAK.value(), 2, .7F);
        }
    }

    /** Solo para las pruebas: pasan n ticks de tinta. */
    void secar(int n) { manchado -= n; }

    @Override
    public boolean hurtServer(ServerLevel l, DamageSource s, float cuanto) {
        if (!s.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) {
            if (akt() == Akt.SALIR) return false;
            // manchado, un sello le hace el triple: se le vence dibujando
            cuanto *= (manchado == 0 ? .25F : s.is(DamageTypes.INDIRECT_MAGIC) || s.is(DamageTypes.MAGIC) ? 3 : 1) * (akt() == Akt.ATURDIDO ? 1.5F : 1);
        }
        return super.hurtServer(l, s, cuanto);
    }

    // ---------- combate ----------

    @Override
    protected void customServerAiStep(ServerLevel l) {
        super.customServerAiStep(l);
        barra.setProgress(getHealth() / getMaxHealth());
        if (manchado > 0 && --manchado == 0) entityData.set(MANCHA, -1);
        repintar(l, false);
        if (tickCount % 5 == 0 && akt() != Akt.SALIR) blanquear(l, blockPosition(), 2);
        switch (akt()) {
            case NADA -> acechar(l);
            case SALIR -> {
                for (int i = 0; i < llamada.size(); i++) { // la tinta de las huellas corre hacia el centro
                    Vec3 de = position().add(Vec3.atLowerCornerOf(Direction.from2DDataValue(i).getUnitVec3i()).scale(2));
                    Vec3 p = de.lerp(position(), pasado % 20 / 20.0);
                    l.sendParticles(new DustParticleOptions(llamada.get(i).color, 1.5F), p.x, p.y + .1, p.z, 3, .08, .02, .08, 0);
                }
                if (pasado % 3 == 0) hojas(l, 3);
                if (pasado == Akt.SALIR.dura - 1) blanquear(l, blockPosition(), 6);
            }
            case GOLPE -> { if (pasado == 9) golpear(l); }
            case TRAZO -> {
                if (pasado < 15 && pasado % 2 == 0)
                    for (double d = 1; d < LARGO; d += .7) l.sendParticles(TIZA, getX() + rumbo.x * d, getY() + .15, getZ() + rumbo.z * d, 1, .05, 0, .05, 0);
                if (pasado == 15) trazar(l);
            }
            case BORRAR -> {
                if (pasado % 2 == 0)
                    for (int i = 0; i < 40; i++) {
                        double g = i * Math.TAU / 40, r = RADIO * Math.min(1, pasado / 25.0);
                        l.sendParticles(TIZA, getX() + Math.cos(g) * r, getY() + .15, getZ() + Math.sin(g) * r, 1, .05, .05, .05, 0);
                    }
                if (pasado == Akt.BORRAR.dura - 1) borrar(l);
            }
            case ATURDIDO -> { if (pasado % 4 == 0) hojas(l, 2); }
        }
        if (akt() != Akt.NADA && ++pasado >= akt().dura) poner(Akt.NADA);
        solo = l.hasNearbyAlivePlayer(getX(), getY(), getZ(), 48) ? 0 : solo + 1;
        if (solo > PACIENCIA) { // nadie a quien borrar: se va, y deja la hoja con la que lo llamaron
            spawnAtLocation(l, new ItemStack(Registro.objeto("leeres_blatt")));
            discard();
        }
    }

    private boolean furioso() { return getHealth() < getMaxHealth() / 2; }

    private void acechar(ServerLevel l) {
        LivingEntity t = getTarget();
        if (t == null) return;
        getLookControl().setLookAt(t, 30, 30);
        if (tickCount % 5 == 0) getNavigation().moveTo(t, furioso() ? 1.25 : 1);
        if (--descanso > 0) return;
        double d = distanceTo(t);
        rumbo = t.position().subtract(position()).multiply(1, 0, 1).normalize();
        if (golpes >= (furioso() ? 3 : 4) && d < RADIO) {
            golpes = 0;
            poner(Akt.BORRAR);
            playSound(SoundEvents.ILLUSIONER_PREPARE_BLINDNESS, 2.5F, .6F);
        } else if (d < 3.8) {
            poner(Akt.GOLPE);
        } else if (d < LARGO && hasLineOfSight(t)) {
            poner(Akt.TRAZO);
            playSound(SoundEvents.BRUSH_SAND, 2.5F, .5F);
        } else return;
        setYRot((float) (Mth.atan2(rumbo.z, rumbo.x) * Mth.RAD_TO_DEG) - 90);
        setYHeadRot(getYRot());
        if (akt() != Akt.BORRAR) golpes++;
        descanso = furioso() ? 12 : 26;
    }

    /** A quien ataca: a cualquiera que no sea un monstruo. */
    private List<LivingEntity> victimas(ServerLevel l, double r) {
        return l.getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(r, 2, r), e -> e != this && !(e instanceof Enemy) && e.isAlive() && !e.isSpectator());
    }

    private void golpear(ServerLevel l) {
        playSound(SoundEvents.PLAYER_ATTACK_SWEEP, 2, .5F);
        for (LivingEntity e : victimas(l, 3)) {
            Vec3 v = e.position().subtract(position()).multiply(1, 0, 1);
            if (v.length() > 4.2 || v.normalize().dot(rumbo) < .1) continue;
            doHurtTarget(l, e);
            e.knockback(1.4, -v.x, -v.z, damageSources().mobAttack(this), 9);
        }
    }

    private void trazar(ServerLevel l) {
        playSound(SoundEvents.BRUSH_GENERIC, 3, .5F);
        for (LivingEntity e : victimas(l, LARGO)) {
            Vec3 v = e.position().subtract(position()).multiply(1, 0, 1);
            double d = Mth.clamp(v.dot(rumbo), 0, LARGO);
            if (v.subtract(rumbo.scale(d)).length() > 1.2 + e.getBbWidth() / 2) continue;
            e.hurtServer(l, damageSources().mobAttack(this), 8);
            e.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 40, 1));
        }
        for (double d = 1; d < LARGO; d++) {
            BlockPos p = BlockPos.containing(position().add(rumbo.scale(d)));
            blanquear(l, p, 1);
            l.sendParticles(ParticleTypes.CLOUD, p.getX() + .5, getY() + .3, p.getZ() + .5, 3, .3, .1, .3, .02);
        }
    }

    /** Borra las huellas del suelo, las estelas del aire y un sello de la barra de cada jugador. */
    void borrar(ServerLevel l) {
        playSound(SoundEvents.WARDEN_SONIC_BOOM, 2, 1.6F);
        int r = (int) RADIO;
        blanquear(l, blockPosition(), r);
        Block spur = Registro.bloque("spur");
        for (BlockPos p : BlockPos.betweenClosed(blockPosition().offset(-r, -3, -r), blockPosition().offset(r, 3, r)))
            if (l.getBlockState(p).is(spur)) l.removeBlock(p, false);
        Zwilling.olvidar();
        for (ServerPlayer p : l.getPlayers(p -> p.isAlive() && !p.isSpectator() && distanceTo(p) < RADIO)) {
            borrarPapel(p);
            if (furioso()) borrarPapel(p);
            p.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 30));
        }
    }

    private void borrarPapel(Player p) {
        List<Integer> escritos = new ArrayList<>();
        for (int i = 0; i < Inventory.getSelectionSize(); i++) if (dibujado(p.getInventory().getItem(i))) escritos.add(i);
        if (dibujado(p.getOffhandItem())) escritos.add(Inventory.SLOT_OFFHAND);
        if (escritos.isEmpty()) return;
        int i = escritos.get(random.nextInt(escritos.size()));
        ItemStack s = p.getInventory().getItem(i);
        p.sendOverlayMessage(Component.translatable("silbertinte.loescher.borra", s.getHoverName()));
        borrados.add(s.copy());
        p.getInventory().setItem(i, new ItemStack(Items.PAPER, s.getCount()));
    }

    private static boolean dibujado(ItemStack s) { return s.is(Registro.objeto("siegelpapier")) && s.has(Registro.SIEGEL.get()); }

    // ---------- el mundo en blanco ----------

    /** Ensena en blanco el suelo que pisa. Solo se lo cuenta a los clientes: nada cambia de verdad. */
    private void blanquear(ServerLevel l, BlockPos centro, int r) {
        for (int x = -r; x <= r; x++)
            for (int z = -r; z <= r; z++) {
                if (x * x + z * z > r * r + 1) continue;
                BlockPos.MutableBlockPos p = centro.offset(x, 1, z).mutable();
                for (int i = 0; i < 5 && !l.getBlockState(p).isSolidRender(); i++) p.move(Direction.DOWN);
                BlockState s = l.getBlockState(p);
                if (!s.isSolidRender() || s.hasBlockEntity()) continue;
                pintar(l, p.immutable(), Blocks.CONCRETE.pick(net.minecraft.world.item.DyeColor.WHITE).defaultBlockState());
                BlockState planta = l.getBlockState(p.move(Direction.UP));
                if (!planta.isAir() && planta.getCollisionShape(l, p).isEmpty() && planta.getFluidState().isEmpty() && !planta.hasBlockEntity()) pintar(l, p.immutable(), Blocks.AIR.defaultBlockState());
            }
    }

    private void pintar(ServerLevel l, BlockPos p, BlockState s) {
        if (blanco.remove(p) == null) mandar(l, new ClientboundBlockUpdatePacket(p, s));
        blanco.put(p, tickCount + BLANCO);
    }

    private void repintar(ServerLevel l, boolean todo) {
        for (Iterator<Map.Entry<BlockPos, Integer>> i = blanco.entrySet().iterator(); i.hasNext(); ) {
            Map.Entry<BlockPos, Integer> e = i.next();
            if (!todo && e.getValue() > tickCount) return; // van por orden
            mandar(l, new ClientboundBlockUpdatePacket(l, e.getKey()));
            i.remove();
        }
    }

    private void mandar(ServerLevel l, ClientboundBlockUpdatePacket m) {
        for (ServerPlayer p : l.getPlayers(p -> distanceTo(p) < 128)) p.connection.send(m);
    }

    private void hojas(ServerLevel l, int n) {
        l.sendParticles(new ItemParticleOption(ParticleTypes.ITEM, Items.PAPER), getX(), getY() + 1.5, getZ(), n, .5, .9, .5, .08);
    }

    // ---------- final ----------

    @Override
    public void die(DamageSource s) {
        super.die(s);
        if (!(level() instanceof ServerLevel l)) return;
        barra.setProgress(0);
        repintar(l, true);
        hojas(l, 60);
        for (Element e : Element.values()) // devuelve los colores que habia borrado
            l.sendParticles(new DustParticleOptions(e.color, 2.5F), getX(), getY() + 1.8, getZ(), 25, 1.6, 1.4, 1.6, 0);
    }

    @Override
    public void remove(RemovalReason r) {
        if (level() instanceof ServerLevel l) {
            repintar(l, true);
            if (r.shouldDestroy()) {
                borrados.forEach(s -> spawnAtLocation(l, s));
                borrados.clear();
            }
        }
        super.remove(r);
    }

    @Override
    public void startSeenByPlayer(ServerPlayer p) {
        super.startSeenByPlayer(p);
        barra.addPlayer(p);
    }

    @Override
    public void stopSeenByPlayer(ServerPlayer p) {
        super.stopSeenByPlayer(p);
        barra.removePlayer(p);
    }

    @Override public void aiStep() {
        super.aiStep();
        if (level().isClientSide() && akt() != Akt.NADA) pasado++;
    }

    @Override public boolean isPushable() { return false; }

    @Override public boolean removeWhenFarAway(double d) { return false; }

    @Override protected boolean canRide(net.minecraft.world.entity.Entity e) { return false; }

    @Override protected SoundEvent getAmbientSound() { return SoundEvents.BOOK_PAGE_TURN; }

    @Override protected SoundEvent getHurtSound(DamageSource s) { return manchado > 0 ? SoundEvents.SLIME_HURT : SoundEvents.BOOK_PUT; }

    @Override protected SoundEvent getDeathSound() { return SoundEvents.ILLUSIONER_DEATH; }

    @Override protected float getSoundVolume() { return 2; }

    @Override public float getVoicePitch() { return .55F; }

    @Override
    protected void addAdditionalSaveData(ValueOutput out) {
        super.addAdditionalSaveData(out);
        if (!borrados.isEmpty()) out.store("Borrados", ItemStack.CODEC.listOf(), borrados);
        out.storeNullable("Ultima", Element.CODEC, ultima);
    }

    @Override
    protected void readAdditionalSaveData(ValueInput in) {
        super.readAdditionalSaveData(in);
        borrados.clear();
        borrados.addAll(in.read("Borrados", ItemStack.CODEC.listOf()).orElse(List.of()));
        ultima = in.read("Ultima", Element.CODEC).orElse(null);
        if (hasCustomName()) barra.setName(getDisplayName());
    }
}
