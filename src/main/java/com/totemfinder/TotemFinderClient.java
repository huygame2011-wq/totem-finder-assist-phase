package com.totemfinder;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Items;
import org.lwjgl.glfw.GLFW;

public class TotemFinderClient implements ClientModInitializer {
    private static boolean wasKeyDown = false;

    @Override
    public void onInitializeClient() {
        ModKeyBindings.register();

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (ModKeyBindings.toggleKey != null) {
                boolean isDown = ModKeyBindings.toggleKey.isDown();
                if (isDown && !wasKeyDown) {
                    ModState.enabled = !ModState.enabled;
                }
                wasKeyDown = isDown;
            }

            if (!ModState.enabled) {
                return;
            }

            moveCursorToTotem(client);
        });
    }

    private void moveCursorToTotem(Minecraft client) {
        if (client.player == null || !(client.screen instanceof AbstractContainerScreen<?> screen)) {
            return;
        }

        for (Slot slot : screen.getMenu().slots) {
            if (slot.hasItem() && slot.getItem().is(Items.TOTEM_OF_UNDYING)) {
                double scale = client.getWindow().getGuiScale();
                int leftPos = (screen.width - 176) / 2;
                int topPos = (screen.height - 166) / 2;

                double cursorX = (leftPos + slot.x + 8.0) * scale;
                double cursorY = (topPos + slot.y + 8.0) * scale;

                GLFW.glfwSetCursorPos(client.getWindow().getWindow(), cursorX, cursorY);
                return;
            }
        }
    }
}
