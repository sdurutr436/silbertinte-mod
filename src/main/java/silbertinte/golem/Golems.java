package silbertinte.golem;

import java.util.EnumMap;
import java.util.Map;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.registries.RegistryObject;
import silbertinte.Registro;

public final class Golems {
    public static final Map<Tipo, RegistryObject<EntityType<Golem>>> ENTIDADES = new EnumMap<>(Tipo.class);

    public static void init() {
        for (Tipo t : Tipo.values()) {
            RegistryObject<EntityType<Golem>> tipo = Registro.ENTIDADES.register(t.id(), () -> EntityType.Builder
                .<Golem>of((type, level) -> new Golem(type, level, t), MobCategory.MISC)
                .sized(t.habitual.ancho, t.habitual.alto)
                .eyeHeight(t.habitual.alto * .9F)
                .clientTrackingRange(10)
                .noLootTable() // el tamano va en Golem.dropCustomDeathLoot
                .build(Registro.ENTIDADES.key(t.id())));
            ENTIDADES.put(t, tipo);
            Registro.objeto("golem_" + t.id(), p -> new GolemItem(p, t));
        }
        Tracht.init();
        SonidosBarro.init();
        Registro.RECETAS.register("crecer", () -> Crecer.SERIALIZADOR);
        EntityAttributeCreationEvent.BUS.addListener(e ->
            ENTIDADES.forEach((t, tipo) -> e.put(tipo.get(), Atributos.de(t).build())));
        Registro.pruebas(PruebaGolem.class);
        Registro.pruebas(PruebaRandGolem.class);
        Registro.pruebas(PruebaTamano.class);
        Registro.pruebas(PruebaDespertar.class);
        Registro.pruebas(PruebaVoz.class);
        Registro.pruebas(PruebaVariante.class);
        Registro.pruebas(PruebaEstado.class);
        Registro.pruebas(PruebaBrote.class);
        Registro.pruebas(PruebaBivalvo.class);
        Registro.pruebas(PruebaMuro.class);
        Registro.pruebas(PruebaBastion.class);
        Registro.pruebas(PruebaCumulo.class);
    }

    public static EntityType<Golem> entidad(Tipo t) { return ENTIDADES.get(t).get(); }
}
