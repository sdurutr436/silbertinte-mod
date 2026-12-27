package silbertinte.siegel;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.sheep.Sheep;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.SetComponentsFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.LootTableLoadEvent;
import silbertinte.Alltag;
import silbertinte.Entdeckung;
import silbertinte.Registro;

/** Pagina de un hechizo cotidiano: se lee cuantas veces se quiera. Sin nada escrito toma uno al azar de los que faltan. */
final class AlltagsSeite extends Item {
    private static final Block[] FLORES = {Blocks.DANDELION, Blocks.POPPY, Blocks.CORNFLOWER, Blocks.OXEYE_DAISY, Blocks.AZURE_BLUET, Blocks.ALLIUM};

    AlltagsSeite(Properties p) { super(p); }

    /** Las paginas sueltas por el mundo: cada una en sus propios cofres. */
    static void botin(LootTableLoadEvent e) {
        String ruta = e.getName().getPath();
        if (!e.getName().getNamespace().equals("minecraft") || !ruta.startsWith("chests/")) return;
        for (Alltag a : Alltag.values())
            if (a.donde.stream().anyMatch(ruta::contains))
                e.getTable().addPool(LootPool.lootPool().when(LootItemRandomChanceCondition.randomChance(.4F))
                    .add(LootItem.lootTableItem(Registro.objeto("alltagsseite")).apply(SetComponentsFunction.setComponent(Registro.ALLTAG.get(), a))).build());
    }

    @Override
    public Component getName(ItemStack pila) {
        Alltag a = pila.get(Registro.ALLTAG.get());
        return a == null ? super.getName(pila) : Component.translatable("item.silbertinte.siegelseite.de", a.nombre());
    }

    @Override
    public InteractionResult use(Level level, Player p, InteractionHand hand) {
        if (!(level instanceof ServerLevel l)) return InteractionResult.SUCCESS;
        ItemStack pila = p.getItemInHand(hand);
        Alltag a = pila.get(Registro.ALLTAG.get());
        if (a == null) {
            List<Alltag> faltan = Arrays.stream(Alltag.values()).filter(x -> !Entdeckung.conoce(p, x.entrada())).toList();
            List<Alltag> de = faltan.isEmpty() ? List.of(Alltag.values()) : faltan;
            pila.set(Registro.ALLTAG.get(), a = de.get(l.getRandom().nextInt(de.size())));
        }
        Entdeckung.descubrir(p, a.entrada());
        if (Arrays.stream(Alltag.values()).allMatch(x -> Entdeckung.conoce(p, x.entrada()))) Entdeckung.descubrir(p, "geheimnis");
        InteractionHand otra = hand == InteractionHand.MAIN_HAND ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
        if (wirken(l, p, a, p.getItemInHand(otra))) p.getCooldowns().addCooldown(pila, 40);
        else p.sendOverlayMessage(Component.translatable("silbertinte.alltag.nada"));
        return InteractionResult.SUCCESS;
    }

    /** Devuelve false si no habia con que. */
    static boolean wirken(ServerLevel l, Player p, Alltag a, ItemStack otra) {
        return switch (a) {
            case TROCKNEN -> trocknen(l, p);
            case WIESE -> wiese(l, p);
            case TEE -> tee(l, p, otra);
            case OMELETT -> omelett(l, p, otra);
            case STREICHELN -> streicheln(l, p);
            case STERNE -> sterne(l, p);
            case KNOPF -> knopf(l, p);
            case FARBE -> farbe(l, p);
        };
    }

    private static void sonar(ServerLevel l, Player p, SoundEvent s, float tono) {
        l.playSound(null, p.blockPosition(), s, SoundSource.PLAYERS, .7F, tono);
    }

    private static void motas(ServerLevel l, ParticleOptions que, Vec3 v, int n, double ancho) {
        l.sendParticles(que, v.x, v.y, v.z, n, ancho, ancho, ancho, 0);
    }

