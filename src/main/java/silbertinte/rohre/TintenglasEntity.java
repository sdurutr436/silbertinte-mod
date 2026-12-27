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
import silbertinte.Element;

/** Contenido de un bote. El aspecto va entero en el estado del bloque. */
public class TintenglasEntity extends BlockEntity {
    public static final int TOPE = 128;

    private @Nullable Element element;
    private int menge;
    private boolean etikett;

    public TintenglasEntity(BlockPos pos, BlockState state) { super(Rohre.GLAS_ENTIDAD.get(), pos, state); }

    /** El elemento que contiene o reserva; null si esta vacio y sin etiqueta. */
    public @Nullable Element element() { return element; }

    public int menge() { return menge; }

    public boolean etikett() { return etikett; }

    /** Suma tinta sin mezclar y devuelve lo que ha cabido. */
    public int sumar(Element e, int n) {
        if (element != null && element != e) return 0;
        int cabe = Math.min(n, TOPE - menge);
        if (cabe <= 0) return 0;
        element = e;
        menge += cabe;
        actualizar();
        return cabe;
    }

    boolean gastar(int n) {
        if (menge < n) return false;
        menge -= n;
        if (menge == 0 && !etikett) element = null;
        actualizar();
        return true;
    }

    void etiquetar(Element e) {
        element = e;
        etikett = true;
        actualizar();
    }

    void quitarEtiqueta() {
        etikett = false;
        if (menge == 0) element = null;
        actualizar();
    }

    static int nivel(int menge) { return (menge * 8 + TOPE - 1) / TOPE; }

    /** Guarda y pone el estado de acuerdo con el contenido. */
    void actualizar() {
        setChanged();
        BlockState s = getBlockState().setValue(TintenglasBlock.NIVEL, nivel(menge)).setValue(TintenglasBlock.ETIQUETA, etikett)
            .setValue(TintenglasBlock.ELEMENTO, element == null ? Element.SILBER : element);
        if (level != null && s != getBlockState()) level.setBlock(worldPosition, s, Block.UPDATE_ALL);
    }

    Glas glas() { return new Glas(Optional.ofNullable(element), menge, etikett); }

    private void poner(Glas g) {
        element = g.element().orElse(null);
        menge = element == null ? 0 : Math.clamp(g.menge(), 0, TOPE);
        etikett = g.etikett() && element != null;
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
        if (element == null) return;
        c.set(Rohre.GLAS.get(), glas());
        c.set(DataComponents.CUSTOM_MODEL_DATA, new CustomModelData(List.of((float) nivel(menge)), List.of(etikett),
            List.of(element.getSerializedName()), List.of(element.color)));
    }

    @Override public void removeComponentsFromTag(ValueOutput out) { out.discard("glas"); }
}
