package silbertinte.spiel;

import com.mojang.blaze3d.platform.InputConstants;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Map;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.MouseHandler;
import net.minecraft.client.Options;
import net.minecraft.client.Screenshot;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.input.MouseButtonInfo;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.ChatVisiblity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.LevelSettings;
import net.minecraft.world.level.WorldDataConfiguration;
import net.minecraft.world.level.levelgen.WorldOptions;
import net.minecraft.world.level.levelgen.presets.WorldPresets;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.listener.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.lwjgl.sdl.SDLVideo;
import org.lwjgl.sdl.SDL_Rect;
import org.lwjgl.system.MemoryStack;
import silbertinte.Silbertinte;

/**
 * Juega el cliente real siguiendo ordenes de run/ordenes.txt. Solo desarrollo: build.gradle lo deja fuera del jar
 * y no hace nada sin -Dsilbertinte.spieler=true.
 */
@Mod.EventBusSubscriber(modid = Silbertinte.ID, value = Dist.CLIENT)
public final class Spieler {
    private static final boolean ACTIVO = Boolean.getBoolean("silbertinte.spieler");
    private static final Path ORDENES = Path.of("ordenes.txt"), SALIDA = Path.of("salida.txt");
    private static final Deque<String> COLA = new ArrayDeque<>();
    private static int espera, limite;
    private static KeyMapping pulsada;
    private static Vec3 destino;
    private static boolean enLote, colocada;

    @SubscribeEvent
    public static void tick(TickEvent.ClientTickEvent.Post ev) {
        Minecraft mc = Minecraft.getInstance();
        if (!colocada) aLaSegundaPantalla(mc);
        if (!ACTIVO) return;
        try {
            mc.options.pauseOnLostFocus = false;
            if (mc.player != null && mc.gui.screen() == null) raton(mc, true);
            if (destino != null && andar(mc)) return;
            if (espera > 0) {
                if (--espera == 0 && pulsada != null) { pulsada.setDown(false); pulsada = null; }
                return;
            }
            if (COLA.isEmpty() && mc.gui.overlay() == null && Files.exists(ORDENES)) {
                COLA.addAll(Files.readAllLines(ORDENES));
                Files.delete(ORDENES);
                enLote = true;
            }
            if (!COLA.isEmpty()) hacer(mc, COLA.poll().trim());
            else if (enLote) { enLote = false; decir("FIN"); }
        } catch (Exception e) {
            decir("ERROR " + e);
        }
    }

    /** En desarrollo el juego se abre en la segunda pantalla, si la hay. No toma el foco: ver herramientas/juego/abrir.sh. */
    private static void aLaSegundaPantalla(Minecraft mc) {
        colocada = true;
        var pantallas = SDLVideo.SDL_GetDisplays();
        if (pantallas == null) return;
        try (MemoryStack pila = MemoryStack.stackPush()) {
            for (int i = pantallas.position(); i < pantallas.limit(); i++) {
                SDL_Rect r = SDL_Rect.malloc(pila);
                if (pantallas.get(i) == SDLVideo.SDL_GetPrimaryDisplay() || !SDLVideo.SDL_GetDisplayUsableBounds(pantallas.get(i), r)) continue;
                var v = mc.getWindow();
                SDLVideo.SDL_SetWindowPosition(v.handle(), r.x() + (r.w() - v.getScreenWidth()) / 2, r.y() + (r.h() - v.getScreenHeight()) / 2);
                return;
            }
        }
    }

