package stan.ripto.moreusefulscaffolding.keybind;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraftforge.client.settings.KeyConflictContext;
import net.minecraftforge.client.settings.KeyModifier;
import org.lwjgl.glfw.GLFW;

public class MusKeyMappings {
    public static final KeyMapping MUS = new KeyMapping(
            "key.moreusefulscaffolding.name",
            KeyConflictContext.IN_GAME,
            KeyModifier.NONE,
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_C,
            "key.moreusefulscaffolding.category"
    );
}
