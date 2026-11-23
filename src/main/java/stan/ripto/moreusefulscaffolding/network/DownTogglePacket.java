package stan.ripto.moreusefulscaffolding.network;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.network.PacketDistributor;
import stan.ripto.moreusefulscaffolding.cap.MusCapabilities;

import java.util.function.Supplier;

public class DownTogglePacket {
    private final boolean down;

    public DownTogglePacket(boolean down) {
        this.down = down;
    }

    public static void encode(DownTogglePacket packet, FriendlyByteBuf buf) {
        buf.writeBoolean(packet.down);
    }

    public static DownTogglePacket decode(FriendlyByteBuf buf) {
        return new DownTogglePacket(buf.readBoolean());
    }

    public static void handle(DownTogglePacket packet, Supplier<NetworkEvent.Context> contextSupplier) {
        NetworkEvent.Context context = contextSupplier.get();
        context.enqueueWork(() -> {
            ServerPlayer player = context.getSender();
            if (player == null) return;

            player.getCapability(MusCapabilities.MUS)
                    .ifPresent(data -> data.setDown(packet.down));

            MusNetworks.CHANNEL.send(
                    PacketDistributor.PLAYER.with(() -> player),
                    new DownSyncPacket(packet.down)
            );
        });
        context.setPacketHandled(true);
    }
}