    private static void hacer(Minecraft mc, String linea) throws Exception {
        if (linea.isEmpty() || linea.startsWith("#")) return;
        String[] a = linea.split(" ");
        LocalPlayer p = mc.player;
        switch (a[0]) {
            case "mundo" -> mc.createWorldOpenFlows().createFreshLevel(a[1],
                new LevelSettings(a[1], a[3].equals("creativo") ? GameType.CREATIVE : GameType.SURVIVAL, LevelSettings.DifficultySettings.DEFAULT, true, WorldDataConfiguration.DEFAULT),
                new WorldOptions(Long.parseLong(a[2]), a.length < 5, false),
                a.length < 5 ? WorldPresets::createNormalWorldDimensions : r -> r.lookupOrThrow(Registries.WORLD_PRESET).getOrThrow(WorldPresets.FLAT).value().createWorldDimensions(), mc.gui.screen()); // mundo <nombre> <semilla> <modo> [plano]
            case "abrir" -> mc.createWorldOpenFlows().openWorld(a[1], () -> {});
            case "chat" -> mc.options.chatVisibility().set(a[1].equals("no") ? ChatVisiblity.HIDDEN : ChatVisiblity.FULL);
            case "esperar" -> espera = Integer.parseInt(a[1]);
            case "cmd" -> p.connection.sendCommand(linea.substring(4));
            case "foto" -> Screenshot.grab(mc.gameDirectory, a[1] + ".png", mc.gameRenderer.mainRenderTarget(), 1, c -> {});
            case "hueco" -> p.getInventory().setSelectedSlot(Integer.parseInt(a[1]));
            case "girar" -> { p.setYRot(Float.parseFloat(a[1])); p.setXRot(Float.parseFloat(a[2])); }
            case "mirar" -> mirar(p, new Vec3(Double.parseDouble(a[1]), Double.parseDouble(a[2]), Double.parseDouble(a[3])));
            case "mirarent" -> {
                Entity e = cerca(mc, a[1]);
                if (e == null) decir("no veo " + a[1]); else mirar(p, e.getBoundingBox().getCenter());
            }
            case "ir" -> { destino = new Vec3(Double.parseDouble(a[1]), 0, Double.parseDouble(a[2])); limite = 600; }
            case "tecla" -> { // tecla <nombre> <ticks>
                KeyMapping k = tecla(mc.options, a[1]);
                KeyMapping.click(k.getKey());
                k.setDown(true);
                pulsada = k;
                espera = a.length > 2 ? Integer.parseInt(a[2]) : 2;
            }
            case "mantener" -> tecla(mc.options, a[1]).setDown(a[2].equals("si"));
            case "clic", "arrastrar" -> {
                Screen s = mc.gui.screen();
                if (s == null) { decir("no hay pantalla"); return; }
                int boton = a[0].equals("clic") && a.length > 3 ? Integer.parseInt(a[3]) : InputConstants.MOUSE_BUTTON_LEFT;
                MouseButtonInfo b = new MouseButtonInfo(boton, 0);
                double x = Double.parseDouble(a[1]), y = Double.parseDouble(a[2]);
                s.mouseClicked(new MouseButtonEvent(x, y, b), false);
                for (int i = 3; a[0].equals("arrastrar") && i + 1 < a.length; i += 2) {
                    double nx = Double.parseDouble(a[i]), ny = Double.parseDouble(a[i + 1]);
                    for (int t = 1; t <= 12; t++)
                        s.mouseDragged(new MouseButtonEvent(x + (nx - x) * t / 12, y + (ny - y) * t / 12, b), (nx - x) / 12, (ny - y) / 12);
                    x = nx;
                    y = ny;
                }
                s.mouseReleased(new MouseButtonEvent(x, y, b));
            }
            case "pulsar" -> { if (mc.gui.screen() != null) mc.gui.screen().keyPressed(new KeyEvent(Integer.parseInt(a[1]), 0, 0)); }
            case "buscar" -> buscar(mc, a[1], a.length > 2 ? Integer.parseInt(a[2]) : 32);
            case "info" -> info(mc);
            case "salir" -> mc.stop();
            default -> decir("orden desconocida: " + linea);
        }
    }

    private static KeyMapping tecla(Options o, String n) {
        KeyMapping k = Map.of("usar", o.keyUse, "golpear", o.keyAttack, "delante", o.keyUp, "atras", o.keyDown,
            "saltar", o.keyJump, "agacharse", o.keyShift, "inventario", o.keyInventory, "correr", o.keySprint).get(n);
        if (k == null) throw new IllegalArgumentException("tecla " + n);
        return k;
    }

    private static void mirar(LocalPlayer p, Vec3 v) {
        Vec3 d = v.subtract(p.getEyePosition());
        p.setYRot((float) (Mth.atan2(d.z, d.x) * Mth.RAD_TO_DEG) - 90);
        p.setXRot((float) -(Mth.atan2(d.y, d.horizontalDistance()) * Mth.RAD_TO_DEG));
    }

