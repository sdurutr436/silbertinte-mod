package silbertinte.wesen;

import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.Vec3;
import net.minecraft.server.level.ServerLevel;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.event.entity.SpawnPlacementRegisterEvent;
import net.minecraftforge.registries.RegistryObject;
import org.jspecify.annotations.Nullable;
import silbertinte.Element;
import silbertinte.Registro;

/** Las criaturas de tinta. */
public final class Wesen {
    public static final RegistryObject<EntityType<Klecksling>> KLECKSLING = Registro.ENTIDADES.register("klecksling",
        () -> EntityType.Builder.<Klecksling>of(Klecksling::new, MobCategory.CREATURE).sized(.6F, .55F).eyeHeight(.35F).clientTrackingRange(8).build(Registro.ENTIDADES.key("klecksling")));

    public static final RegistryObject<EntityType<Loescher>> LOESCHER = Registro.ENTIDADES.register("loescher",
        () -> EntityType.Builder.<Loescher>of(Loescher::new, MobCategory.MONSTER).sized(1.4F, 3.3F).eyeHeight(2.9F).clientTrackingRange(10).fireImmune().build(Registro.ENTIDADES.key("loescher")));

    public static void init() {
        Registro.objeto("leeres_blatt", p -> new LeeresBlatt(p.stacksTo(1).rarity(net.minecraft.world.item.Rarity.EPIC)));
        Registro.objeto("klecksling", p -> new KleckslingItem(p.stacksTo(1)));
        EntityAttributeCreationEvent.BUS.addListener(e -> {
            e.put(KLECKSLING.get(), Klecksling.atributos().build());
            e.put(LOESCHER.get(), Loescher.atributos().build());
        });
        SpawnPlacementRegisterEvent.BUS.addListener(e -> e.register(KLECKSLING.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
            Klecksling::checkAnimalSpawnRules, SpawnPlacementRegisterEvent.Operation.REPLACE));
        Registro.pruebas(PruebaWesen.class);
    }

    /** Sale uno de un borron de tinta. */
    public static void brotar(ServerLevel l, Vec3 donde, @Nullable Element e) {
        Klecksling k = KLECKSLING.get().create(l, EntitySpawnReason.TRIGGERED);
        if (k == null) return;
        k.setElement(e != null ? e : Element.values()[l.getRandom().nextInt(8)]);
        k.snapTo(donde.x, donde.y, donde.z, l.getRandom().nextFloat() * 360, 0);
        l.addFreshEntity(k);
    }

    private Wesen() {}
}
