package silbertinte.rohre;

import java.util.List;
import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.component.CustomModelData;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.jspecify.annotations.Nullable;
import silbertinte.Liquido;

/** Contenido de un bote. El aspecto va entero en el estado del bloque. */
public class TintenglasEntity extends BlockEntity implements Vasija {
    public static final int TOPE = 128;

    private @Nullable Liquido liquido;
    private int menge;
    private boolean etikett;

    public TintenglasEntity(BlockPos pos, BlockState state) { super(Rohre.GLAS_ENTIDAD.get(), pos, state); }

    /** Lo que contiene o reserva; null si esta vacio y sin etiqueta. */
    @Override public @Nullable Liquido liquido() { return liquido; }

    /** Un deposito guarda lo que ocho botes. */
    public int tope() { return getBlockState().getBlock() instanceof DepositoBlock ? 8 * TOPE : TOPE; }

    @Override public int menge() { return menge; }

    public boolean etikett() { return etikett; }

    /** Suma sin mezclar y devuelve lo que ha cabido. */
    public int sumar(Liquido e, int n) {
        if (liquido != null && liquido != e) return 0;
        int cabe = Math.min(n, tope() - menge);
        if (cabe <= 0) return 0;
        liquido = e;
        menge += cabe;
        actualizar();
        return cabe;
    }

    @Override public boolean gastar(int n) {
        if (menge < n) return false;
        menge -= n;
        if (menge == 0 && !etikett) liquido = null;
        actualizar();
        return true;
    }

    void etiquetar(Liquido e) {
        liquido = e;
        etikett = true;
        actualizar();
    }

    void quitarEtiqueta() {
        etikett = false;
        if (menge == 0) liquido = null;
        actualizar();
    }

    private int nivel() { return (menge * 8 + tope() - 1) / tope(); }

    /** Guarda y pone el estado de acuerdo con el contenido. */
    public void actualizar() {
        setChanged();
        BlockState s = getBlockState().setValue(TintenglasBlock.NIVEL, nivel()).setValue(TintenglasBlock.ETIQUETA, etikett)
            .setValue(TintenglasBlock.ELEMENTO, liquido == null ? Liquido.SILBER : liquido);
        if (level != null && s != getBlockState()) level.setBlock(worldPosition, s, Block.UPDATE_ALL);
    }

    Glas glas() { return new Glas(Optional.ofNullable(liquido), menge, etikett); }

    private void poner(Glas g) {
        liquido = g.element().orElse(null);
        menge = liquido == null ? 0 : Math.clamp(g.menge(), 0, tope());
        etikett = g.etikett() && liquido != null;
    }

    @Override protected void saveAdditional(ValueOutput out) {
        super.saveAdditional(out);
        out.store("glas", Glas.CODEC, glas());
    }

    @Override protected void loadAdditional(ValueInput in) {
        super.loadAdditional(in);
        poner(in.read("glas", Glas.CODEC).orElse(Glas.VACIO));
    }

    @Override protected void applyImplicitComponents(DataComponentGetter c) {
        super.applyImplicitComponents(c);
        poner(c.getOrDefault(Rohre.GLAS.get(), Glas.VACIO));
    }

    /** El objeto se lleva el contenido y lo que necesita su modelo para dibujarlo. */
    @Override protected void collectImplicitComponents(DataComponentMap.Builder c) {
        super.collectImplicitComponents(c);
        if (liquido == null) return;
        c.set(Rohre.GLAS.get(), glas());
        c.set(DataComponents.CUSTOM_MODEL_DATA, new CustomModelData(List.of((float) nivel()), List.of(etikett),
            List.of(liquido.getSerializedName()), List.of(liquido.color)));
    }

    @Override public void removeComponentsFromTag(ValueOutput out) { out.discard("glas"); }
}