    /** Seca la ropa, y las esponjas que haya cerca. */
    private static boolean trocknen(ServerLevel l, Player p) {
        for (BlockPos q : BlockPos.betweenClosed(p.blockPosition().offset(-3, -3, -3), p.blockPosition().offset(3, 3, 3)))
            if (l.getBlockState(q).is(Blocks.WET_SPONGE)) l.setBlockAndUpdate(q, Blocks.SPONGE.defaultBlockState());
        p.clearFire();
        motas(l, ParticleTypes.CLOUD, p.position().add(p.getLookAngle().multiply(.7, 0, .7)).add(0, 1.1, 0), 18, .5);
        sonar(l, p, SoundEvents.FIRE_EXTINGUISH, 1.6F);
        return true;
    }

    private static boolean wiese(ServerLevel l, Player p) {
        List<BlockPos> sitios = new ArrayList<>();
        for (BlockPos q : BlockPos.betweenClosed(p.blockPosition().offset(-3, -2, -3), p.blockPosition().offset(3, 2, 3)))
            if (l.isEmptyBlock(q) && Blocks.POPPY.defaultBlockState().canSurvive(l, q)) sitios.add(q.immutable());
        for (int i = 0; i < 5 && !sitios.isEmpty(); i++) {
            BlockPos q = sitios.remove(l.getRandom().nextInt(sitios.size()));
            l.setBlockAndUpdate(q, FLORES[l.getRandom().nextInt(FLORES.length)].defaultBlockState());
            motas(l, ParticleTypes.HAPPY_VILLAGER, Vec3.atCenterOf(q), 5, .25);
            if (i == 0) sonar(l, p, SoundEvents.FLOWERING_AZALEA_PLACE, 1.2F);
        }
        return !sitios.isEmpty();
    }

    /** Una botella de agua en la otra mano se vuelve te. */
    private static boolean tee(ServerLevel l, Player p, ItemStack otra) {
        PotionContents c = otra.get(DataComponents.POTION_CONTENTS);
        if (!otra.is(Items.POTION) || c == null || !c.is(Potions.WATER)) return false;
        otra.set(DataComponents.POTION_CONTENTS, new PotionContents(Optional.empty(), Optional.of(0xB8742E), List.of(new MobEffectInstance(MobEffects.REGENERATION, 100)), Optional.empty()));
        // una pocion no hace caso de ITEM_NAME
        otra.set(DataComponents.CUSTOM_NAME, Component.translatable("silbertinte.alltag.te").withStyle(e -> e.withItalic(false)));
        p.setTicksFrozen(0);
        motas(l, ParticleTypes.CAMPFIRE_COSY_SMOKE, p.getEyePosition().add(p.getLookAngle().scale(.6)).add(0, -.2, 0), 2, .02);
        sonar(l, p, SoundEvents.BREWING_STAND_BREW, 1.3F);
        return true;
    }

    /** Lo crudo de la otra mano sube girando y baja hecho; los huevos, en tortilla. */
    private static boolean omelett(ServerLevel l, Player p, ItemStack otra) {
        if (otra.isEmpty()) return false;
        var crudo = new SingleRecipeInput(otra.copyWithCount(1));
        ItemStack hecho = otra.is(net.minecraft.tags.ItemTags.EGGS) ? new ItemStack(Registro.objeto("omelett"))
            : l.recipeAccess().getRecipeFor(RecipeType.CAMPFIRE_COOKING, crudo, l).map(RecipeHolder::value).map(r -> r.assemble(crudo)).orElse(ItemStack.EMPTY);
        if (hecho.isEmpty()) return false;
        otra.shrink(1);
        ItemEntity e = new ItemEntity(l, p.getX(), p.getEyeY(), p.getZ(), hecho, p.getLookAngle().x * .04, .45, p.getLookAngle().z * .04);
        e.setPickUpDelay(22);
        l.addFreshEntity(e);
        motas(l, ParticleTypes.SMOKE, e.position(), 6, .1);
        sonar(l, p, SoundEvents.CAMPFIRE_CRACKLE, 1.4F);
        return true;
    }

