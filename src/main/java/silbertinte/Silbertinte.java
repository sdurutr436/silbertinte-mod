package silbertinte;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import silbertinte.alchemie.Alchemie;
import silbertinte.buch.Reisebuch;
import silbertinte.golem.Golems;
import silbertinte.wesen.Wesen;
import silbertinte.rohre.Rohre;
import silbertinte.siegel.Siegelkunst;
import silbertinte.struktur.Strukturen;
import silbertinte.welt.Welt;

@Mod(Silbertinte.ID)
public final class Silbertinte {
    public static final String ID = "silbertinte";

    public Silbertinte(FMLJavaModLoadingContext ctx) {
        Welt.init();
        Alchemie.init();
        Siegelkunst.init();
        Golems.init();
        Wesen.init();
        Strukturen.init();
        Reisebuch.init();
        Rohre.init(ctx.getModBusGroup());
        Registro.pruebas(PruebaBase.class);
        Registro.init(ctx.getModBusGroup());
    }
}
