package silbertinte.golem;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.BiPredicate;
import java.util.function.Predicate;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.Container;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.sheep.Sheep;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.entity.BarrelBlockEntity;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.entity.HopperBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.Tags;
import net.minecraftforge.event.ForgeEventFactory;
import org.jspecify.annotations.Nullable;
import silbertinte.Siegel;

/** Los siete trabajos, cada uno en version humana y de coloso, mas depositar y volver. */
final class Arbeiten {
    private static final int RADIO = 16;

    /** Hasta donde busca trabajo desde su base: weit lo dobla. */
    static int radio(Golem g) { return Math.round(RADIO * Math.max(1, g.kraft().alcance())); }

    private static boolean breit(Golem g) { return g.kraft().radio() > 1; }

    /** Cuantos bloques saca de un golpe un golem pequeno: stark pica mas fuerte y breit abarca mas. */
    private static int golpes(Golem g) { return Math.max(1, Math.round(g.kraft().fuerza())) * (breit(g) ? 3 : 1); }

    private static int casco(Golem g) { return g.lleva(Tracht.GRUBENHELM) ? 2 : 1; }

    private static void evento(Golem g, ServerLevel l, int evento, BlockPos p, int dato) {
        if (!g.kraft().still()) l.levelEvent(evento, p, dato);
    }

    static Arbeit de(Siegel s) {
        return switch (s) {
            case ERNTE -> ERNTEN;
            case FAELLER -> FAELLEN;
            case WACHT -> WACHEN;
            case TRAEGER -> TRAGEN;
            case HIRTE -> HUETEN;
            case GRUBE -> GRABEN;
            case LATERNE -> LEUCHTEN;
            default -> VOLVER;
        };
    }

    // ---------- comunes ----------

    static boolean puedeRomper(Golem g, ServerLevel l) { return ForgeEventFactory.getMobGriefingEvent(l, g); }

    /** Ni aire, ni entidades de bloque, ni irrompibles, ni liquidos sueltos. */
    static boolean rompible(ServerLevel l, BlockPos p) {
        BlockState s = l.getBlockState(p);
        return !s.isAir() && !s.hasBlockEntity() && s.getDestroySpeed(l, p) >= 0 && !(s.getBlock() instanceof net.minecraft.world.level.block.LiquidBlock);
    }

    static void romper(Golem g, ServerLevel l, BlockPos p) {
        if (!rompible(l, p)) return;
        List<ItemStack> botin = Block.getDrops(l.getBlockState(p), l, p, null);
        if (g.kraft().still()) l.removeBlock(p, false); // destroyBlock suena y salpica
        else l.destroyBlock(p, false, g);
        botin.forEach(g::guardar);
    }

    /** El bloque que cumple la condicion mas cercano al golem, dentro de la caja alrededor de la base. */
    private static @Nullable BlockPos cercano(Golem g, int r, int abajo, int arriba, BiPredicate<BlockPos, BlockState> vale) {
        BlockPos base = g.base(), mejor = null;
        double dist = Double.MAX_VALUE;
        for (BlockPos p : BlockPos.betweenClosed(base.offset(-r, -abajo, -r), base.offset(r, arriba, r))) {
            double d = g.distanceToSqr(Vec3.atBottomCenterOf(p));
            if (d < dist && g.level().isLoaded(p) && vale.test(p, g.level().getBlockState(p)) && !g.trabajo.apartado(p)) {
                mejor = p.immutable();
                dist = d;
            }
        }
        return mejor;
    }

    private static <T extends Entity> @Nullable T masCercano(Golem g, Class<T> clase, Predicate<T> vale) {
        return g.level().getEntitiesOfClass(clase, new net.minecraft.world.phys.AABB(g.base()).inflate(radio(g), 8, radio(g)),
                e -> e.isAlive() && vale.test(e) && !g.trabajo.apartado(e.getUUID()))
            .stream().min(Comparator.comparingDouble(g::distanceToSqr)).orElse(null);
    }

    private static @Nullable Container contenedor(ServerLevel l, BlockPos p) {
        var be = l.getBlockEntity(p);
        return be instanceof ChestBlockEntity || be instanceof BarrelBlockEntity ? (Container) be : null;
    }

