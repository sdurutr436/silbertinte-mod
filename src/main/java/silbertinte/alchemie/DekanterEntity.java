package silbertinte.alchemie;

import java.util.List;
import java.util.Map;
import java.util.function.ToIntBiFunction;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.NonNullList;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.TagKey;
import net.minecraft.world.Container;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.WorldlyContainer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.jspecify.annotations.Nullable;
import silbertinte.Element;
import silbertinte.Essenz;
import silbertinte.Registro;
import silbertinte.rohre.Rohrnetz;

/** Embudo (ranura 0), hornillo (ranura 1), la reserva de esencias, la valvula y la salida por tuberias. */
public class DekanterEntity extends BlockEntity implements WorldlyContainer {
    static final TagKey<Item> BASE = TagKey.create(Registries.ITEM, Registro.id("essenz/silber"));
    static final int TRONCO = 8, ESENCIA = 2;
    static final int EMBUDO = 0, HORNILLO = 1;

    final Essenz essenz = new Essenz(64);
    private final NonNullList<ItemStack> ranuras = NonNullList.withSize(2, ItemStack.EMPTY);
    /** Ticks que le quedan al fuego. */
    private int fuego;
    /** Elemento que deja salir la valvula, puede ser un compuesto; null = automatica. Agotado, espera: no suelta otra cosa. */
    private @Nullable Element valvula;
    /** En automatica, por donde va la vuelta de las tuberias. */
    private int turno;

    public DekanterEntity(BlockPos pos, BlockState state) { super(Alchemie.DEKANTER_ENTIDAD.get(), pos, state); }

    static boolean destilable(ItemStack s) { return s.is(BASE) || !Essenz.de(s).isEmpty(); }

    boolean encendido() { return fuego > 0; }

    @Nullable Element valvula() { return valvula; }

    /** Lo que sale al adherir. */
    @Nullable Element sale() { return valvula != null ? valvula : essenz.dominante(); }

    /** Pasa al siguiente elemento que haya, luego a los compuestos posibles y tras el ultimo a automatica. */
    @Nullable Element girar() {
        Element[] todos = Element.values();
        Element siguiente = null;
        for (int i = valvula == null ? 0 : valvula.ordinal() + 1; i < todos.length && siguiente == null; i++)
            if (essenz.disponible(todos[i]) > 0) siguiente = todos[i];
        valvula = siguiente;
        cambiado();
        return valvula;
    }

    /**
     * Ofrece a las tuberias hasta 8 de lo que deja salir la valvula y descuenta lo que acepten.
     * En automatica va un elemento tras otro, saltando los que nadie quiere.
     */
    int repartir(ToIntBiFunction<Element, Integer> empujar) {
        Element[] todos = Element.values();
        for (int i = 0; i < (valvula == null ? todos.length : 1); i++) {
            Element e = valvula != null ? valvula : todos[(turno + i) % todos.length];
            // en automatica no se mezcla: cada cosa sale tal como esta
            if (valvula == null && e.a != null) continue;
            int n = Math.min(Essenz.COSTE, essenz.disponible(e));
            int hecho = n > 0 ? empujar.applyAsInt(e, n) : 0;
            if (hecho > 0) {
                essenz.extraer(e, hecho);
                turno = e.ordinal() + 1;
                cambiado();
                return hecho;
            }
        }
        return 0;
    }

    static void tick(Level level, BlockPos pos, BlockState state, DekanterEntity d) {
        ServerLevel servidor = (ServerLevel) level;
        if (d.fuego > 0) {
            d.fuego--;
            d.setChanged();
        }
        // se reenciende en el mismo tick, asi LIT no parpadea entre una pieza y otra
        if (d.fuego == 0 && d.hayTrabajo()) d.fuego = HornilloEntity.quemar(servidor, d, HORNILLO);
        if (level.getGameTime() % 20 == 0) {
            if (d.fuego > 0) d.gotear(servidor);
            d.repartir((e, n) -> Rohrnetz.empujar(servidor, List.of(pos, pos.above()), e, n));
        }
        BlockState ahora = d.getBlockState();
        if (ahora.getValue(Dekanter.LIT) != d.fuego > 0) level.setBlockAndUpdate(pos, ahora.setValue(Dekanter.LIT, d.fuego > 0));
    }

    private List<Element> salida(ItemStack s) { return s.is(BASE) ? List.of(Element.SILBER) : Essenz.de(s); }

    private boolean hayTrabajo() {
        ItemStack s = getItem(EMBUDO);
        return !s.isEmpty() && salida(s).stream().anyMatch(e -> essenz.cantidad(e) < essenz.tope);
    }

    private void gotear(ServerLevel level) {
        ItemStack s = getItem(EMBUDO);
        if (s.isEmpty()) return;
        int color = 0, sumado = 0;
        for (Element e : salida(s)) {
            int n = essenz.sumar(e, s.is(BASE) ? TRONCO : ESENCIA);
            if (n > 0) color = e.color;
            sumado += n;
        }
        if (sumado == 0) return; // lleno: el objeto espera
        s.shrink(1);
        cambiado();
        // burbujas tras la ventana de la caldera y gota en la boca de la tuberia
        particulas(level, new DustParticleOptions(color, 1), 11.25, 30, 8, 4, .1);
        particulas(level, ParticleTypes.BUBBLE_POP, 10.5, 13, 3.4, 5, .08);
        particulas(level, ParticleTypes.FALLING_WATER, 3.5, 13.6, 8, 1, 0);
        Dekanter.sonar(level, worldPosition, SoundEvents.POINTED_DRIPSTONE_DRIP_WATER);
    }

