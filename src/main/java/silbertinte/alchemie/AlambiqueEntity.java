package silbertinte.alchemie;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.jspecify.annotations.Nullable;
import silbertinte.Element;
import silbertinte.Essenz;
import silbertinte.Liquido;
import silbertinte.rohre.Rohre;
import silbertinte.rohre.Vasija;

/** Agua, lo que se destila y la tinta que sale, siempre de una sola clase: un tronco pide justo tanta agua como tinta da. */
public class AlambiqueEntity extends BlockEntity implements Vasija {
    static final int TOPE = Rohre.CUBO;
    /** Piezas que caben a la vez y calor que pide cada una (un hornillo da 1 cada medio segundo). */
    private static final int MONTON = 16, CALOR = 4;

    private ItemStack madera = ItemStack.EMPTY;
    private int agua, menge, calor;
    private @Nullable Element element;

    public AlambiqueEntity(BlockPos pos, BlockState state) { super(Alchemie.ALAMBIQUE_ENTIDAD.get(), pos, state); }

    /** Tinta que da un objeto y agua que pide; 0 si no se destila. */
    static int da(ItemStack s) { return s.is(DekanterEntity.BASE) ? DekanterEntity.TRONCO : Essenz.de(s).isEmpty() ? 0 : DekanterEntity.ESENCIA; }

    private static Element de(ItemStack s) { return s.is(DekanterEntity.BASE) ? Element.SILBER : Essenz.de(s).getFirst(); }

    int agua() { return agua; }

    ItemStack madera() { return madera; }

    @Override public @Nullable Liquido liquido() { return element == null ? null : Liquido.de(element); }

    @Override public int menge() { return menge; }

    @Override public boolean gastar(int n) {
        if (menge < n) return false;
        menge -= n;
        if (menge == 0) element = null;
        cambiado();
        return true;
    }

    int echarAgua(int n) {
        int cabe = Math.min(n, TOPE - agua);
        if (cabe > 0) {
            agua += cabe;
            cambiado();
        }
        return Math.max(cabe, 0);
    }

    /** Echa una pieza. No mezcla: si queda otra tinta dentro, no entra. */
    boolean meter(ItemStack s, boolean infinito) {
        if (menge > 0 && element != de(s)) return false;
        if (!madera.isEmpty() && (!ItemStack.isSameItemSameComponents(madera, s) || madera.getCount() >= MONTON)) return false;
        madera = s.copyWithCount(madera.getCount() + 1);
        if (!infinito) s.shrink(1);
        setChanged();
        return true;
    }

    /** Lo que sabe el embudo: solo echa una pieza cuando hay agua y sitio exactos para ella. */
    boolean pide(ItemStack s) {
        int n = da(s);
        return n > 0 && madera.isEmpty() && agua >= n && menge + n <= TOPE && (menge == 0 || element == de(s));
    }

    ItemStack sacarMadera() {
        ItemStack s = madera;
        madera = ItemStack.EMPTY;
        setChanged();
        return s;
    }

    static void tick(Level level, BlockPos pos, BlockState state, AlambiqueEntity a) {
        if (a.madera.isEmpty() || level.getGameTime() % 10 != 0 || !(level instanceof ServerLevel servidor)) return;
        int n = da(a.madera);
        if (n == 0) { // cambio de etiquetas: se devuelve
            Block.popResource(level, pos, a.sacarMadera());
            return;
        }
        if (a.menge + n > TOPE) return; // lleno: espera
        int calor = HornilloEntity.calor(servidor, pos.below());
        if (calor == 0) return;
        a.particulas(servidor, ParticleTypes.BUBBLE_POP, .9, 2);
        a.setChanged();
        if ((a.calor += calor) < CALOR) return;
        a.calor = 0;
        Element e = de(a.madera);
        boolean tronco = a.madera.is(DekanterEntity.BASE);
        a.madera.shrink(1);
        if (a.agua < n) { // sin agua se quema
            if (tronco) Block.popResource(level, pos.above(), new ItemStack(Items.CHARCOAL));
            a.particulas(servidor, ParticleTypes.LARGE_SMOKE, 1, 8);
            Dekanter.sonar(level, pos, SoundEvents.FIRE_EXTINGUISH);
        } else {
            a.agua -= n;
            a.element = e;
            a.menge += n;
            a.particulas(servidor, new DustParticleOptions(e.color, 1), 1, 6);
            Dekanter.sonar(level, pos, SoundEvents.BREWING_STAND_BREW);
        }
        a.cambiado();
    }

    private void particulas(ServerLevel level, ParticleOptions que, double y, int n) {
        level.sendParticles(que, worldPosition.getX() + .5, worldPosition.getY() + y, worldPosition.getZ() + .5, n, .15, .05, .15, 0);
    }

    /** Guarda y pone el visor de acuerdo con lo que hay. */
    private void cambiado() {
        setChanged();
        BlockState s = getBlockState().setValue(AlambiqueBlock.AGUA, (agua * 8 + TOPE - 1) / TOPE).setValue(AlambiqueBlock.TINTA, (menge * 4 + TOPE - 1) / TOPE)
            .setValue(AlambiqueBlock.FARBE, element == null ? Element.SILBER : element);
        if (level != null && s != getBlockState()) level.setBlockAndUpdate(worldPosition, s);
    }

    /** Al romperlo suelta lo que no se ha destilado. */
    @Override public void preRemoveSideEffects(BlockPos pos, BlockState state) {
        super.preRemoveSideEffects(pos, state);
        if (level != null && !madera.isEmpty()) Block.popResource(level, pos, sacarMadera());
    }

    @Override protected void saveAdditional(ValueOutput out) {
        super.saveAdditional(out);
        if (!madera.isEmpty()) out.store("madera", ItemStack.CODEC, madera);
        out.putInt("agua", agua);
        out.putInt("menge", menge);
        out.putInt("calor", calor);
        if (element != null) out.store("element", Element.CODEC, element);
    }

    @Override protected void loadAdditional(ValueInput in) {
        super.loadAdditional(in);
        madera = in.read("madera", ItemStack.CODEC).orElse(ItemStack.EMPTY);
        agua = Math.clamp(in.getIntOr("agua", 0), 0, TOPE);
        element = in.read("element", Element.CODEC).orElse(null);
        menge = element == null ? 0 : Math.clamp(in.getIntOr("menge", 0), 0, TOPE);
        calor = in.getIntOr("calor", 0);
    }
}
