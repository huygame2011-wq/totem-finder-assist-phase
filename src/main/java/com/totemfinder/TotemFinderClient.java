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
                double guiScale = client.getWindow().getScaleFactor();
                int screenX = (screen.width - getBackgroundWidth(screen)) / 2;
                int screenY = (screen.height - getBackgroundHeight(screen)) / 2;

                double targetGuiX = screenX + slot.x + 8.0;
                double targetGuiY = screenY + slot.y + 8.0;

                double cursorX = targetGuiX * guiScale;
                double cursorY = targetGuiY * guiScale;

                long windowHandle = client.getWindow().getHandle();
                GLFW.glfwSetCursorPos(windowHandle, cursorX, cursorY);
                return;
            }
        }
    }

    private int getBackgroundWidth(HandledScreen<?> screen) {
        return 176;
    }

    private int getBackgroundHeight(HandledScreen<?> screen) {
        return 166;
    }
}
