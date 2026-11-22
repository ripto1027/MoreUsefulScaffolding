package stan.ripto.moreusefulscaffolding.cap;

import net.minecraft.core.Direction;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.common.util.LazyOptional;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class MusCapProvider implements ICapabilityProvider {
    private final MusData cap = new MusData();
    private final LazyOptional<IMusData> lazyCap = LazyOptional.of(() -> this.cap);

    @Override
    public @NotNull <T> LazyOptional<T> getCapability(@NotNull Capability<T> cap, @Nullable Direction side) {
        return cap == MusCapabilities.MUS ? lazyCap.cast() : LazyOptional.empty();
    }
}
