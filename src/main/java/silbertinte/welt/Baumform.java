package silbertinte.welt;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.structure.BoundingBox;

/**
 * La forma del arbol de plata gigante: tramos de tronco (raices, fuste torcido y ramas) y matas de hojas, en
 * coordenadas relativas al pie. Sale entera de la semilla, y lo que hay en cada bloque solo depende de su posicion,
 * asi que da igual en que orden se dibujen los chunks.
 */
public final class Baumform {
    /** Tramo de madera de a hasta b con radio de ra a rb. El fuste ademas lleva nervios que giran al subir. */
    private record Tramo(float ax, float ay, float az, float bx, float by, float bz, float ra, float rb, boolean fuste) {}

    private record Mata(float x, float y, float z, float rx, float ry, long sal) {}

    private final List<Tramo> tramos = new ArrayList<>();
    private final List<Mata> matas = new ArrayList<>();
    private final float giro;
    public final BoundingBox caja;

    public Baumform(long semilla) {
        RandomSource r = RandomSource.create(semilla);
        giro = r.nextFloat() * Mth.TWO_PI;
        float alto = 57 + r.nextInt(8), grueso = 3.6F + r.nextFloat() * .7F, cima = alto * .7F;

        // fuste: se inclina y se retuerce poco a poco
        int pasos = 6;
        float[][] eje = new float[pasos + 1][];
        float x = 0, z = 0, ix = entre(r, -.9F, .9F), iz = entre(r, -.9F, .9F);
        for (int i = 0; i <= pasos; i++) {
            eje[i] = new float[] {x, cima * i / pasos, z};
            x += ix + entre(r, -1.1F, 1.1F);
            z += iz + entre(r, -1.1F, 1.1F);
        }
        tramos.add(new Tramo(0, -5, 0, 0, 0, 0, grueso * 1.6F, grueso * 1.6F, true));
        for (int i = 0; i < pasos; i++)
            for (int k = 0; k < 2; k++) { // dos trozos por paso, para que el pie ensanche en curva
                float[] a = medio(eje[i], eje[i + 1], k / 2F), b = medio(eje[i], eje[i + 1], (k + 1) / 2F);
                tramos.add(new Tramo(a[0], a[1], a[2], b[0], b[1], b[2], radio(grueso, a[1], cima), radio(grueso, b[1], cima), true));
            }

        // raices: salen a media altura del pie y se hunden
        int raices = 6 + r.nextInt(2);
        for (int i = 0; i < raices; i++) {
            float a = giro + i * Mth.TWO_PI / raices + entre(r, -.3F, .3F), largo = entre(r, 10, 15);
            curva(punto(0, a, grueso * .6F, entre(r, 6, 9)), punto(0, a, grueso + 5, 4), punto(0, a + entre(r, -.4F, .4F), largo, -4),
                2.8F, 1.2F);
        }

        // ramas grandes, cada una a su altura y repartidas en espiral
        int ramas = 7;
        for (int i = 0; i < ramas; i++) {
            float y = alto * (.43F + .27F * i / (ramas - 1)), a = giro + i * 2.4F + entre(r, -.3F, .3F);
            float largo = entre(r, 14, 19) * (1 - .2F * i / ramas);
            float[] de = enEje(eje, y, cima), hasta = punto(de, a, largo, entre(r, 5, 11));
            float[] codo = punto(de, a + entre(r, -.4F, .4F), largo * .55F, entre(r, 0, 3));
            curva(de, codo, hasta, grueso * .5F, 1.1F);
            mata(r, hasta, entre(r, 6.5F, 8), entre(r, 3.8F, 4.8F));
            for (int lado : new int[] {-1, 1}) { // y cada una se divide
                float[] nudo = medio(codo, hasta, entre(r, .1F, .7F));
                float[] fin = punto(nudo, a + lado * entre(r, .7F, 1.3F), entre(r, 6, 9), entre(r, 2, 6));
                curva(nudo, medio(nudo, fin, .5F), fin, 1.4F, .9F);
                mata(r, fin, entre(r, 4.5F, 6), entre(r, 3, 3.8F));
            }
        }

        // el fuste acaba en tres guias
        float[] horqueta = eje[pasos];
        for (int i = 0; i < 3; i++) {
            float[] fin = punto(horqueta, giro + 1 + i * 2.1F + entre(r, -.4F, .4F), entre(r, 6, 11), alto - cima - entre(r, 0, 7));
            curva(horqueta, punto(horqueta, giro + 1 + i * 2.1F, 2, (fin[1] - horqueta[1]) * .6F), fin, grueso * .5F, 1);
            mata(r, fin, entre(r, 7, 9), entre(r, 4.5F, 6));
        }

        int menorX = 0, menorZ = 0, mayorX = 0, mayorY = 0, mayorZ = 0;
        for (Mata m : matas) {
            menorX = Math.min(menorX, Mth.floor(m.x - m.rx));
            menorZ = Math.min(menorZ, Mth.floor(m.z - m.rx));
            mayorX = Math.max(mayorX, Mth.ceil(m.x + m.rx));
            mayorY = Math.max(mayorY, Mth.ceil(m.y + m.ry));
            mayorZ = Math.max(mayorZ, Mth.ceil(m.z + m.rx));
        }
        caja = new BoundingBox(Math.min(menorX, -18), -6, Math.min(menorZ, -18), Math.max(mayorX, 18), mayorY, Math.max(mayorZ, 18));
    }

