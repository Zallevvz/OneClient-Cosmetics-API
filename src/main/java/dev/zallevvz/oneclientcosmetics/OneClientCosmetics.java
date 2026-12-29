package dev.zallevvz.oneclientcosmetics;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class OneClientCosmetics implements ModInitializer {
    public static final String MOD_ID = "oneclient_cosmetics_api";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("OneClient Cosmetics API scaffold loaded.");
        LOGGER.info("No OneClient bridge detected; cosmetic integration is inactive.");
    }
}
