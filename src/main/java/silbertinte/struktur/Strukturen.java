package silbertinte.struktur;

import java.util.Arrays;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ItemLore;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.PushReaction;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.registries.RegistryObject;
import org.jspecify.annotations.Nullable;
import silbertinte.Entdeckung;
import silbertinte.Registro;
import silbertinte.rohre.Rohre;

/** Multibloques y canalizado. */
public final class Strukturen {
    /** Estructuras y sus patrones: capas de abajo arriba; cada cadena es una fila (z) y cada letra una columna (x). */
    public enum Typ {
        MONDKOLBEN(8, new String[][] {
            {"KVK", "VMV", "KVK"},
            {"VVV", "VAV", "VVV"},
            {".V.", "V.V", ".V."}}),
        GLUTSCHLUND(13, new String[][] {
            {"DDD", "DDD", "DDD"},
            {"DDD", "DMD", "DDD"},
            {".D.", "D.D", ".D."}}),
        KLANGKREIS(7, new String[][] {
            {"SSS", "SSS", "SSS"},
            {"C.C", ".A.", "C.C"},
            {"X.X", "...", "X.X"}});

        final int luz;
        final String[][] capas;
        RegistryObject<KernBlock> bloque;
        RegistryObject<? extends BlockEntityType<? extends KernEntity>> entidad;

        Typ(int luz, String[][] capas) {
            this.luz = luz;
            this.capas = capas;
        }

        public String nombre() { return name().toLowerCase(java.util.Locale.ROOT); }

        char letra(int dx, int dy, int dz) { return capas[dy + 1][dz + 1].charAt(dx + 1); }
    }

    /** Bloques que valen para cada letra; el primero es el que se muestra en el manual. */
    private static List<Block> bloques(char c) {
        return switch (c) {
            case 'K' -> Blocks.COPPER_BLOCK.asList(); // cobre en cualquier estado, encerado o no
            case 'V' -> List.of(Blocks.GLASS);
            case 'M' -> List.of(Blocks.MAGMA_BLOCK);
            case 'A' -> List.of(Blocks.AMETHYST_BLOCK);
            case 'D' -> List.of(Blocks.DEEPSLATE_BRICKS);
            case 'S' -> List.of(Blocks.STONE_BRICKS);
            case 'C' -> List.of(Blocks.CHISELED_STONE_BRICKS);
            case 'X' -> List.of(Blocks.AMETHYST_CLUSTER);
            default -> List.of(Blocks.AIR);
        };
    }

    /** Patron de una estructura para el manual: capas (de abajo arriba), filas (z) y columnas (x). AIR = hueco. */
    public static List<List<List<Block>>> patron(String nombre) {
        Typ t = Typ.valueOf(nombre.toUpperCase(java.util.Locale.ROOT));
        return Arrays.stream(t.capas).map(capa -> Arrays.stream(capa)
            .map(fila -> fila.chars().mapToObj(c -> bloques((char) c).getFirst()).toList()).toList()).toList();
    }

    static RegistryObject<TeilBlock> teil;
    static RegistryObject<BlockEntityType<TeilEntity>> teilEntidad;
    static RegistryObject<LeitkristallBlock> leitkristall;
    static RegistryObject<BlockEntityType<LeitkristallEntity>> leitEntidad;
    static RegistryObject<BlockEntityType<MondkolbenEntity>> mondEntidad;
    static RegistryObject<BlockEntityType<GlutschlundEntity>> glutEntidad;
    static RegistryObject<BlockEntityType<KlangkreisEntity>> klangEntidad;

    static final int FORMAR = Block.UPDATE_CLIENTS | Block.UPDATE_KNOWN_SHAPE;
    /** Ademas no avisa a la entidad que se quita, para no volver a deshacer (sin recursion). */
    static final int RESTAURAR = FORMAR | Block.UPDATE_SKIP_BLOCK_ENTITY_SIDEEFFECTS;

    private static BlockBehaviour.Properties propiedades() {
        return BlockBehaviour.Properties.of().strength(2, 1200).noOcclusion().noLootTable().pushReaction(PushReaction.IMMOVEABLE)
            .isViewBlocking((s, l, p, caja) -> false).isSuffocating((s, l, p) -> false).isRedstoneConductor((s, l, p) -> false);
    }