    private static float entre(RandomSource r, float a, float b) {
        return a + r.nextFloat() * (b - a);
    }

    private static float radio(float grueso, float y, float cima) {
        float pie = Math.max(0, 1 - y / 10);
        return grueso * (1 - .4F * y / cima + .6F * pie * pie);
    }

    private static float[] medio(float[] a, float[] b, float t) {
        return new float[] {Mth.lerp(t, a[0], b[0]), Mth.lerp(t, a[1], b[1]), Mth.lerp(t, a[2], b[2])};
    }

    private static float[] punto(float[] de, float angulo, float distancia, float subida) {
        return new float[] {de[0] + Mth.cos(angulo) * distancia, de[1] + subida, de[2] + Mth.sin(angulo) * distancia};
    }

    private static float[] punto(float origen, float angulo, float distancia, float y) {
        return new float[] {Mth.cos(angulo) * distancia, y, Mth.sin(angulo) * distancia};
    }

    private static float[] enEje(float[][] eje, float y, float cima) {
        float f = Mth.clamp(y / cima, 0, .999F) * (eje.length - 1);
        return medio(eje[(int) f], eje[(int) f + 1], f - (int) f);
    }

    /** Curva de Bezier en cuatro tramos. */
    private void curva(float[] a, float[] codo, float[] b, float ra, float rb) {
        float[] antes = a;
        for (int i = 1; i <= 4; i++) {
            float t = i / 4F;
            float[] p = medio(medio(a, codo, t), medio(codo, b, t), t);
            tramos.add(new Tramo(antes[0], antes[1], antes[2], p[0], p[1], p[2], Mth.lerp((i - 1) / 4F, ra, rb), Mth.lerp(t, ra, rb), false));
            antes = p;
        }
    }

    private void mata(RandomSource r, float[] p, float rx, float ry) {
        matas.add(new Mata(p[0], p[1] + 1, p[2], rx, ry, r.nextLong()));
    }

