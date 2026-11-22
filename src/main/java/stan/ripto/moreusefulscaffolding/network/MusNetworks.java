package stan.ripto.moreusefulscaffolding.network;

import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.simple.SimpleChannel;
import stan.ripto.moreusefulscaffolding.MoreUsefulScaffolding;

public class MusNetworks {
    public static final String PROTOCOL_VERSION = "1";
    public static final SimpleChannel CHANNEL = NetworkRegistry.newSimpleChannel(
            ResourceLocation.fromNamespaceAndPath(MoreUsefulScaffolding.MODID, "main_network"),
            () -> PROTOCOL_VERSION, PROTOCOL_VERSION::equals, PROTOCOL_VERSION::equals
    );

    public static void register() {
        int id = -1;

        CHANNEL.registerMessage(
                ++id,
                DownTogglePacket.class,
                DownTogglePacket::encode,
                DownTogglePacket::decode,
                DownTogglePacket::handle
        );

        CHANNEL.registerMessage(
                ++id,
                DownSyncPacket.class,
                DownSyncPacket::encode,
                DownSyncPacket::decode,
                DownSyncPacket::handle
        );
    }
}