    /** Particulas en un punto del modelo (en dieciseisavos, mirando al norte). */
    private void particulas(ServerLevel level, ParticleOptions que, double x, double y, double z, int n, double abre) {
        Direction d = getBlockState().getValue(Dekanter.FACING);
        double px = x, pz = z;
        if (d == Direction.EAST) { px = 16 - z; pz = x; }
        else if (d == Direction.SOUTH) { px = 16 - x; pz = 16 - z; }
        else if (d == Direction.WEST) { px = z; pz = 16 - x; }
        level.sendParticles(que, worldPosition.getX() + px / 16, worldPosition.getY() + y / 16, worldPosition.getZ() + pz / 16, n, abre, abre, abre, 0);
    }

    /** Guarda y ajusta el nivel y el color del deposito. */
    void cambiado() {
        setChanged();
        int total = essenz.guardar().values().stream().mapToInt(Integer::intValue).sum();
        Element color = sale();
        BlockState s = getBlockState().setValue(Dekanter.NIVEL, total == 0 ? 0 : Math.min(3, 1 + (total - 1) / 21))
            .setValue(Dekanter.FARBE, color == null ? Element.SILBER : color);
        if (s != getBlockState()) level.setBlockAndUpdate(worldPosition, s);
    }

    /** Lo que ve una tolva desde la mitad de arriba. */
    WorldlyContainer embudo() {
        DekanterEntity d = this;
        return new WorldlyContainer() {
            @Override public int[] getSlotsForFace(Direction cara) { return cara == Direction.DOWN ? new int[0] : new int[] {EMBUDO}; }
            @Override public boolean canPlaceItemThroughFace(int i, ItemStack s, @Nullable Direction cara) { return d.canPlaceItem(i, s); }
            @Override public boolean canTakeItemThroughFace(int i, ItemStack s, Direction cara) { return false; }
            @Override public boolean canPlaceItem(int i, ItemStack s) { return i == EMBUDO && d.canPlaceItem(i, s); }
            @Override public int getContainerSize() { return d.getContainerSize(); }
            @Override public boolean isEmpty() { return d.isEmpty(); }
            @Override public ItemStack getItem(int i) { return d.getItem(i); }
            @Override public ItemStack removeItem(int i, int n) { return d.removeItem(i, n); }
            @Override public ItemStack removeItemNoUpdate(int i) { return d.removeItemNoUpdate(i); }
            @Override public void setItem(int i, ItemStack s) { d.setItem(i, s); }
            @Override public void setChanged() { d.setChanged(); }
            @Override public boolean stillValid(Player p) { return d.stillValid(p); }
            @Override public void clearContent() { d.clearContent(); }
        };
    }

    @Override
    protected void saveAdditional(ValueOutput out) {
        super.saveAdditional(out);
        ContainerHelper.saveAllItems(out, ranuras);
        out.store("essenz", Essenz.CODEC, essenz.guardar());
        out.putInt("fuego", fuego);
        if (valvula != null) out.store("valvula", Element.CODEC, valvula);
    }

    @Override
    protected void loadAdditional(ValueInput in) {
        super.loadAdditional(in);
        ranuras.clear();
        ContainerHelper.loadAllItems(in, ranuras);
        essenz.cargar(in.read("essenz", Essenz.CODEC).orElse(Map.of()));
        fuego = in.getIntOr("fuego", 0);
        valvula = in.read("valvula", Element.CODEC).orElse(null);
    }

    @Override public int getContainerSize() { return ranuras.size(); }
    @Override public boolean isEmpty() { return ranuras.stream().allMatch(ItemStack::isEmpty); }
    @Override public ItemStack getItem(int i) { return ranuras.get(i); }
    @Override public ItemStack removeItem(int i, int n) {
        ItemStack s = ContainerHelper.removeItem(ranuras, i, n);
        setChanged();
        return s;
    }
    @Override public ItemStack removeItemNoUpdate(int i) { return ContainerHelper.takeItem(ranuras, i); }
    @Override public void setItem(int i, ItemStack s) {
        ranuras.set(i, s);
        setChanged();
    }
    @Override public boolean canPlaceItem(int i, ItemStack s) { return i == EMBUDO ? destilable(s) : HornilloEntity.combustible(s); }
    /** Solo sale lo que ya no arde, como el cubo vacio. */
    @Override public boolean canTakeItem(Container destino, int i, ItemStack s) { return i == HORNILLO && !HornilloEntity.combustible(s); }
    @Override public int[] getSlotsForFace(Direction cara) { return new int[] {cara == Direction.UP ? EMBUDO : HORNILLO}; }
    @Override public boolean canPlaceItemThroughFace(int i, ItemStack s, @Nullable Direction cara) { return canPlaceItem(i, s); }
    @Override public boolean canTakeItemThroughFace(int i, ItemStack s, Direction cara) { return cara == Direction.DOWN && !HornilloEntity.combustible(s); }
    @Override public boolean stillValid(Player p) { return Container.stillValidBlockEntity(this, p); }
    @Override public void clearContent() { ranuras.clear(); }
}