    public static void init() {
        for (Typ t : Typ.values())
            t.bloque = Registro.bloque(t.nombre(), p -> new KernBlock(p, t), propiedades().sound(SoundType.METAL).lightLevel(s -> t.luz));
        mondEntidad = Registro.entidadBloque("mondkolben", MondkolbenEntity::new, Typ.MONDKOLBEN.bloque);
        glutEntidad = Registro.entidadBloque("glutschlund", GlutschlundEntity::new, Typ.GLUTSCHLUND.bloque);
        klangEntidad = Registro.entidadBloque("klangkreis", KlangkreisEntity::new, Typ.KLANGKREIS.bloque);
        Typ.MONDKOLBEN.entidad = mondEntidad;
        Typ.GLUTSCHLUND.entidad = glutEntidad;
        Typ.KLANGKREIS.entidad = klangEntidad;

        teil = Registro.bloque("strukturteil", TeilBlock::new, propiedades().sound(SoundType.STONE));
        teilEntidad = Registro.entidadBloque("strukturteil", TeilEntity::new, teil);

        leitkristall = Registro.bloque("leitkristall", LeitkristallBlock::new,
            BlockBehaviour.Properties.of().strength(1.5F).noOcclusion().sound(SoundType.AMETHYST).lightLevel(s -> 6));
        Registro.objeto("leitkristall", p -> new BlockItem(leitkristall.get(), p.useBlockDescriptionPrefix()
            .component(DataComponents.LORE, new ItemLore(List.of(Component.translatable("silbertinte.leitkristall.ayuda"))))));
        leitEntidad = Registro.entidadBloque("leitkristall", LeitkristallEntity::new, leitkristall);

        PlayerInteractEvent.RightClickBlock.BUS.addListener(e -> {
            boolean usado = alClicar(e.getEntity(), e.getItemStack(), e.getPos());
            if (usado) e.setCancellationResult(net.minecraft.world.InteractionResult.SUCCESS);
            return usado;
        });
        Registro.pruebas(PruebaStruktur.class);
    }

    private static boolean alClicar(Player p, ItemStack mano, BlockPos pos) {
        if (p.isSpectator() || mano.isEmpty()) return false;
        if (mano.is(Registro.objeto("kristallstab"))) return usarVara(p, pos);
        if (mano.is(Registro.objeto("feder")) || mano.is(Registro.objeto("weissfeder")))
            return despertarCon(p, pos, Registro.objeto("tintero"));
        return false;
    }

    /** Primera estructura cuyo patron esta completo alrededor de pos, o null. */
    static @Nullable Typ reconocer(Level level, BlockPos pos) {
        for (Typ t : Typ.values()) if (errores(level, pos, t) == 0) return t;
        return null;
    }

    private static int errores(Level level, BlockPos pos, Typ t) {
        int n = 0;
        for (int dy = -1; dy <= 1; dy++)
            for (int dz = -1; dz <= 1; dz++)
                for (int dx = -1; dx <= 1; dx++) {
                    BlockState s = level.getBlockState(pos.offset(dx, dy, dz));
                    char c = t.letra(dx, dy, dz);
                    if (c == '.' ? !s.isAir() : !bloques(c).contains(s.getBlock())) n++;
                }
        return n;
    }

    public static boolean activar(Level level, BlockPos pos) { return activar(level, pos, Direction.NORTH); }

    /** Despierta la estructura cuyo centro es pos, mirando hacia frente. */
    public static boolean activar(Level level, BlockPos pos, Direction frente) {
        Typ t = reconocer(level, pos);
        if (t == null || !(level instanceof ServerLevel)) return false;
        for (int dy = -1; dy <= 1; dy++)
            for (int dz = -1; dz <= 1; dz++)
                for (int dx = -1; dx <= 1; dx++) {
                    if (t.letra(dx, dy, dz) == '.' || dx == 0 && dy == 0 && dz == 0) continue;
                    BlockPos p = pos.offset(dx, dy, dz);
                    BlockState original = level.getBlockState(p);
                    // el anillo del Klangkreis es bajo: sus lados solo chocan 6 pixeles
                    boolean bajo = t == Typ.KLANGKREIS && dy == -1 && Math.abs(dx) + Math.abs(dz) == 1;
                    level.setBlock(p, teil.get().defaultBlockState().setValue(TeilBlock.BAJO, bajo), FORMAR);
                    if (level.getBlockEntity(p) instanceof TeilEntity e) e.formar(pos, original);
                }
        BlockState original = level.getBlockState(pos);
        level.setBlock(pos, t.bloque.get().defaultBlockState().setValue(KernBlock.FRENTE, frente), FORMAR);
        if (level.getBlockEntity(pos) instanceof KernEntity k) k.despertar(original);
        Rohre.refrescar(level, pos);
        return true;
    }

