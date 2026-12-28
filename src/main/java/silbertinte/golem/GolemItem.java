package silbertinte.golem;

import java.util.Arrays;
import java.util.stream.Stream;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import org.jspecify.annotations.Nullable;
import silbertinte.Registro;

public class GolemItem extends Item {
    private final Tipo tipo;

    public GolemItem(Properties p, Tipo tipo) {
        super(p);
        this.tipo = tipo;
    }

    public Tamano tamano(ItemStack s) { return s.getOrDefault(Registro.TAMANO.get(), tipo.habitual); }

    ItemStack con(ItemStack s, Tamano g) { // el habitual no se apunta, para que apile
        s.set(Registro.TAMANO.get(), g == tipo.habitual ? null : g);
        return s;
    }

    ItemStack con(ItemStack s, Tamano g, @Nullable Variante v) {
        s.set(Registro.VARIANTE.get(), v);
        return con(s, g);
    }

    private @Nullable Variante variante(ItemStack s, RandomSource azar) { // la que ya tuviera, o una nueva
        Variante suya = s.get(Registro.VARIANTE.get());
        return suya == null && Variante.tiene(tipo, tamano(s)) ? Reparto.sortear(azar) : suya;
    }

    public Stream<ItemStack> tamanos() { return Arrays.stream(Tamano.values()).map(g -> con(new ItemStack(this), g)); }

    static Component nombre(Component tipo, Tamano g) {
        return Component.translatable("silbertinte.golem.nombre", tipo, Component.translatable("silbertinte.tamano." + g.getSerializedName()));
    }

    @Override public Component getName(ItemStack s) { return nombre(super.getName(s), tamano(s)); }

    @Override
    public InteractionResult useOn(UseOnContext c) {
        if (!(c.getLevel() instanceof ServerLevel l)) return InteractionResult.SUCCESS;
        Direction cara = c.getClickedFace();
        BlockPos p = l.getBlockState(c.getClickedPos()).getCollisionShape(l, c.getClickedPos()).isEmpty()
            ? c.getClickedPos() : c.getClickedPos().relative(cara);
        Golem g = Golems.entidad(tipo).create(l, EntitySpawnReason.SPAWN_ITEM_USE);
        if (g == null) return InteractionResult.FAIL;
        g.setTamano(tamano(c.getItemInHand()));
        g.setVariante(variante(c.getItemInHand(), l.getRandom()));
        if (g.getBbWidth() > 1.5 && cara.getAxis().isHorizontal()) p = p.relative(cara); // uno ancho junto a una pared se aparta
        float giro = c.getPlayer() == null ? 0 : Direction.fromYRot(c.getRotation()).getOpposite().toYRot();
        g.snapTo(p.getX() + .5, p.getY(), p.getZ() + .5, giro, 0);
        g.setYHeadRot(giro);
        g.setYBodyRot(giro);
        if (!l.noCollision(g)) return InteractionResult.FAIL;
        if (c.getPlayer() != null) g.setDueno(c.getPlayer());
        l.addFreshEntity(g);
        l.playSound(null, p, SoundEvents.DECORATED_POT_PLACE, SoundSource.BLOCKS, 1, g.coloso() ? .5F : 1);
        c.getItemInHand().consume(1, c.getPlayer());
        return InteractionResult.SUCCESS_SERVER;
    }
}