    /** El cofre o barril mas cercano a la base que cumple la condicion. */
    private static @Nullable BlockPos cofre(Golem g, ServerLevel l, Predicate<Container> vale) {
        BlockPos base = g.base();
        return BlockPos.betweenClosedStream(base.offset(-8, -3, -8), base.offset(8, 3, 8))
            .filter(p -> contenedor(l, p) != null && !g.trabajo.apartado(p) && vale.test(contenedor(l, p)))
            .map(BlockPos::immutable).min(Comparator.comparingDouble(p -> p.distSqr(base))).orElse(null);
    }

    static final Arbeit DEPOSITAR = new Arbeit() {
        @Override public @Nullable Ziel suchen(Golem g, ServerLevel l) {
            BlockPos p = cofre(g, l, c -> true);
            return p == null ? null : Ziel.bloque(this, g, p);
        }

        @Override public boolean handeln(Golem g, ServerLevel l, Ziel z) {
            Container c = contenedor(l, z.pos());
            if (c == null) return false;
            boolean sobra = false;
            for (int i = 0; i < g.inventario.getContainerSize(); i++) {
                ItemStack s = g.inventario.getItem(i);
                if (s.isEmpty() || g.seQueda(s)) continue;
                ItemStack resto = HopperBlockEntity.addItem(null, c, s, null);
                g.inventario.setItem(i, resto);
                sobra |= !resto.isEmpty();
            }
            if (sobra) g.trabajo.apartar(z.pos());
            return false;
        }
    };

    static final Arbeit VOLVER = new Arbeit() {
        @Override public @Nullable Ziel suchen(Golem g, ServerLevel l) {
            BlockPos b = g.base();
            double lejos = g.tipo.coloso ? 4 : 3;
            return g.distanceToSqr(Vec3.atBottomCenterOf(b)) <= lejos * lejos ? null : new Ziel(this, b, b, lejos - 1, null, null);
        }

        @Override public boolean handeln(Golem g, ServerLevel l, Ziel z) { return false; }
    };

    // ---------- ernte ----------

    private static boolean madura(BlockState s) { return s.getBlock() instanceof CropBlock c && c.isMaxAge(s); }

    private static void cosechar(Golem g, ServerLevel l, BlockPos p) {
        BlockState s = l.getBlockState(p);
        if (!madura(s)) return;
        CropBlock c = (CropBlock) s.getBlock();
        List<ItemStack> botin = new ArrayList<>(Block.getDrops(s, l, p, null));
        ItemStack semilla = s.getCloneItemStack(l, p, false);
        for (ItemStack b : botin)
            if (b.is(semilla.getItem())) {
                b.shrink(1);
                break;
            }
        if (g.lleva(Tracht.STROHHUT) && !botin.isEmpty() && g.getRandom().nextBoolean()) botin.getFirst().grow(1);
        evento(g, l, 2001, p, Block.getId(s));
        l.setBlockAndUpdate(p, c.getStateForAge(0));
        botin.forEach(g::guardar);
    }

    static final Arbeit ERNTEN = new Arbeit() {
        @Override public @Nullable Ziel suchen(Golem g, ServerLevel l) {
            if (!puedeRomper(g, l)) return null;
            BlockPos p = cercano(g, radio(g), 3, 3, (q, s) -> madura(s));
            if (p == null && g.tipo.coloso) p = cercano(g, radio(g), 3, 3, (q, s) -> s.getBlock() instanceof CropBlock);
            return p == null ? null : Ziel.bloque(this, g, p);
        }

        @Override public boolean handeln(Golem g, ServerLevel l, Ziel z) {
            g.actuar();
            int r = (g.tipo.coloso ? 1 : 0) + (breit(g) ? 1 : 0);
            for (BlockPos p : BlockPos.betweenClosed(z.pos().offset(-r, 0, -r), z.pos().offset(r, 0, r))) cosechar(g, l, p);
            if (!g.tipo.coloso) return false;
            int abono = Math.round(4 * g.kraft().radio());
            for (BlockPos p : BlockPos.betweenClosed(z.pos().offset(-abono, -1, -abono), z.pos().offset(abono, 1, abono))) {
                BlockState s = l.getBlockState(p);
                if (s.getBlock() instanceof CropBlock c && !c.isMaxAge(s) && g.getRandom().nextInt(g.lleva(Tracht.STROHHUT) ? 2 : 4) == 0) {
                    c.growCrops(l, p, s);
                    evento(g, l, 1505, p, 5);
                }
            }
            return false;
        }

        @Override public int pausa() { return 30; }
    };

