package stan.ripto.moreusefulscaffolding.blocks;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.phys.BlockHitResult;
import stan.ripto.moreusefulscaffolding.cap.IMusData;
import stan.ripto.moreusefulscaffolding.cap.MusCapabilities;
import stan.ripto.moreusefulscaffolding.items.MusItems;

import java.util.Optional;

@SuppressWarnings({"NullableProblems", "deprecation"})
public class AnchorBlock extends Block {
    private static final Properties PROP = Properties.of()
            .strength(50, 6000)
            .mapColor(MapColor.DEEPSLATE)
            .sound(SoundType.NETHERITE_BLOCK)
            .pushReaction(PushReaction.BLOCK)
            .isValidSpawn((state, getter, pos, type) -> false);

    public AnchorBlock() {
        super(PROP);
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        Optional<IMusData> optional = player.getCapability(MusCapabilities.MUS).resolve();
        if (optional.isEmpty()) return InteractionResult.PASS;

        IMusData cap = optional.get();
        if (!cap.getDown()) return InteractionResult.PASS;

        if (level instanceof ServerLevel serverLevel) {
            serverLevel.destroyBlock(pos, !player.isCreative());
        }

        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    @Override
    public boolean canBeReplaced(BlockState state, BlockPlaceContext context) {
        return context.getItemInHand().is(MusItems.SCAFF.get());
    }
}
