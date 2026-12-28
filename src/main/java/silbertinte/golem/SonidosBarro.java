package silbertinte.golem;

import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.registries.RegistryObject;
import silbertinte.Registro;

final class SonidosBarro { // los ficheros salen de herramientas/sonidos.py
    static final RegistryObject<SoundEvent> ARRASTRE = sonido("arrastre"), TAPA = sonido("tapa"), PASO = sonido("paso"),
        MAGIA = sonido("magia"), TINTA = sonido("tinta"),
        GOLPE = sonido("golpe"), HERIDO = sonido("herido"), ROTO = sonido("roto");

    static void init() {}

    private static RegistryObject<SoundEvent> sonido(String nombre) {
        String id = "golem.barro." + nombre;
        return Registro.SONIDOS.register(id, () -> SoundEvent.createVariableRangeEvent(Registro.id(id)));
    }

    private SonidosBarro() {}
}
