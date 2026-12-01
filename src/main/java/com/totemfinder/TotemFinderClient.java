package com.totemfinder;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.Slot;
import org.lwjgl.glfw.GLFW;

public class TotemFinderClient implements ClientModInitializer {
    private static boolean wasKeyPressed = false;

    @Override
    public void onInitializeClient() {
        ModKeyBindings.register();

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (ModKeyBindings.toggleKey != null) {
                boolean pressed = ModKeyBindings.toggleKey.isPressed();
                if (pressed && !wasKeyPressed) {
                    ModState.enabled = !ModState.enabled;
                }
                wasKeyPressed = pressed;
            }

            if (!ModState.enabled) {
                return;
            }

            moveCursorToTotem(client);
        });
    }

    private void moveCursorToTotem(MinecraftClient client) {
        if (client.player == null || !(client.currentScreen instanceof HandledScreen<?> screen)) {
            return;
        }

        for (Slot slot : screen.getScreenHandler().slots) {
            if (slot.hasStack() && slot.getStack().isOf(Items.TOTEM_OF_UNDYING)) {
                double scale = client.getWindow().getScaleFactor();
                int leftPos = (screen.width - 176) / 2;
                int topPos = (screen.height - 166) / 2;

                double cursorX = (leftPos + slot.x + 8.0) * scale;
                double cursorY = (topPos + slot.y + 8.0) * scale;

                GLFW.glfwSetCursorPos(client.getWindow().getHandle(), cursorX, cursorY);
                return;
            }
        }
    }
}
