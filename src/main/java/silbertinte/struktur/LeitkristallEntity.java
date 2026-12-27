package silbertinte.struktur;

import java.util.HashSet;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;
import silbertinte.Element;
import silbertinte.Registro;

/** Toma magia de los cristales cercanos (o de otro Leitkristall) y la lleva a su destino. */
public final class LeitkristallEntity extends BlockEntity {
    public static final TagKey<Block> CRISTALES = TagKey.create(Registries.BLOCK, Registro.id("kristalle"));
    static final int ALCANCE = 16, CERCA = 2;

    @Nullable BlockPos destino;
    /** Color y ticks que le quedan a la magia recibida de otro Leitkristall. */
    private int colorRecibido, vida;

    LeitkristallEntity(BlockPos pos, BlockState state) { super(Strukturen.leitEntidad.get(), pos, state); }

    void enlazar(@Nullable BlockPos a) {
        destino = a == null ? null : a.immutable();
        setChanged();
    }

    /** Enlaza origen con destino si esta al alcance y no cierra un bucle. */
    static boolean enlazar(Level level, BlockPos origen, BlockPos destino) {
        if (!(level.getBlockEntity(origen) instanceof LeitkristallEntity fuente) || origen.equals(destino)
            || origen.distSqr(destino) > ALCANCE * ALCANCE
            || !(level.getBlockEntity(destino) instanceof LeitkristallEntity || level.getBlockEntity(destino) instanceof KlangkreisEntity))
            return false;
        Set<BlockPos> vistos = new HashSet<>();
        for (BlockPos p = destino; p != null && vistos.add(p); p = level.getBlockEntity(p) instanceof LeitkristallEntity l ? l.destino : null)
            if (p.equals(origen)) return false;
        fuente.enlazar(destino);
        return true;
    }

    /** Color del primer cristal cercano, o -1. */
    private int colorCristal(Level level) {
        for (BlockPos p : BlockPos.betweenClosed(worldPosition.offset(-CERCA, -CERCA, -CERCA), worldPosition.offset(CERCA, CERCA, CERCA))) {
            BlockState s = level.getBlockState(p);
            if (!s.is(CRISTALES)) continue;
            String id = BuiltInRegistries.BLOCK.getKey(s.getBlock()).getPath();
            for (Element e : Element.values()) if (id.equals("kristall_" + e.getSerializedName())) return e.color;
            return 0xB57BFF;
        }
        return -1;
    }

    void tick(ServerLevel level) {
        if (vida > 0) vida--;
        if (destino == null || level.getGameTime() % 10 != 0 || !level.isLoaded(destino)) return;
        int color = colorCristal(level);
        if (color < 0 && vida > 0) color = colorRecibido;
        if (color < 0) return;
        BlockEntity llega = level.getBlockEntity(destino);
        double alto;
        if (llega instanceof LeitkristallEntity otro) {
            otro.colorRecibido = color;
            otro.vida = 25;
            alto = .7;
        } else if (llega instanceof KlangkreisEntity circulo) {
            circulo.recargar();
            alto = 1.1;
        } else return;
        Vec3 a = Vec3.atBottomCenterOf(worldPosition).add(0, .7, 0), b = Vec3.atBottomCenterOf(destino).add(0, alto, 0);
        int pasos = (int) Math.ceil(a.distanceTo(b) * 3);
        var polvo = new DustParticleOptions(color, .7F);
        for (int i = 0; i <= pasos; i++) {
            Vec3 p = a.lerp(b, (double) i / pasos);
            level.sendParticles(polvo, p.x, p.y, p.z, 1, 0, 0, 0, 0);
        }
    }

    @Override
    protected void saveAdditional(ValueOutput out) {
        super.saveAdditional(out);
        out.storeNullable("destino", BlockPos.CODEC, destino);
    }

    @Override
    protected void loadAdditional(ValueInput in) {
        super.loadAdditional(in);
        destino = in.read("destino", BlockPos.CODEC).orElse(null);
    }
}
