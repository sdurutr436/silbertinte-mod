package silbertinte.siegel.pantalla;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import silbertinte.Inschrift;
import silbertinte.pantalla.Pieza;
import silbertinte.pantalla.Zona;

public record Gasto(Zona hoja, Font font, Guias guias, Marcas marcas, Tintas tintas, boolean papel) implements Pieza {
    @Override
    public void extractRenderState(GuiGraphicsExtractor g, int mx, int my, float parcial) {
        Inschrift pide = guias.inscripcion();
        if (!papel && pide == null) return;
        int trazos = tintas.gasto(pide != null ? pide.coste : 1 + marcas.puestas().size());
        boolean falta = !Minecraft.getInstance().player.hasInfiniteMaterials() && !tintas.alcanza(trazos)
            || pide != null && (tintas.elemento() != pide.tinta || !guias.elegida().sabida());
        g.text(font, Component.translatable("silbertinte.siegel.pantalla.tinta", cuanto(trazos, pide)), hoja.x() + 12, hoja.y() + 165,
            falta ? Pergamino.AVISO : Pergamino.TINTA, false);
    }

    private static Component cuanto(int trazos, Inschrift pide) {
        if (pide == null) return Component.literal("" + trazos);
        return Component.literal(trazos + " ").append(Component.translatable("element.silbertinte." + pide.tinta.getSerializedName()));
    }
}
