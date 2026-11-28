package stan.ripto.moreusefulscaffolding.items;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import stan.ripto.moreusefulscaffolding.blocks.MusBlocks;
import stan.ripto.moreusefulscaffolding.cap.IMusData;
import stan.ripto.moreusefulscaffolding.cap.MusCapabilities;

import java.util.Optional;

public class AnchorBlockItem extends BlockItem {
    public AnchorBlockItem() {
        super(MusBlocks.ANCHOR.get(), new Properties());
    }

    @SuppressWarnings("NullableProblems")
    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack held = player.getItemInHand(hand);
        Vec3 eye = player.getEyePosition();
        Vec3 look = player.getLookAngle();
        BlockPos pos = BlockPos.containing(eye.add(look.scale(4)));
        Direction direction = Direction.getNearest(look.x, look.y, look.z);
        BlockPlaceContext context = new BlockPlaceContext(
                level,
                player,
                hand,
                held,
                new BlockHitResult(
                        pos.getCenter(),
                        direction,
                        pos,
                        false
                )
        );

        return new InteractionResultHolder<>(this.place(context), held);
    }

    @Override
    public @Nullable BlockPlaceContext updatePlacementContext(BlockPlaceContext context) {
        Player player = context.getPlayer();
        if (player == null) return context;

        Optional<IMusData> optional = player.getCapability(MusCapabilities.MUS).resolve();
        if (optional.isEmpty()) return context;

        return optional.get().getDown() ? null : context;
    }
}