    private static boolean streicheln(ServerLevel l, Player p) {
        List<Animal> cerca = l.getEntitiesOfClass(Animal.class, p.getBoundingBox().inflate(8));
        for (Animal a : cerca) {
            motas(l, ParticleTypes.HEART, a.position().add(0, a.getBbHeight() + .3, 0), 3, .25);
            a.getLookControl().setLookAt(p);
            a.playAmbientSound();
        }
        return !cerca.isEmpty();
    }

    /** Enciende un cielo pequeno y dice que dia es y cuanto falta para que cambie la luz. */
    private static boolean sterne(ServerLevel l, Player p) {
        for (int i = 0; i < 40; i++) {
            double alto = l.getRandom().nextDouble(), giro = l.getRandom().nextDouble() * Math.TAU, r = 3 * Math.sqrt(1 - alto * alto);
            motas(l, ParticleTypes.END_ROD, p.getEyePosition().add(Math.cos(giro) * r, 3 * alto, Math.sin(giro) * r), 1, 0);
        }
        long t = l.getOverworldClockTime(), hora = t % 24000;
        boolean dia = hora < 13000;
        p.sendOverlayMessage(Component.translatable("silbertinte.alltag.sterne." + (dia ? "dia" : "noche"), t / 24000 + 1, ((dia ? 13000 : 24000) - hora) / 1200 + 1));
        sonar(l, p, SoundEvents.AMETHYST_BLOCK_CHIME, 1);
        return true;
    }

    /** Un hilo de luz hasta lo que se te haya caido. */
    private static boolean knopf(ServerLevel l, Player p) {
        ItemEntity e = l.getEntitiesOfClass(ItemEntity.class, p.getBoundingBox().inflate(32)).stream().min(Comparator.comparingDouble(p::distanceToSqr)).orElse(null);
        if (e == null) return false;
        Vec3 de = p.getEyePosition().add(0, -.4, 0), a = e.position().add(0, .3, 0);
        int n = (int) (de.distanceTo(a) * 2) + 1;
        for (int i = 1; i <= n; i++) motas(l, ParticleTypes.WAX_ON, de.lerp(a, (double) i / n), 1, 0);
        p.sendOverlayMessage(Component.translatable("silbertinte.alltag.knopf", e.getItem().getHoverName(), Math.round(p.distanceTo(e))));
        sonar(l, p, SoundEvents.EXPERIENCE_ORB_PICKUP, .8F);
        return true;
    }

    /** Cambia de color la lana que miras o la oveja mas cercana. */
    private static boolean farbe(ServerLevel l, Player p) {
        DyeColor color = DyeColor.values()[l.getRandom().nextInt(16)];
        if (p.pick(6, 1, false) instanceof BlockHitResult b) {
            BlockState s = l.getBlockState(b.getBlockPos());
            if (s.is(net.minecraft.tags.BlockTags.WOOL)) {
                BlockState nuevo = Blocks.WOOL.pick(color).defaultBlockState();
                l.setBlockAndUpdate(b.getBlockPos(), nuevo == s ? Blocks.WOOL.pick(DyeColor.values()[(color.ordinal() + 1) % 16]).defaultBlockState() : nuevo);
                motas(l, ParticleTypes.WITCH, Vec3.atCenterOf(b.getBlockPos()), 10, .4);
                sonar(l, p, SoundEvents.DYE_USE, 1);
                return true;
            }
        }
        Sheep o = l.getEntitiesOfClass(Sheep.class, p.getBoundingBox().inflate(6)).stream().min(Comparator.comparingDouble(p::distanceToSqr)).orElse(null);
        if (o == null) return false;
        o.setColor(o.getColor() == color ? DyeColor.values()[(color.ordinal() + 1) % 16] : color);
        motas(l, ParticleTypes.WITCH, o.position().add(0, 1, 0), 10, .4);
        sonar(l, p, SoundEvents.DYE_USE, 1);
        return true;
    }
}
