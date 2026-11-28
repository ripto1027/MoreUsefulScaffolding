package stan.ripto.moreusefulscaffolding.event.common;

import it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import stan.ripto.moreusefulscaffolding.MoreUsefulScaffolding;
import stan.ripto.moreusefulscaffolding.blocks.MusBlocks;
import stan.ripto.moreusefulscaffolding.cap.MusCapProvider;
import stan.ripto.moreusefulscaffolding.util.ScaffoldingFinder;
import stan.ripto.moreusefulscaffolding.util.ScaffoldingTasks;

@Mod.EventBusSubscriber(modid = MoreUsefulScaffolding.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class MusForgeCommonEvents {
    @SubscribeEvent
    public static void onAttachCapabilities(AttachCapabilitiesEvent<Entity> event) {
        if (event.getObject() instanceof Player) {
            event.addCapability(
                    ResourceLocation.fromNamespaceAndPath(
                            MoreUsefulScaffolding.MODID,
                            "down_data"
                    ),
                    new MusCapProvider()
            );
        }
    }

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase == TickEvent.Phase.END && event.side.isServer()) {
            if (!ScaffoldingTasks.isEmpty()) {
                ScaffoldingTasks.tick(event.player.getUUID());
            }
        }
    }

    @SubscribeEvent
    public static void onBlockBreak(BlockEvent.BreakEvent event) {
        if (!(event.getLevel() instanceof ServerLevel level) || !(event.getPlayer() instanceof ServerPlayer player)) return;

        BlockState state = event.getState();
        if (!state.is(MusBlocks.SCAFF.get())) return;

        BlockPos pos = event.getPos();
        LongArrayFIFOQueue found = ScaffoldingFinder.find(pos.asLong(), level);
        if (found.isEmpty()) return;

        ScaffoldingTasks.Task task = new ScaffoldingTasks.Task(pos, found, level, !player.isCreative());
        ScaffoldingTasks.putTask(player.getUUID(), task);
    }
}
