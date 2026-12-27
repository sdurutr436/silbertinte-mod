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
                .sized(t.ancho(), t.alto())
                .eyeHeight(t.coloso ? 2.7F : 1.75F)
                .clientTrackingRange(10)
                .build(Registro.ENTIDADES.key(t.id())));
            ENTIDADES.put(t, tipo);
            Registro.objeto("golem_" + t.id(), p -> new GolemItem(p, tipo));
        }
        Tracht.init();
        EntityAttributeCreationEvent.BUS.addListener(e ->
            ENTIDADES.forEach((t, tipo) -> e.put(tipo.get(), Golem.atributos(t).build())));
        Registro.pruebas(PruebaGolem.class);
        Registro.pruebas(PruebaRandGolem.class);
    }

    public static EntityType<Golem> entidad(Tipo t) { return ENTIDADES.get(t).get(); }
}
