package stan.ripto.moreusefulscaffolding.network;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.network.NetworkEvent;
import stan.ripto.moreusefulscaffolding.cap.MusCapabilities;

import java.util.function.Supplier;

public class DownSyncPacket {
    private final boolean down;

    public DownSyncPacket(boolean down) {
        this.down = down;
    }

    public static void encode(DownSyncPacket packet, FriendlyByteBuf buf) {
        buf.writeBoolean(packet.down);
    }

    public static DownSyncPacket decode(FriendlyByteBuf buf) {
        return new DownSyncPacket(buf.readBoolean());
    }

    public static void handle(DownSyncPacket packet, Supplier<NetworkEvent.Context> contextSupplier) {
        NetworkEvent.Context context = contextSupplier.get();
        context.enqueueWork(() -> {
            LocalPlayer player = Minecraft.getInstance().player;
            if (player == null) return;

            player.getCapability(MusCapabilities.MUS)
                    .ifPresent(data -> data.setDown(packet.down));
        });
        context.setPacketHandled(true);
    }
}
