package stan.ripto.moreusefulscaffolding.util;

import it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue;
import it.unimi.dsi.fastutil.longs.LongArraySet;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.state.BlockState;
import stan.ripto.moreusefulscaffolding.blocks.MusBlocks;
import stan.ripto.moreusefulscaffolding.blocks.ScaffBlock;

public class ScaffoldingFinder {
    private static final Direction[] DIRECTIONS = {
            Direction.UP,
            Direction.NORTH,
            Direction.SOUTH,
            Direction.EAST,
            Direction.WEST
    };

    public static LongArrayFIFOQueue find(long parentPosLong, ServerLevel level) {
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();

        LongArrayFIFOQueue queue = new LongArrayFIFOQueue();
        LongArrayFIFOQueue found = new LongArrayFIFOQueue();
        LongArraySet visited = new LongArraySet();
        queue.enqueue(parentPosLong);
        visited.add(parentPosLong);

        while (!queue.isEmpty()) {
            long current = queue.dequeueLong();
            BlockState currentState = level.getBlockState(pos.set(current));

            int cx = BlockPos.getX(current);
            int cy = BlockPos.getY(current);
            int cz = BlockPos.getZ(current);

            for (Direction direction : DIRECTIONS) {
                int x = cx + direction.getStepX();
                int y = cy + direction.getStepY();
                int z = cz + direction.getStepZ();

                long next = BlockPos.asLong(x, y , z);
                if (visited.contains(next)) continue;

                pos.set(next);
                BlockState nextState = level.getBlockState(pos);
                if (isSkip(currentState, nextState)) continue;

                visited.add(next);
                queue.enqueue(next);
                found.enqueue(next);
            }
        }

        return found;
    }

    private static boolean isSkip(BlockState currentState, BlockState nextState) {
        if (!nextState.is(MusBlocks.SCAFF.get())) return true;

        int currentDistance = currentState.getValue(ScaffBlock.DISTANCE);
        int nextDistance = nextState.getValue(ScaffBlock.DISTANCE);
        return currentDistance > nextDistance;
    }
}
