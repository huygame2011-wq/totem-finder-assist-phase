package com.totemfinder;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

public final class ModKeyBindings {
    private static KeyMapping toggleKey;

    private ModKeyBindings() {}

    public static void register() {
        KeyMapping.Category category = KeyMapping.Category.register(
                Identifier.fromNamespaceAndPath(TotemFinderClient.MOD_ID, "main"));

        toggleKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.totemfinder.toggle",
                InputConstants.Type.KEYSYM,
                InputConstants.KEY_H,
                category));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (toggleKey.consumeClick()) {
                ModState.toggle();
                if (client.player != null) {
                    client.player.sendSystemMessage(Component.literal(
                            "Totem Finder: " + (ModState.isEnabled() ? "ON" : "OFF")));
                }
            }
        });
    }
}
