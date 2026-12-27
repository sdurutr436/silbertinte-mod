package silbertinte.siegel.pantalla;

import java.util.Arrays;
import java.util.List;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.Nullable;
import silbertinte.Inschrift;
import silbertinte.Siegel;

public record Guia(Component nombre, List<Integer> trazo, @Nullable Inschrift inscripcion) {
    public static List<Guia> deSellos(int conocidos) { // un bit por Siegel
        return Arrays.stream(Siegel.values()).filter(s -> (conocidos & 1 << s.ordinal()) != 0)
            .map(s -> new Guia(s.nombre(), s.trazo, null)).toList();
    }

    public static List<Guia> deInscripciones(BlockState bloque) {
        return Inschrift.para(bloque).stream().map(i -> new Guia(i.nombre(), i.trazo, i)).toList();
    }
}
