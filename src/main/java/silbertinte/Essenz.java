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

public final class Essenz {
    public static final Codec<Map<Element, Integer>> CODEC = Codec.unboundedMap(Element.CODEC, Codec.INT);
    public static final int COSTE = 8; // esencia por mezcla y tinta por tintero

    public final int tope;
    private final Map<Element, Integer> cantidades = new EnumMap<>(Element.class);

    public Essenz(int tope) { this.tope = tope; }

    public static List<Element> de(ItemStack s) {
        return Arrays.stream(Element.values()).filter(Element::primario)
            .filter(e -> s.is(TagKey.create(Registries.ITEM, Registro.id("essenz/" + e.getSerializedName())))).toList();
    }

    public int cantidad(Element e) { return cantidades.getOrDefault(e, 0); }

    public int sumar(Element e, int n) {
        int cabe = Math.min(n, tope - cantidad(e));
        if (cabe > 0) cantidades.merge(e, cabe, Integer::sum);
        return Math.max(cabe, 0);
    }

    public boolean gastar(Element e, int n) {
        if (cantidad(e) < n) return false;
        cantidades.merge(e, -n, Integer::sum);
        return true;
    }

    public @Nullable Element dominante() { // null si no hay ninguno
        return Arrays.stream(Element.values()).filter(e -> e.primario() && cantidad(e) > 0)
            .max((x, y) -> cantidad(x) - cantidad(y)).orElse(null);
    }

    public @Nullable Element verter(@Nullable Element tinta) { // tinta null = tintero vacio; devuelve null si no se puede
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

    // de un compuesto, lo que den sus dos partes
    public int disponible(Element e) { return e.a == null ? cantidad(e) : Math.min(cantidad(e.a), cantidad(e.b)); }

    public boolean extraer(Element e, int n) {
        if (disponible(e) < n) return false;
        if (e.a == null) return gastar(e, n);
        return gastar(e.a, n) && gastar(e.b, n);
    }

    public @Nullable Element verter(@Nullable Element tinta, @Nullable Element elegido) {
        if (tinta == null || elegido == null) return verter(tinta);
        if (tinta == Element.SILBER) return elegido != Element.SILBER && extraer(elegido, COSTE) ? elegido : null;
        Element parte = elegido.a == tinta ? elegido.b : elegido.b == tinta ? elegido.a : elegido; // con un compuesto elegido, una parte pide la otra
        Element mezcla = Element.mezclar(tinta, parte);
        return mezcla != null && gastar(parte, COSTE) ? mezcla : verter(tinta);
    }

    public Map<Element, Integer> guardar() { return Map.copyOf(cantidades); }

    public void cargar(Map<Element, Integer> m) {
        cantidades.clear();
        m.forEach((e, n) -> sumar(e, n));
    }
}
