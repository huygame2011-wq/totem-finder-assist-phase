package com.totemfinder;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import org.lwjgl.glfw.GLFW;

public class ModKeyBindings {
    public static KeyMapping toggleKey;

    public static void register() {
        toggleKey = KeyBindingHelper.registerKeyBinding(new KeyMapping(
            "key.totemfinder.toggle",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_R,
            "category.totemfinder"
        ));
    }
}
