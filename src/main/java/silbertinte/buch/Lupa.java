package silbertinte.buch;

import java.util.List;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import silbertinte.Element;
import silbertinte.Entdeckung;
import silbertinte.Essenz;
import silbertinte.Estudio;

final class Lupa extends Item {
    static final int COSA = 2, CRIATURA = 4;

    Lupa(Properties p) { super(p); }

    @Override
    public InteractionResult onItemUseFirst(ItemStack stack, UseOnContext c) { // antes de que el bloque se abra o se use
        if (c.getPlayer() == null) return InteractionResult.PASS;
        if (c.getPlayer() instanceof ServerPlayer p) {
            var bloque = c.getLevel().getBlockState(c.getClickedPos()).getBlock();
            ItemStack cosa = new ItemStack(bloque);
            mirar(p, cosa.isEmpty() ? BuiltInRegistries.BLOCK.getKey(bloque).toString() : id(cosa), bloque.getName(), Essenz.de(cosa), COSA, c.getClickLocation());
        }
        return InteractionResult.SUCCESS;
    }

    @Override
    public InteractionResult interactLivingEntity(ItemStack stack, Player player, LivingEntity e, InteractionHand hand) {
        if (player instanceof ServerPlayer p)
            mirar(p, "entity/" + BuiltInRegistries.ENTITY_TYPE.getKey(e.getType()), e.getType().getDescription().copy(), List.of(), CRIATURA, e.getEyePosition());
        return InteractionResult.SUCCESS;
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        ItemStack cosa = player.getItemInHand(hand == InteractionHand.MAIN_HAND ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND);
        if (cosa.isEmpty() || cosa.is(this)) return InteractionResult.PASS;
        if (player instanceof ServerPlayer p) mirar(p, id(cosa), cosa.getItem().getName(cosa).copy(), Essenz.de(cosa), COSA, p.getEyePosition().add(p.getLookAngle()));
        return InteractionResult.SUCCESS;
    }

    private static String id(ItemStack s) { return BuiltInRegistries.ITEM.getKey(s.getItem()).toString(); }

    static void mirar(ServerPlayer p, String que, MutableComponent nombre, List<Element> esencias, int apuntes, Vec3 donde) {
        ServerLevel level = p.level();
        boolean nuevo = Estudio.mirar(p, que, esencias, apuntes);
        MutableComponent t = Component.translatable(nuevo ? "silbertinte.lupa.nuevo" : "silbertinte.lupa.visto", nombre, apuntes);
        for (Element e : esencias) t.append(" | ").append(e.nombre());
        p.sendOverlayMessage(t);
        level.playSound(null, p.blockPosition(), nuevo ? SoundEvents.VILLAGER_WORK_CARTOGRAPHER : SoundEvents.SPYGLASS_USE, SoundSource.PLAYERS, .7F, 1.3F);
        if (nuevo) level.sendParticles(ParticleTypes.ENCHANT, donde.x, donde.y, donde.z, 12, .3, .3, .3, .2);
        if (que.endsWith(":silberstamm")) Entdeckung.descubrir(p, "silberbaum");
        if (que.contains(":kristall_")) Entdeckung.descubrir(p, "kristalle");
        p.getCooldowns().addCooldown(p.getMainHandItem().getItem() instanceof Lupa ? p.getMainHandItem() : p.getOffhandItem(), 8);
    }
}
