package stan.ripto.moreusefulscaffolding.network;

import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.network.NetworkEvent;
import stan.ripto.moreusefulscaffolding.blocks.MusBlocks;

import java.util.function.Supplier;

public class ScaffUsePacket {
    private final long pos;

    public ScaffUsePacket(long pos) {
        this.pos = pos;
    }

    public static void encode(ScaffUsePacket packet, FriendlyByteBuf buf) {
        buf.writeLong(packet.pos);
    }

    public static ScaffUsePacket decode(FriendlyByteBuf buf) {
        return new ScaffUsePacket(buf.readLong());
    }

    public static void handle(ScaffUsePacket packet, Supplier<NetworkEvent.Context> context) {
        NetworkEvent.Context ctx = context.get();
        ctx.enqueueWork(() -> {
            ServerPlayer player = ctx.getSender();
            if (player == null) return;

            BlockPos pos = BlockPos.of(packet.pos);
            ServerLevel level = player.serverLevel();
            BlockState state = level.getBlockState(pos);

            if (!player.getMainHandItem().is(MusBlocks.SCAFF.get().asItem()) && state.is(MusBlocks.SCAFF.get())) {
                level.destroyBlock(pos, true);
            }
        });
        ctx.setPacketHandled(true);
    }
}
