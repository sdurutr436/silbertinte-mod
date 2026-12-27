package silbertinte.alchemie;

import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import silbertinte.buch.Reisebuch.Kategorie;
import silbertinte.Estudio;
import silbertinte.Registro;

public final class LlaveMagica extends Item {
    static final int TUBERIAS = 16;
    private static final TagKey<Block> PIEZAS = TagKey.create(Registries.BLOCK, Registro.id("piezas"));

    LlaveMagica(Properties p) { super(p); }

    @Override public InteractionResult useOn(UseOnContext c) {
        Level level = c.getLevel();
        BlockPos pos = c.getClickedPos();
        Player p = c.getPlayer();
        BlockState s = level.getBlockState(pos);
        boolean cobre = Blocks.COPPER_BLOCK.asList().contains(s.getBlock()), pieza = s.is(PIEZAS), agachado = p != null && p.isSecondaryUseActive();
        if (!cobre && !pieza || p != null && !p.mayBuild()) return InteractionResult.PASS;
        if (pieza && !agachado && !s.hasProperty(BlockStateProperties.HORIZONTAL_FACING)) return InteractionResult.PASS;
        if (level.isClientSide()) return InteractionResult.SUCCESS;
        if (cobre) {
            level.removeBlock(pos, false);
            Block.popResource(level, pos, new ItemStack(Registro.objeto("kupferrohr"), TUBERIAS));
            if (c.getPlayer() != null) Estudio.practicar(c.getPlayer(), Kategorie.COBRE, 2);
        } else if (agachado) level.destroyBlock(pos, p == null || !p.hasInfiniteMaterials(), p);
        else {
            BlockState girado = s.rotate(Rotation.CLOCKWISE_90);
            if (!girado.canSurvive(level, pos)) return InteractionResult.PASS;
            level.setBlockAndUpdate(pos, girado);
        }
        Dekanter.sonar(level, pos, cobre ? SoundEvents.COPPER_BREAK : SoundEvents.COPPER_TRAPDOOR_CLOSE);
        return InteractionResult.SUCCESS;
    }
}
