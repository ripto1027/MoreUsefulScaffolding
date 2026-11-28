package stan.ripto.moreusefulscaffolding.util;

import it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import stan.ripto.moreusefulscaffolding.items.MusItems;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.UUID;

public class ScaffoldingTasks {
    private static final Map<UUID, Queue<Task>> TASK_MAP = new HashMap<>();

    public static boolean isEmpty() {
        return TASK_MAP.isEmpty();
    }

    public static void putTask(UUID id, Task task) {
        if (!TASK_MAP.containsKey(id)) {
            TASK_MAP.put(id, new ArrayDeque<>());
        }
        TASK_MAP.get(id).add(task);
    }

    public static void tick(UUID id) {
        if (!TASK_MAP.containsKey(id)) return;

        Queue<Task> tasks = TASK_MAP.get(id);
        tasks.removeIf(Task::tick);
        if (tasks.isEmpty()) TASK_MAP.remove(id);
    }

    public static class Task {
        private final BlockPos parent;
        private final LongArrayFIFOQueue found;
        private final ServerLevel level;
        private final boolean dropItem;
        private final BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();

        public Task(BlockPos parent, LongArrayFIFOQueue found, ServerLevel level, boolean dropItem) {
            this.parent = parent.immutable();
            this.found = found;
            this.level = level;
            this.dropItem = dropItem;
        }

        public boolean tick() {
            this.pos.set(this.found.dequeueLong());
            boolean removed = this.level.removeBlock(this.pos, false);

            if (this.dropItem && removed) {
                ItemEntity item = new ItemEntity(
                        this.level,
                        this.parent.getX() + 0.5D,
                        this.parent.getY(),
                        this.parent.getZ() + 0.5D,
                        new ItemStack(MusItems.SCAFF.get())
                );
                item.setDefaultPickUpDelay();
                this.level.addFreshEntity(item);
            }

            return this.found.isEmpty();
        }
    }
}
