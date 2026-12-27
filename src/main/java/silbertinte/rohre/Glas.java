package silbertinte.rohre;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Optional;
import silbertinte.Liquido;

/** Lo que guarda un bote: un solo liquido, las unidades y si esta reservado con etiqueta. */
public record Glas(Optional<Liquido> element, int menge, boolean etikett) {
    public static final Glas VACIO = new Glas(Optional.empty(), 0, false);
    public static final Codec<Glas> CODEC = RecordCodecBuilder.create(i -> i.group(
        Liquido.CODEC.optionalFieldOf("element").forGetter(Glas::element),
        Codec.INT.optionalFieldOf("menge", 0).forGetter(Glas::menge),
        Codec.BOOL.optionalFieldOf("etikett", false).forGetter(Glas::etikett)).apply(i, Glas::new));
}