    /** Devuelve los bloques originales de la estructura con centro dado, salvo el que se esta quitando. */
    static void deshacer(Level level, BlockPos centro, BlockPos roto) {
        for (BlockPos p : BlockPos.betweenClosed(centro.offset(-1, -1, -1), centro.offset(1, 1, 1))) {
            if (p.equals(roto)) continue;
            if (level.getBlockEntity(p) instanceof TeilEntity t && centro.equals(t.centro))
                level.setBlock(p, t.original, RESTAURAR);
            else if (p.equals(centro) && level.getBlockEntity(p) instanceof KernEntity k) {
                k.soltarContenido();
                level.setBlock(p, k.original, RESTAURAR);
            }
        }
        Rohre.refrescar(level, centro);
    }

    /** Clic con la pluma en cualquier bloque de la estructura (el centro suele quedar tapado): gasta un trazo de tinta y despierta. */
    static boolean despertarCon(Player p, BlockPos tocado, Item tintero) {
        Level level = p.level();
        List<BlockPos> centros = BlockPos.betweenClosedStream(tocado.offset(-1, -1, -1), tocado.offset(1, 1, 1)).map(BlockPos::immutable).toList();
        BlockPos pos = centros.stream().filter(q -> reconocer(level, q) != null).findFirst().orElse(null);
        if (pos == null) {
            for (BlockPos q : centros)
                for (Typ casi : Typ.values())
                    if (!level.isClientSide() && bloques(casi.letra(0, 0, 0)).contains(level.getBlockState(q).getBlock()) && errores(level, q, casi) <= 3)
                        p.sendOverlayMessage(Component.translatable("silbertinte.struktur.incompleta", Component.translatable("block.silbertinte." + casi.nombre())));
            return false;
        }
        Typ t = reconocer(level, pos);
        // el matraz es el final de la alquimia de cobre: pide una tinta compuesta
        Item tinta = Registro.objeto("tinta_" + (t == Typ.MONDKOLBEN ? "metall" : "silber"));
        if (level.isClientSide()) return true;
        if (!p.mayBuild() || !BlockPos.betweenClosedStream(pos.offset(-1, -1, -1), pos.offset(1, 1, 1)).allMatch(q -> level.mayInteract(p, q)))
            return true;
        var inv = p.getInventory();
        int ranura = -1;
        for (int i = 0; i < inv.getContainerSize() && ranura < 0; i++)
            if (tinta != Items.AIR && inv.getItem(i).is(tinta)) ranura = i;
        if (!p.isCreative()) {
            if (ranura < 0) {
                p.sendOverlayMessage(Component.translatable("silbertinte.struktur.sin_tinta", new ItemStack(tinta).getHoverName()));
                return true;
            }
        }
        activar(level, pos, p.getDirection().getOpposite());
        if (!p.isCreative()) {
            ItemStack frasco = inv.getItem(ranura);
            int dano = frasco.getDamageValue() + 1;
            if (dano >= frasco.getMaxDamage()) inv.setItem(ranura, new ItemStack(tintero));
            else frasco.setDamageValue(dano);
        }
        Entdeckung.descubrir(p, "struktur/" + t.nombre());
        return true;
    }

    private static final String ENLACE = "silbertinte_enlace";

    /** Clic con la varita: primero el origen (un Leitkristall) y luego el destino. */
    static boolean usarVara(Player p, BlockPos pos) {
        Level level = p.level();
        if (level.getBlockEntity(pos) instanceof TeilEntity t && t.centro != null) pos = t.centro;
        boolean cristal = level.getBlockState(pos).is(leitkristall.get());
        boolean circulo = level.getBlockState(pos).is(Typ.KLANGKREIS.bloque.get());
        if (!cristal && !circulo) return false;
        // en el cliente no se sabe si hay origen: se deja que decida el servidor
        if (level.isClientSide()) return cristal;
        if (!level.mayInteract(p, pos)) return true;
        var datos = p.getPersistentData();
        BlockPos origen = datos.read(ENLACE, BlockPos.CODEC).orElse(null);
        if (origen == null || !(level.getBlockEntity(origen) instanceof LeitkristallEntity fuente)) {
            if (!cristal) return false; // sin enlace a medias, el circulo recibe la varita
            datos.store(ENLACE, BlockPos.CODEC, pos);
            p.sendOverlayMessage(Component.translatable("silbertinte.leitkristall.origen"));
            return true;
        }
        datos.remove(ENLACE);
        String clave;
        if (origen.equals(pos)) {
            fuente.enlazar(null);
            clave = "borrado";
        } else if (LeitkristallEntity.enlazar(level, origen, pos)) {
            clave = "enlazado";
            Entdeckung.descubrir(p, "leitkristall");
        } else clave = "imposible";
        p.sendOverlayMessage(Component.translatable("silbertinte.leitkristall." + clave));
        return true;
    }

    private Strukturen() {}
}
