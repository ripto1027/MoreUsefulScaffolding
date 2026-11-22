package stan.ripto.moreusefulscaffolding.cap;

import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.capabilities.CapabilityToken;

public class MusCapabilities {
    public static final Capability<IMusData> MUS = CapabilityManager.get(new CapabilityToken<>() {});
}