    // ---------- faeller ----------

    private static boolean deCasa(BlockState s) {
        return s.is(BlockTags.PLANKS) || s.is(BlockTags.STAIRS) || s.is(BlockTags.SLABS) || s.is(BlockTags.DOORS)
            || s.is(BlockTags.WALLS) || s.is(Tags.Blocks.GLASS_BLOCKS) || s.is(Tags.Blocks.GLASS_PANES) || s.hasBlockEntity() && !s.is(Blocks.BEE_NEST);
    }

    /**
     * Los troncos del arbol que nace en p, de arriba abajo; null si no es un arbol natural:
     * sin hojas no persistentes, pegado a piezas de construccion o desmesurado.
     */
    static @Nullable List<BlockPos> arbol(ServerLevel l, BlockPos raiz) {
        return arbol(l, raiz, new HashSet<>());
    }

    /** Ademas apunta en {@code vistos} los troncos recorridos: si no vale, no hace falta volver a mirar desde ellos. */
    private static @Nullable List<BlockPos> arbol(ServerLevel l, BlockPos raiz, Set<BlockPos> vistos) {
        Set<BlockPos> troncos = new HashSet<>();
        ArrayDeque<BlockPos> cola = new ArrayDeque<>();
        troncos.add(raiz);
        vistos.add(raiz);
        cola.add(raiz);
        boolean hojas = false;
        while (!cola.isEmpty()) {
            BlockPos p = cola.poll();
            for (Direction d : Direction.values()) {
                BlockState s = l.getBlockState(p.relative(d));
                if (deCasa(s)) return null;
                hojas |= s.getBlock() instanceof LeavesBlock && !s.getValue(LeavesBlock.PERSISTENT);
            }
            for (BlockPos q : BlockPos.betweenClosed(p.offset(-1, 0, -1), p.offset(1, 1, 1))) {
                if (Math.abs(q.getX() - raiz.getX()) > 8 || Math.abs(q.getZ() - raiz.getZ()) > 8 || !l.getBlockState(q).is(BlockTags.LOGS)) continue;
                BlockPos n = q.immutable();
                if (troncos.add(n)) {
                    vistos.add(n);
                    cola.add(n);
                }
            }
            if (troncos.size() > 600) return null;
        }
        if (!hojas) return null;
        List<BlockPos> lista = new ArrayList<>(troncos);
        lista.sort(Comparator.comparingInt((BlockPos p) -> p.getY()).reversed());
        return lista;
    }