    /** Pone los bloques que caen dentro de {@code recorte}. Primero las hojas, para que la madera las pise. */
    public void dibujar(BlockPos pie, BoundingBox recorte, BiConsumer<BlockPos, BlockState> poner) {
        BlockState hoja = Welt.HIMMELSLAUB.get().defaultBlockState().setValue(LeavesBlock.PERSISTENT, true);
        BlockState tronco = Welt.SILBERSTAMM.get().defaultBlockState();
        BlockPos.MutableBlockPos p = new BlockPos.MutableBlockPos();
        for (Mata m : matas) {
            int bajo = Mth.floor(m.y - m.ry * .7F);
            for (int x = Math.max(Mth.floor(m.x - m.rx), recorte.minX() - pie.getX()); x <= Math.min(Mth.ceil(m.x + m.rx), recorte.maxX() - pie.getX()); x++)
                for (int z = Math.max(Mth.floor(m.z - m.rx), recorte.minZ() - pie.getZ()); z <= Math.min(Mth.ceil(m.z + m.rx), recorte.maxZ() - pie.getZ()); z++) {
                    float dx = (x - m.x) / m.rx, dz = (z - m.z) / m.rx, plano = dx * dx + dz * dz;
                    if (plano > 1) continue;
                    for (int y = bajo; y <= Mth.ceil(m.y + m.ry); y++) {
                        float dy = (y - m.y) / (y < m.y ? m.ry * .7F : m.ry), d = plano + dy * dy;
                        // claros: bocados de 3x3x3 y un borde deshilachado
                        if (d > 1 || azar(m.sal, x / 3, y / 3, z / 3) < .1F || d > .65F && azar(m.sal, x, y, z) < .3F) continue;
                        poner(p.set(pie.getX() + x, pie.getY() + y, pie.getZ() + z), recorte, hoja, poner);
                    }
                    if (plano < .7F && azar(m.sal, x, 0, z) < .05F) // alguna guirnalda que cuelga
                        for (int y = bajo, fin = bajo - 2 - (int) (azar(m.sal, z, 1, x) * 5); y > fin; y--)
                            poner(p.set(pie.getX() + x, pie.getY() + y, pie.getZ() + z), recorte, hoja, poner);
                }
        }
        for (Tramo t : tramos) {
            float r = Math.max(t.ra, t.rb) * (t.fuste ? 1.15F : 1);
            float dx = t.bx - t.ax, dy = t.by - t.ay, dz = t.bz - t.az, largo = dx * dx + dy * dy + dz * dz;
            Direction.Axis veta = Math.abs(dy) >= Math.max(Math.abs(dx), Math.abs(dz)) ? Direction.Axis.Y : Math.abs(dx) > Math.abs(dz) ? Direction.Axis.X : Direction.Axis.Z;
            BlockState madera = tronco.setValue(RotatedPillarBlock.AXIS, veta);
            BoundingBox suya = new BoundingBox(pie.getX() + Mth.floor(Math.min(t.ax, t.bx) - r), pie.getY() + Mth.floor(Math.min(t.ay, t.by) - (t.fuste ? 0 : r)),
                pie.getZ() + Mth.floor(Math.min(t.az, t.bz) - r), pie.getX() + Mth.ceil(Math.max(t.ax, t.bx) + r),
                pie.getY() + Mth.ceil(Math.max(t.ay, t.by) + (t.fuste ? 0 : r)), pie.getZ() + Mth.ceil(Math.max(t.az, t.bz) + r));
            if (!suya.intersects(recorte)) continue;
            for (int wx = Math.max(suya.minX(), recorte.minX()); wx <= Math.min(suya.maxX(), recorte.maxX()); wx++)
                for (int wy = Math.max(suya.minY(), recorte.minY()); wy <= Math.min(suya.maxY(), recorte.maxY()); wy++)
                    for (int wz = Math.max(suya.minZ(), recorte.minZ()); wz <= Math.min(suya.maxZ(), recorte.maxZ()); wz++) {
                        float x = wx - pie.getX() - t.ax, y = wy - pie.getY() - t.ay, z = wz - pie.getZ() - t.az;
                        float s = Mth.clamp((x * dx + y * dy + z * dz) / largo, 0, 1);
                        float qx = x - s * dx, qy = y - s * dy, qz = z - s * dz;
                        float radio = Mth.lerp(s, t.ra, t.rb);
                        if (t.fuste) radio *= 1 + .14F * Mth.sin(3 * (float) Mth.atan2(qz, qx) - (wy - pie.getY()) * .13F + giro);
                        if (qx * qx + qy * qy + qz * qz <= radio * radio) poner.accept(p.set(wx, wy, wz), madera);
                    }
        }
    }

    private static void poner(BlockPos p, BoundingBox recorte, BlockState s, BiConsumer<BlockPos, BlockState> poner) {
        if (recorte.isInside(p)) poner.accept(p, s);
    }

    /** Numero de 0 a 1 propio de una posicion. */
    private static float azar(long sal, int x, int y, int z) {
        long v = sal ^ Mth.getSeed(x, y, z);
        v = (v ^ v >>> 30) * 0xBF58476D1CE4E5B9L;
        return ((v ^ v >>> 27) >>> 40) / (float) (1 << 24);
    }
}
