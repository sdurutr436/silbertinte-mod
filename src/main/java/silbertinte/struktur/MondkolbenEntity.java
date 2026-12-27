package silbertinte.struktur;

import java.util.EnumMap;
import java.util.Map;
import java.util.function.Function;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.jspecify.annotations.Nullable;
import silbertinte.Element;
import silbertinte.Essenz;
import silbertinte.Registro;
import silbertinte.rohre.Rohrnetz;

/** Gran alambique: reserva grande de esencias, calor propio y entrada por tolva. */
public final class MondkolbenEntity extends KernEntity {
    /** Esencia que dan un tronco de plata y un objeto con esencia. */
    static final int POR_TRONCO = 8, POR_OBJETO = 4;
    final Essenz essenz = new Essenz(256);

    MondkolbenEntity(BlockPos pos, BlockState state) { super(Strukturen.mondEntidad.get(), pos, state, 9); }

    static Map<Element, Integer> esencia(ItemStack s) {
        Map<Element, Integer> r = new EnumMap<>(Element.class);
        Item tronco = Registro.objeto("silberstamm");
        if (tronco != Items.AIR && s.is(tronco)) r.put(Element.SILBER, POR_TRONCO);
        else for (Element e : Essenz.de(s)) r.put(e, POR_OBJETO);
        return r;
    }

    /** Destila un objeto si cabe algo de lo que da. */
    boolean destilar(Map<Element, Integer> da) {
        if (da.entrySet().stream().noneMatch(e -> essenz.cantidad(e.getKey()) < essenz.tope)) return false;
        da.forEach(essenz::sumar);
        setChanged();
        return true;
    }

    @Override public boolean canPlaceItem(int i, ItemStack s) { return !esencia(s).isEmpty(); }

    /** Por las tuberias salen hasta 16 por segundo, un elemento tras otro. */
    private void repartir(ServerLevel level) {
        var piezas = BlockPos.betweenClosedStream(worldPosition.offset(-1, -1, -1), worldPosition.offset(1, 1, 1))
            .map(BlockPos::immutable).toList();
        int quedan = 16;
        for (Element e : Element.values()) {
            if (quedan == 0) break;
            if (essenz.cantidad(e) == 0) continue;
            int dado = Rohrnetz.empujar(level, piezas, e, Math.min(quedan, essenz.cantidad(e)));
            if (dado > 0 && essenz.gastar(e, dado)) setChanged();
            quedan -= dado;
        }
    }

    @Override
    void tick(ServerLevel level) {
        super.tick(level);
        if (level.getGameTime() % 20 == 5) repartir(level);
        if (level.getGameTime() % 10 != 0) return;
        for (ItemStack s : ranuras) {
            if (s.isEmpty() || !destilar(esencia(s))) continue;
            s.shrink(1);
            burbujas(level, 6);
            level.playSound(null, worldPosition, SoundEvents.BREWING_STAND_BREW, SoundSource.BLOCKS, .5F, 1.4F);
            break;
        }
    }

    private void burbujas(ServerLevel level, int n) {
        Element d = essenz.dominante();
        level.sendParticles(new DustParticleOptions((d == null ? Element.SILBER : d).color, 1),
            worldPosition.getX() + .5, worldPosition.getY() + 1.7, worldPosition.getZ() + .5, n, .5, .2, .2, 0);
    }

    private static @Nullable Element tintaDe(ItemStack s, Function<String, Item> objeto) {
        for (Element e : Element.values()) {
            Item i = objeto.apply("tinta_" + e.getSerializedName());
            if (i != Items.AIR && s.is(i)) return e;
        }
        return null;
    }

    /** Lo que sale al vaciar sobre el matraz un tintero o una tinta: null si no es ni una cosa ni otra, EMPTY si falta esencia. */
    @Nullable ItemStack verter(ItemStack en, Function<String, Item> objeto) {
        Element tinta = tintaDe(en, objeto);
        Item vacio = objeto.apply("tintero");
        if (en.isEmpty() || tinta == null && !(vacio != Items.AIR && en.is(vacio))) return null;
        Element r = essenz.verter(tinta);
        if (r == null) return ItemStack.EMPTY;
        ItemStack sale = new ItemStack(objeto.apply("tinta_" + r.getSerializedName()));
        if (tinta != null) sale.setDamageValue(en.getDamageValue()); // adherir no rellena el tintero
        setChanged();
        return sale;
    }

    @Override
    InteractionResult usar(ItemStack stack, Player player, InteractionHand hand) {
        if (!(level instanceof ServerLevel servidor))
            return stack.isEmpty() ? InteractionResult.TRY_WITH_EMPTY_HAND : InteractionResult.SUCCESS;
        ItemStack sale = verter(stack, Registro::objeto);
        if (sale != null) {
            if (sale.isEmpty()) player.sendOverlayMessage(Component.translatable("silbertinte.mondkolben.falta"));
            else {
                if (stack.getCount() == 1) player.setItemInHand(hand, sale);
                else {
                    stack.shrink(1);
                    player.getInventory().placeItemBackInInventory(sale, net.minecraft.util.Prediction.SERVER_ONLY);
                }
                level.playSound(null, worldPosition, SoundEvents.BOTTLE_FILL, SoundSource.BLOCKS, 1, 1);
            }
            return InteractionResult.SUCCESS;
        }
        Map<Element, Integer> da = esencia(stack);
        if (!da.isEmpty() && destilar(da)) {
            if (!player.isCreative()) stack.shrink(1);
            burbujas(servidor, 12);
            level.playSound(null, worldPosition, SoundEvents.BREWING_STAND_BREW, SoundSource.BLOCKS, 1, 1.2F);
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.TRY_WITH_EMPTY_HAND;
    }

    @Override
    InteractionResult usarVacio(Player player) {
        if (level.isClientSide()) return InteractionResult.SUCCESS;
        MutableComponent texto = Component.translatable("silbertinte.mondkolben.contiene");
        for (Element e : Element.values())
            if (essenz.cantidad(e) > 0) texto.append(" ").append(e.nombre()).append(" " + essenz.cantidad(e));
        player.sendOverlayMessage(texto);
        return InteractionResult.SUCCESS;
    }

    @Override
    protected void saveAdditional(ValueOutput out) {
        super.saveAdditional(out);
        out.store("essenz", Essenz.CODEC, essenz.guardar());
    }

    @Override
    protected void loadAdditional(ValueInput in) {
        super.loadAdditional(in);
        essenz.cargar(in.read("essenz", Essenz.CODEC).orElse(Map.of()));
    }
}
