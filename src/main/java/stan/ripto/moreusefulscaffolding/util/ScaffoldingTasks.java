package stan.ripto.moreusefulscaffolding.util;

import it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import stan.ripto.moreusefulscaffolding.blocks.MusBlocks;

import java.util.*;

public class ScaffoldingTasks {
    public static final Map<UUID, Queue<Task>> TASK_MAP = new HashMap<>();

    public static void putTask(UUID id, Task task) {
        if (!TASK_MAP.containsKey(id)) {
            TASK_MAP.put(id, new ArrayDeque<>());
        }
        TASK_MAP.get(id).add(task);
    }

    public static void tick(UUID id) {
        if (TASK_MAP.isEmpty()) return;
        if (!TASK_MAP.containsKey(id)) return;

        Queue<Task> tasks = TASK_MAP.get(id);
        tasks.removeIf(Task::tick);
        if (tasks.isEmpty()) TASK_MAP.remove(id);
    }

    public static class Task {
        private final BlockPos parent;
        private final LongArrayFIFOQueue found;
        private final ServerLevel level;
        private final BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();

        public Task(BlockPos parent, LongArrayFIFOQueue found, ServerLevel level) {
            this.parent = parent;
            this.found = found;
            this.level = level;
        }

        public boolean tick() {
            this.pos.set(this.found.dequeueLong());
            this.level.removeBlock(this.pos, false);
            ItemEntity item = new ItemEntity(
                    this.level,
                    this.parent.getX(),
                    this.parent.getY(),
                    this.parent.getZ(),
                    new ItemStack(MusBlocks.SCAFF.get())
            );
            item.setDefaultPickUpDelay();
            this.level.addFreshEntity(item);
            return this.found.isEmpty();
        }
    }
}
