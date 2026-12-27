package silbertinte.rohre;

import java.util.List;
import java.util.Set;
import net.minecraft.client.color.block.BlockTintSource;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterColorHandlersEvent;
import net.minecraftforge.eventbus.api.listener.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import silbertinte.Silbertinte;

/** Color del liquido y de la mirilla, segun el estado del bloque. */
@Mod.EventBusSubscriber(modid = Silbertinte.ID, value = Dist.CLIENT)
public final class RohreClient {
    @SubscribeEvent
    public static void colores(RegisterColorHandlersEvent.Block ev) {
        ev.register(List.of(new BlockTintSource() {
            @Override public int color(BlockState s) { return 0xFF000000 | s.getValue(TintenglasBlock.ELEMENTO).color; }
            @Override public Set<Property<?>> relevantProperties() { return Set.of(TintenglasBlock.ELEMENTO); }
        }), Rohre.GLASBLOCK.get(), Rohre.DEPOSITO.get());
        ev.register(List.of(new BlockTintSource() {
            @Override public int color(BlockState s) {
                return 0xFF000000 | (s.getValue(RohrfilterBlock.PUESTO) ? s.getValue(RohrfilterBlock.ELEMENTO).color : 0x6E7F86);
            }
            @Override public Set<Property<?>> relevantProperties() { return Set.of(RohrfilterBlock.PUESTO, RohrfilterBlock.ELEMENTO); }
        }), Rohre.FILTRO.get());
    }
}
