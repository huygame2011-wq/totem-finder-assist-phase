package com.totemfinder;

public final class ModState {
    private static boolean enabled = true;

    private ModState() {}

    public static boolean isEnabled() {
        return enabled;
    }

    public static void toggle() {
        enabled = !enabled;
    }
}
