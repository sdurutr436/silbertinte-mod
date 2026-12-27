package silbertinte.wesen;

import java.util.function.Consumer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.ProblemReporter;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.util.Prediction;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.storage.TagValueInput;
import net.minecraft.world.level.storage.TagValueOutput;
import silbertinte.Element;
import silbertinte.Registro;
import silbertinte.Siegel;

/** Un Klecksling en su tintero: guarda su tinta, su sello y su edad. */
final class KleckslingItem extends Item {
    KleckslingItem(Properties p) { super(p); }

    static ItemStack guardar(Klecksling k) {
        ItemStack s = new ItemStack(Registro.objeto("klecksling"));
        TagValueOutput out = TagValueOutput.createWithContext(ProblemReporter.DISCARDING, k.registryAccess());
        k.addAdditionalSaveData(out);
        CompoundTag datos = out.buildResult();
        s.set(DataComponents.CUSTOM_DATA, CustomData.of(datos));
        s.set(Registro.ELEMENTO.get(), k.element());
        if (k.siegel() != null) s.set(Registro.SIEGEL.get(), k.siegel());
        if (k.hasCustomName()) s.set(DataComponents.CUSTOM_NAME, k.getCustomName());
        return s;
    }

    @Override
    public InteractionResult useOn(UseOnContext c) {
        if (!(c.getLevel() instanceof ServerLevel l)) return InteractionResult.SUCCESS;
        ItemStack s = c.getItemInHand();
        BlockPos p = c.getClickedPos();
        if (!l.getBlockState(p).getCollisionShape(l, p).isEmpty()) p = p.relative(c.getClickedFace());
        Klecksling k = Wesen.KLECKSLING.get().create(l, EntitySpawnReason.BUCKET);
        if (k == null) return InteractionResult.FAIL;
        CustomData datos = s.get(DataComponents.CUSTOM_DATA);
        if (datos != null) k.readAdditionalSaveData(TagValueInput.create(ProblemReporter.DISCARDING, l.registryAccess(), datos.copyTag()));
        else k.setElement(s.getOrDefault(Registro.ELEMENTO.get(), Element.values()[l.getRandom().nextInt(8)]));
        k.setCustomName(s.get(DataComponents.CUSTOM_NAME));
        k.snapTo(p.getX() + .5, p.getY(), p.getZ() + .5, c.getRotation() + 180, 0);
        k.setYHeadRot(k.getYRot());
        k.setYBodyRot(k.getYRot());
        if (!l.noCollision(k)) return InteractionResult.FAIL;
        l.addFreshEntity(k);
        l.playSound(null, p, SoundEvents.BOTTLE_EMPTY, SoundSource.NEUTRAL, 1, 1);
        if (c.getPlayer() != null && !c.getPlayer().hasInfiniteMaterials())
            c.getPlayer().getInventory().placeItemBackInInventory(new ItemStack(Registro.objeto("tintero")), Prediction.SERVER_ONLY);
        s.consume(1, c.getPlayer());
        return InteractionResult.SUCCESS_SERVER;
    }

    @Override
    @SuppressWarnings("deprecation")
    public void appendHoverText(ItemStack s, TooltipContext c, TooltipDisplay d, Consumer<Component> lineas, TooltipFlag f) {
        Element e = s.get(Registro.ELEMENTO.get());
        Siegel g = s.get(Registro.SIEGEL.get());
        if (e != null) lineas.accept(e.nombre());
        if (g != null) lineas.accept(Component.translatable("silbertinte.klecksling.sabe", g.nombre()));
    }
}
