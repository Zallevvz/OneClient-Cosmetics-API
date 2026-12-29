package dev.zallevvz.oneclientcosmetics;

import dev.zallevvz.oneclientcosmetics.api.CosmeticsApi;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class OneClientCosmetics implements ModInitializer {
    public static final String MOD_ID = "oneclient_cosmetics_api";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("OneClient Cosmetics API {} is loading.", "0.2.0");

        switch (CosmeticsApi.getAvailability()) {
            case AVAILABLE -> LOGGER.info("A cosmetics provider is available.");
            case NOT_INSTALLED -> LOGGER.info("No cosmetics provider found; integration is inactive.");
            case NOT_AUTHENTICATED -> LOGGER.info("The cosmetics provider is installed but not authenticated.");
            case UNSUPPORTED_VERSION -> LOGGER.warn("The installed cosmetics provider does not support this version.");
            case SERVICE_UNAVAILABLE -> LOGGER.warn("The cosmetics provider is currently unavailable.");
        }
    }
}
