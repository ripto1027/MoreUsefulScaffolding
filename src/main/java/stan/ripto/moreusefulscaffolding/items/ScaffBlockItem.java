package stan.ripto.moreusefulscaffolding.items;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import stan.ripto.moreusefulscaffolding.blocks.MusBlocks;
import stan.ripto.moreusefulscaffolding.blocks.ScaffBlock;
import stan.ripto.moreusefulscaffolding.cap.IMusData;
import stan.ripto.moreusefulscaffolding.cap.MusCapabilities;

import javax.annotation.Nullable;
import java.util.Optional;

public class ScaffBlockItem extends BlockItem {
    public ScaffBlockItem() {
        super(MusBlocks.SCAFF.get(), new Properties());
    }

    @Nullable
    public BlockPlaceContext updatePlacementContext(BlockPlaceContext context) {
        BlockPos clickedPos = context.getClickedPos();
        Level level = context.getLevel();
        BlockState clickedState = level.getBlockState(clickedPos);
        Block block = this.getBlock();
        Player player = context.getPlayer();
        if (!clickedState.is(block) && !clickedState.is(MusBlocks.ANCHOR.get())) {
            if (player == null) return context;

            Optional<IMusData> optional = player.getCapability(MusCapabilities.MUS).resolve();
            if (optional.isEmpty()) return context;

            IMusData cap = optional.get();
            return cap.getDown() ? null : context;
        } else {
            Direction direction;
            if (context.isSecondaryUseActive()) {
                direction = context.isInside() ? context.getClickedFace().getOpposite() : context.getClickedFace();
            } else if (player != null && !player.onGround()) {
                direction = Direction.UP;
            } else {
                direction = context.getClickedFace() == Direction.UP ? context.getHorizontalDirection() : Direction.UP;
            }

            int i = 0;
            BlockPos.MutableBlockPos blockpos$mutableblockpos = clickedPos.mutable().move(direction);

            while(i < ScaffBlock.STABILITY_MAX_DISTANCE) {
                if (!level.isClientSide && !level.isInWorldBounds(blockpos$mutableblockpos)) {
                    int j = level.getMaxBuildHeight();
                    if (player instanceof ServerPlayer serverPlayer && blockpos$mutableblockpos.getY() >= j) {
                        serverPlayer.sendSystemMessage(Component.translatable("build.tooHigh", j - 1).withStyle(ChatFormatting.RED), true);
                    }
                    break;
                }

                clickedState = level.getBlockState(blockpos$mutableblockpos);
                if (!clickedState.is(this.getBlock()) && !clickedState.is(MusBlocks.ANCHOR.get())) {
                    if (clickedState.canBeReplaced(context)) {
                        return BlockPlaceContext.at(context, blockpos$mutableblockpos, direction);
                    }
                    break;
                }

                blockpos$mutableblockpos.move(direction);
                if (direction.getAxis().isHorizontal()) {
                    ++i;
                }
            }

            return null;
        }
    }

    @Override
    protected boolean mustSurvive() {
        return false;
    }
}
