package com.totemfinder;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TotemFinderClient implements ClientModInitializer {
    public static final String MOD_ID = "totemfinder";
    public static final Logger LOGGER = LoggerFactory.getLogger("TotemFinderAssist");

    @Override
    public void onInitializeClient() {
        ModKeyBindings.register();
        LOGGER.info("Totem Finder Assist V2 da khoi tao");
    }
}