    private static Block plantonDe(BlockState tronco) {
        Identifier id = BuiltInRegistries.BLOCK.getKey(tronco.getBlock());
        String n = id.getPath().replace("stripped_", "").replace("_log", "").replace("_wood", "");
        // el arbol de plata no se replanta: su planton no se consigue en supervivencia
        if (n.equals("silberstamm")) return Blocks.AIR;
        String planton = n.equals("mangrove") ? "mangrove_propagule" : n + "_sapling";
        return BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath(id.getNamespace(), planton));
    }

    static final Arbeit FAELLEN = new Arbeit() {
        @Override public @Nullable Ziel suchen(Golem g, ServerLevel l) {
            if (g.kraft().sanft() || !puedeRomper(g, l)) return null;
            // al pie del arbol gigante hay cientos de troncos: cada tronco descartado no se vuelve a recorrer
            Set<BlockPos> descartados = new HashSet<>();
            BlockPos p = cercano(g, radio(g), 3, 4, (q, s) -> {
                if (!s.is(BlockTags.LOGS) || descartados.contains(q)) return false;
                BlockState debajo = l.getBlockState(q.below());
                if (debajo.is(BlockTags.LOGS) || !debajo.isSolidRender()) return false;
                Set<BlockPos> vistos = new HashSet<>();
                if (arbol(l, q.immutable(), vistos) != null) return true;
                descartados.addAll(vistos);
                return false;
            });
            List<BlockPos> troncos = p == null ? null : arbol(l, p);
            return troncos == null ? null : new Ziel(this, p, p, g.tipo.alcance(), null, troncos);
        }

        @Override public boolean handeln(Golem g, ServerLevel l, Ziel z) {
            if (!puedeRomper(g, l)) return false;
            List<BlockPos> troncos = z.bloques();
            g.actuar();
            // La raiz manda: su especie decide el planton y es lo ultimo en caer.
            BlockState raiz = l.getBlockState(z.pos());
            List<BlockPos> pie = troncos.stream().filter(p -> p.getY() == z.pos().getY()).toList();
            boolean fin = g.tipo.coloso || troncos.size() <= pie.size();
            if (!fin) {
                for (int i = Math.min(golpes(g), troncos.size() - pie.size()); i > 0; i--) romper(g, l, troncos.removeFirst());
                return true;
            }
            troncos.forEach(p -> romper(g, l, p));
            troncos.clear();
            BlockState planton = plantonDe(raiz).defaultBlockState();
            if (raiz.is(BlockTags.LOGS) && !planton.isAir())
                for (BlockPos p : pie.size() >= 4 ? pie.subList(0, 4) : List.of(z.pos()))
                    if (l.getBlockState(p).isAir() && planton.canSurvive(l, p)) l.setBlockAndUpdate(p, planton);
            return false;
        }

        @Override public int pausa() { return 15; }
    };

    // ---------- wacht ----------

    static final Arbeit WACHEN = new Arbeit() {
        @Override public @Nullable Ziel suchen(Golem g, ServerLevel l) {
            if (g.kraft().sanft()) return null;
            LivingEntity e = masCercano(g, LivingEntity.class, g::enemigo);
            return e == null ? null : Ziel.ente(this, g, e);
        }

        @Override public boolean handeln(Golem g, ServerLevel l, Ziel z) {
            if (g.kraft().sanft()) return false;
            g.actuar();
            if (z.ente() instanceof silbertinte.wesen.Loescher b) b.manchar(g.element());
            silbertinte.siegel.Zwilling.cruzar(l, g, g.getEyePosition(), z.ente().getBoundingBox().getCenter(), g.element(), g.marcas());
            if (!g.tipo.coloso && !breit(g)) {
                g.doHurtTarget(l, z.ente());
                return z.ente().isAlive();
            }
            double r = (g.tipo.coloso ? 4 : 1.5) * g.kraft().radio(), empuje = g.tipo.coloso ? g.kraft().fuerza() : 0;
            for (LivingEntity e : l.getEntitiesOfClass(LivingEntity.class, g.getBoundingBox().inflate(r, 1, r), g::enemigo))
                if (g.doHurtTarget(l, e) && g.tipo.coloso) {
                    Vec3 v = e.position().subtract(g.position()).multiply(1, 0, 1).normalize();
                    e.setDeltaMovement(v.x * 1.2 * empuje, .6, v.z * 1.2 * empuje);
                    e.needsSync = true;
                }
            if (g.tipo.coloso) evento(g, l, 2001, g.getOnPos(), Block.getId(l.getBlockState(g.getOnPos())));
            return z.ente().isAlive();
        }

        @Override public int pausa() { return 20; }
    };

    // ---------- traeger ----------

    private static void recoger(Golem g, ItemEntity e) {
        if (!e.isAlive() || e.hasPickUpDelay()) return;
        ItemStack s = e.getItem();
        ItemStack resto = g.inventario.addItem(s.copy());
        if (resto.getCount() == s.getCount()) return;
        g.take(e, s.getCount() - resto.getCount());
        if (resto.isEmpty()) e.discard();
        else e.setItem(resto);
    }

    static final Arbeit TRAGEN = new Arbeit() {
        @Override public @Nullable Ziel suchen(Golem g, ServerLevel l) {
            ItemEntity e = masCercano(g, ItemEntity.class, i -> !i.hasPickUpDelay() && g.inventario.canAddItem(i.getItem()));
            return e == null ? null : Ziel.ente(this, g, e);
        }

        @Override public boolean handeln(Golem g, ServerLevel l, Ziel z) {
            g.actuar();
            double r = (g.tipo.coloso ? 8 : 2) * g.kraft().radio();
            if (g.tipo.coloso || breit(g))
                l.getEntitiesOfClass(ItemEntity.class, g.getBoundingBox().inflate(r, 3, r)).forEach(e -> recoger(g, e));
            else recoger(g, (ItemEntity) z.ente());
            return false;
        }

        @Override public int pausa() { return 10; }
    };

    // ---------- hirte ----------

    private static boolean criable(Animal a) { return !a.isBaby() && a.getAge() == 0 && a.canFallInLove(); }

    /** Cuantas piezas de comida para ese animal hay en un contenedor. */
    private static int comida(Container c, Animal a) {
        int n = 0;
        for (int i = 0; i < c.getContainerSize(); i++)
            if (a.isFood(c.getItem(i))) n += c.getItem(i).getCount();
        return n;
    }

    private static @Nullable Animal pareja(Golem g, Animal a) {
        List<Animal> suyos = g.level().getEntitiesOfClass(Animal.class, a.getBoundingBox().inflate(8), o -> o.getType() == a.getType());
        if (suyos.size() >= 12) return null;
        return suyos.stream().filter(o -> o != a && criable(o)).findFirst().orElse(null);
    }

    private static boolean extraviado(Golem g, Animal a) { return a.distanceToSqr(Vec3.atBottomCenterOf(g.base())) > 64; }

    static final Arbeit HUETEN = new Arbeit() {
        @Override public @Nullable Ziel suchen(Golem g, ServerLevel l) {
            if (g.tipo.coloso) {
                Animal a = masCercano(g, Animal.class, x -> extraviado(g, x));
                return a == null ? null : Ziel.ente(this, g, a);
            }
            Animal a = masCercano(g, Sheep.class, Sheep::readyForShearing);
            if (a == null) a = masCercano(g, Animal.class, x -> criable(x) && comida(g.inventario, x) >= 2 && pareja(g, x) != null);
            if (a != null) return Ziel.ente(this, g, a);
            // Sin comida encima: ir a por ella al cofre.
            Animal hambriento = masCercano(g, Animal.class, x -> criable(x) && pareja(g, x) != null);
            if (hambriento == null) return null;
            BlockPos p = cofre(g, l, c -> comida(c, hambriento) >= 2);
            return p == null ? null : Ziel.bloque(coger(hambriento::isFood), g, p);
        }

        @Override public boolean handeln(Golem g, ServerLevel l, Ziel z) {
            g.actuar();
            if (g.tipo.coloso) {
                Vec3 casa = Vec3.atBottomCenterOf(g.base());
                double r = 10 * g.kraft().radio();
                for (Animal a : l.getEntitiesOfClass(Animal.class, g.getBoundingBox().inflate(r, 4, r), x -> extraviado(g, x)))
                    a.getNavigation().moveTo(casa.x, casa.y, casa.z, 1.2);
            } else if (z.ente() instanceof Sheep s && s.readyForShearing()) {
                // Con breit esquila tambien a las ovejas de alrededor.
                List<Sheep> ovejas = breit(g) ? l.getEntitiesOfClass(Sheep.class, s.getBoundingBox().inflate(3), Sheep::readyForShearing) : List.of(s);
                for (Sheep oveja : ovejas) {
                    boolean callada = oveja.isSilent();
                    oveja.setSilent(callada || g.kraft().still());
                    oveja.shear(l, SoundSource.NEUTRAL, new ItemStack(Items.SHEARS));
                    oveja.setSilent(callada);
                    for (ItemEntity e : l.getEntitiesOfClass(ItemEntity.class, oveja.getBoundingBox().inflate(2))) {
                        e.setNoPickUpDelay();
                        recoger(g, e);
                    }
                }
            } else if (z.ente() instanceof Animal a && criable(a) && comida(g.inventario, a) >= 2) {
                Animal otro = pareja(g, a);
                if (otro == null) return false;
                for (Animal x : new Animal[] {a, otro}) {
                    for (int i = 0; i < g.inventario.getContainerSize(); i++)
                        if (x.isFood(g.inventario.getItem(i))) {
                            g.inventario.removeItem(i, 1);
                            break;
                        }
                    x.setInLove(null);
                }
            }
            return false;
        }

        @Override public int pausa() { return 40; }
    };

    /** Saca del cofre un monton que el golem necesita para su trabajo. */
    private static Arbeit coger(Predicate<ItemStack> que) {
        return new Arbeit() {
            @Override public @Nullable Ziel suchen(Golem g, ServerLevel l) { return null; }

            @Override public boolean handeln(Golem g, ServerLevel l, Ziel z) {
                Container c = contenedor(l, z.pos());
                if (c == null) return false;
                for (int i = 0; i < c.getContainerSize(); i++)
                    if (que.test(c.getItem(i))) {
                        c.setItem(i, g.inventario.addItem(c.getItem(i).copy()));
                        c.setChanged();
                        break;
                    }
                return false;
            }
        };
    }

    // ---------- grube ----------

    private static boolean aLaVista(ServerLevel l, BlockPos p) {
        for (Direction d : Direction.values())
            if (l.getBlockState(p.relative(d)).isAir()) return true;
        return false;
    }

    /** Hasta donde baja la cantera. */
    static final int HONDO = 24;

    /** Los bloques que quedan en la primera capa sin vaciar de la cantera 5x5 que hay delante de la base. */
    private static List<BlockPos> capa(Golem g, ServerLevel l) {
        BlockPos centro = g.base().relative(g.frente(), 5);
        for (int dy = 0; dy <= HONDO; dy++) {
            List<BlockPos> quedan = BlockPos.betweenClosedStream(centro.offset(-2, -dy, -2), centro.offset(2, -dy, 2))
                .filter(p -> rompible(l, p)).map(BlockPos::immutable).toList();
            if (!quedan.isEmpty()) return quedan;
        }
        return List.of();
    }

    static final Arbeit GRABEN = new Arbeit() {
        @Override public @Nullable Ziel suchen(Golem g, ServerLevel l) {
            if (g.kraft().sanft() || !puedeRomper(g, l)) return null;
            if (g.tipo.coloso)
                // Se cava siempre desde la base, sin asomarse al hueco.
                return capa(g, l).isEmpty() ? null : new Ziel(this, g.base().relative(g.frente(), 5), g.base(), 1.5, null, null);
            BlockPos p = cercano(g, radio(g), 6, 6, (q, s) -> s.is(Tags.Blocks.ORES) && !s.hasBlockEntity() && aLaVista(l, q));
            return p == null ? null : Ziel.bloque(this, g, p);
        }

        @Override public boolean handeln(Golem g, ServerLevel l, Ziel z) {
            if (g.kraft().sanft() || !puedeRomper(g, l)) return false;
            g.actuar();
            if (!g.tipo.coloso) {
                // La mena apuntada y, con stark o breit, las que la tocan.
                if (l.getBlockState(z.pos()).is(Tags.Blocks.ORES))
                    BlockPos.betweenClosedStream(z.pos().offset(-1, -1, -1), z.pos().offset(1, 1, 1))
                        .filter(p -> l.getBlockState(p).is(Tags.Blocks.ORES)).map(BlockPos::immutable)
                        .sorted(Comparator.comparingDouble(p -> p.distSqr(z.pos()))).limit(golpes(g) * casco(g)).toList()
                        .forEach(p -> romper(g, l, p));
                return false;
            }
            List<BlockPos> quedan = capa(g, l);
            int cuantos = Math.round(5 * g.kraft().fuerza() * g.kraft().radio()) * casco(g);
            for (BlockPos p : quedan.subList(0, Math.min(cuantos, quedan.size()))) romper(g, l, p);
            return !quedan.isEmpty() && !g.lleno();
        }

        @Override public int pausa() { return 10; }
    };

    // ---------- laterne ----------

    private static boolean oscuro(ServerLevel l, BlockPos p, BlockState s) {
        return s.isAir() && l.getBrightness(LightLayer.BLOCK, p) < 4
            && l.getBlockState(p.below()).isFaceSturdy(l, p.below(), Direction.UP) && Blocks.TORCH.defaultBlockState().canSurvive(l, p);
    }

    static final Arbeit LEUCHTEN = new Arbeit() {
        @Override public @Nullable Ziel suchen(Golem g, ServerLevel l) {
            if (!puedeRomper(g, l)) return null;
            BlockPos p = cercano(g, radio(g), 4, 4, (q, s) -> oscuro(l, q, s));
            if (p == null) return null;
            if (g.inventario.countItem(Items.TORCH) > 0) return Ziel.bloque(this, g, p);
            BlockPos c = cofre(g, l, x -> x.countItem(Items.TORCH) > 0);
            return c == null ? null : Ziel.bloque(coger(s -> s.is(Items.TORCH)), g, c);
        }

        @Override public boolean handeln(Golem g, ServerLevel l, Ziel z) {
            if (puedeRomper(g, l) && oscuro(l, z.pos(), l.getBlockState(z.pos())) && g.inventario.removeItemType(Items.TORCH, 1).getCount() == 1) {
                g.actuar();
                l.setBlockAndUpdate(z.pos(), Blocks.TORCH.defaultBlockState());
            }
            return false;
        }
    };

    private Arbeiten() {}
}
