package silbertinte;

import com.mojang.serialization.Codec;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.Nullable;

/** Reserva de esencias con tope por elemento. La usan el Dekanter y el Mondkolben. */
public final class Essenz {
    public static final Codec<Map<Element, Integer>> CODEC = Codec.unboundedMap(Element.CODEC, Codec.INT);
    /** Esencia que cuesta adherir un elemento o crear un compuesto, y tinta que cuesta llenar un tintero. */
    public static final int COSTE = 8;

    public final int tope;
    private final Map<Element, Integer> cantidades = new EnumMap<>(Element.class);

    public Essenz(int tope) { this.tope = tope; }

    /** Elementos primarios que suelta un objeto, segun las etiquetas silbertinte:essenz/<elemento>. */
    public static List<Element> de(ItemStack s) {
        return Arrays.stream(Element.values()).filter(Element::primario)
            .filter(e -> s.is(TagKey.create(Registries.ITEM, Registro.id("essenz/" + e.getSerializedName())))).toList();
    }

    public int cantidad(Element e) { return cantidades.getOrDefault(e, 0); }

    /** Suma y devuelve lo que ha cabido. */
    public int sumar(Element e, int n) {
        int cabe = Math.min(n, tope - cantidad(e));
        if (cabe > 0) cantidades.merge(e, cabe, Integer::sum);
        return Math.max(cabe, 0);
    }

    /** Gasta n si hay suficiente. */
    public boolean gastar(Element e, int n) {
        if (cantidad(e) < n) return false;
        cantidades.merge(e, -n, Integer::sum);
        return true;
    }

    /** Elemento primario mas abundante, o null si no hay ninguno. */
    public @Nullable Element dominante() {
        return Arrays.stream(Element.values()).filter(e -> e.primario() && cantidad(e) > 0)
            .max((x, y) -> cantidad(x) - cantidad(y)).orElse(null);
    }

    /**
     * Tinta que sale al verter sobre esta reserva una tinta dada, gastando la esencia necesaria.
     * null = tintero vacio. Devuelve null si no se puede.
     */
    public @Nullable Element verter(@Nullable Element tinta) {
        if (tinta == null) return gastar(Element.SILBER, COSTE) ? Element.SILBER : null;
        if (tinta == Element.SILBER) {
            Element d = dominante();
            return d != null && gastar(d, COSTE) ? d : null;
        }
        for (Element e : Element.values()) {
            Element mezcla = e.primario() ? Element.mezclar(tinta, e) : null;
            if (mezcla != null && gastar(e, COSTE)) return mezcla;
        }
        return null;
    }

    /** Cuanto puede salir de e: de un compuesto, lo que den sus dos partes mezcladas una a una. */
    public int disponible(Element e) { return e.a == null ? cantidad(e) : Math.min(cantidad(e.a), cantidad(e.b)); }

    /** Gasta n de e; un compuesto gasta n de cada parte. */
    public boolean extraer(Element e, int n) {
        if (disponible(e) < n) return false;
        if (e.a == null) return gastar(e, n);
        return gastar(e.a, n) && gastar(e.b, n);
    }

    /** Como verter, pero la valvula elige: al adherir sale el elegido y al mezclar tiene preferencia. */
    public @Nullable Element verter(@Nullable Element tinta, @Nullable Element elegido) {
        if (tinta == null || elegido == null) return verter(tinta);
        if (tinta == Element.SILBER) return elegido != Element.SILBER && extraer(elegido, COSTE) ? elegido : null;
        // con un compuesto elegido, la tinta de una de sus partes pide la otra
        Element parte = elegido.a == tinta ? elegido.b : elegido.b == tinta ? elegido.a : elegido;
        Element mezcla = Element.mezclar(tinta, parte);
        return mezcla != null && gastar(parte, COSTE) ? mezcla : verter(tinta);
    }

    public Map<Element, Integer> guardar() { return Map.copyOf(cantidades); }

    public void cargar(Map<Element, Integer> m) {
        cantidades.clear();
        m.forEach((e, n) -> sumar(e, n));
    }
}
