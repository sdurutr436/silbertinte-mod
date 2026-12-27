package silbertinte;

import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.ChannelBuilder;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.SimpleChannel;

/** Canal de red. Cada modulo anade sus mensajes en su init() con CANAL.messageBuilder(...). */
public final class Netz {
    public static final SimpleChannel CANAL = ChannelBuilder.named(Registro.id("netz")).networkProtocolVersion(1).simpleChannel();

    public static void alServidor(Object msg) { CANAL.send(msg, PacketDistributor.SERVER.noArg()); }

    public static void alJugador(ServerPlayer p, Object msg) { CANAL.send(msg, PacketDistributor.PLAYER.with(p)); }

    private Netz() {}
}
