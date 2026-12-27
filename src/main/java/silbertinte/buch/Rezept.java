package silbertinte.buch;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.Nullable;

// si un paquete de datos cambia la receta, se ve la original
public final class Rezept { // leida del jar: el cliente no recibe las recetas del servidor
    public static @Nullable List<ItemStack> de(String objeto) { // nueve casillas por filas, o null si no se fabrica en la mesa
        for (String nombre : List.of(objeto, objeto + "_feuer")) {
            var in = Rezept.class.getResourceAsStream("/data/silbertinte/recipe/" + nombre + ".json");
            if (in == null) continue;
            JsonObject r = GsonHelper.parse(new InputStreamReader(in, StandardCharsets.UTF_8));
            List<ItemStack> casillas = new ArrayList<>(Collections.nCopies(9, ItemStack.EMPTY));
            if (r.has("pattern")) {
                var filas = r.getAsJsonArray("pattern");
                for (int y = 0; y < filas.size(); y++) {
                    String fila = filas.get(y).getAsString();
                    for (int x = 0; x < fila.length(); x++)
                        if (fila.charAt(x) != ' ') casillas.set(y * 3 + x, objeto(r.getAsJsonObject("key").get("" + fila.charAt(x))));
                }
            } else if (r.has("ingredients")) {
                int i = 0;
                for (JsonElement e : r.getAsJsonArray("ingredients")) casillas.set(i++, objeto(e));
            } else return null;
            return casillas;
        }
        return null;
    }

    private static ItemStack objeto(JsonElement e) {
        String id = (e.isJsonArray() ? e.getAsJsonArray().get(0) : e).getAsString();
        if (!id.startsWith("#")) return new ItemStack(BuiltInRegistries.ITEM.getValue(Identifier.parse(id)));
        for (var i : BuiltInRegistries.ITEM.getTagOrEmpty(TagKey.create(Registries.ITEM, Identifier.parse(id.substring(1))))) return new ItemStack(i);
        return ItemStack.EMPTY;
    }

    private Rezept() {}
}
