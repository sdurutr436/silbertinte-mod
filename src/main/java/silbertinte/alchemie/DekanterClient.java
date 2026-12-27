package silbertinte.alchemie;

import java.util.List;
import java.util.Set;
import net.minecraft.client.color.block.BlockTintSource;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterColorHandlersEvent;
import net.minecraftforge.eventbus.api.listener.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import silbertinte.Silbertinte;

/** Tine el liquido del decantador y del alambique segun el estado del bloque. */
@Mod.EventBusSubscriber(modid = Silbertinte.ID, value = Dist.CLIENT)
public final class DekanterClient {
    @SubscribeEvent
    public static void colores(RegisterColorHandlersEvent.Block e) {
        e.register(List.of(new BlockTintSource() {
            @Override public int color(BlockState s) { return 0xFF000000 | s.getValue(Dekanter.FARBE).color; }
            // las particulas al romperlo son de cobre: sin tinte
            @Override public int colorAsTerrainParticle(BlockState s, BlockAndTintGetter level, BlockPos pos) { return -1; }
            @Override public Set<Property<?>> relevantProperties() { return Set.of(Dekanter.FARBE); }
        }), Alchemie.DEKANTER.get(), Alchemie.ALAMBIQUE.get());
    }
}