    /** Camina hacia el destino saltando lo que estorbe. Devuelve true mientras siga. */
    private static boolean andar(Minecraft mc) {
        LocalPlayer p = mc.player;
        Vec3 d = new Vec3(destino.x - p.getX(), 0, destino.z - p.getZ());
        boolean sigue = d.horizontalDistance() > 1.2 && --limite > 0;
        mc.options.keyUp.setDown(sigue);
        mc.options.keyJump.setDown(sigue && (p.horizontalCollision || p.isInWater()));
        if (sigue) mirar(p, p.getEyePosition().add(d));
        else { decir("ir: " + (limite > 0 ? "he llegado" : "atascado a " + d.horizontalDistance())); destino = null; }
        return sigue;
    }

    private static Entity cerca(Minecraft mc, String tipo) {
        Entity mejor = null;
        for (Entity e : mc.level.entitiesForRendering())
            if (BuiltInRegistries.ENTITY_TYPE.getKey(e.getType()).toString().equals(tipo)
                && (mejor == null || e.distanceToSqr(mc.player) < mejor.distanceToSqr(mc.player))) mejor = e;
        return mejor;
    }

    private static void buscar(Minecraft mc, String id, int r) {
        BlockPos yo = mc.player.blockPosition(), mejor = null;
        for (int x = -r; x <= r; x++) for (int y = -r; y <= r; y++) for (int z = -r; z <= r; z++) {
            BlockPos q = yo.offset(x, y, z);
            if (BuiltInRegistries.BLOCK.getKey(mc.level.getBlockState(q).getBlock()).toString().equals(id)
                && (mejor == null || q.distSqr(yo) < mejor.distSqr(yo))) mejor = q;
        }
        decir(mejor == null ? id + " no esta a " + r : id + " en " + mejor.toShortString());
    }

    private static void info(Minecraft mc) throws Exception {
        LocalPlayer p = mc.player;
        Screen s = mc.gui.screen();
        if (p == null) { decir("pantalla=" + s); return; }
        StringBuilder t = new StringBuilder("pos=" + p.blockPosition().toShortString() + " vida=" + p.getHealth() + " pantalla=" + (s == null ? "-" : s.getClass().getSimpleName() + " " + s.width + "x" + s.height));
        t.append(" bioma=").append(mc.level.getBiome(p.blockPosition()).unwrapKey().map(k -> k.identifier().toString()).orElse("?"));
        t.append("\n  mira=").append(mc.hitResult instanceof BlockHitResult b ? mc.level.getBlockState(b.getBlockPos()) + " " + b.getBlockPos().toShortString()
            : mc.hitResult instanceof EntityHitResult e ? e.getEntity().toString() : "nada");
        t.append("\n  aviso=").append(privado(mc.gui.hud, "overlayMessageString"));
        t.append("\n  efectos=").append(p.getActiveEffects());
        for (int i = 0; i < p.getInventory().getContainerSize(); i++) {
            ItemStack st = p.getInventory().getItem(i);
            if (!st.isEmpty()) t.append("\n  [").append(i).append(i == p.getInventory().getSelectedSlot() ? "*] " : "] ").append(st).append(" ").append(st.getHoverName().getString())
                .append(st.isDamaged() ? " dano=" + st.getDamageValue() + "/" + st.getMaxDamage() : "").append(" ").append(st.getComponentsPatch());
        }
        decir(t.toString());
    }

    private static Object privado(Object o, String campo) {
        try {
            var f = o.getClass().getDeclaredField(campo);
            f.setAccessible(true);
            Object v = f.get(o);
            return v instanceof net.minecraft.network.chat.Component c ? c.getString() : v;
        } catch (ReflectiveOperationException e) { return e.toString(); }
    }

    /** El juego solo pica bloques si cree tener el raton; se lo decimos sin quitarselo al usuario. */
    private static void raton(Minecraft mc, boolean si) throws ReflectiveOperationException {
        var f = MouseHandler.class.getDeclaredField("mouseGrabbed");
        f.setAccessible(true);
        f.set(mc.mouseHandler, si);
    }

    private static void decir(String s) {
        try { Files.writeString(SALIDA, s + "\n", StandardOpenOption.CREATE, StandardOpenOption.APPEND); } catch (java.io.IOException ignored) { }
    }

    private Spieler() {}
}
