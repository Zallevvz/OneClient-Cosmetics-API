package dev.zallevvz.oneclientcosmetics.api;

import java.util.Optional;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.UUID;

/**
 * Entry point for querying the active cosmetics provider.
 *
 * <p>Providers are discovered through Java ServiceLoader. This facade keeps
 * missing, broken, or temporarily unavailable providers from crashing the
 * Minecraft client.</p>
 */
public final class CosmeticsApi {
    private static final Optional<CosmeticsProvider> PROVIDER = discoverProvider();

    private CosmeticsApi() {
    }

    /**
     * Returns the current provider state. A missing provider is a normal,
     * supported state while the official OneClient bridge is unavailable.
     */
    public static CosmeticsProvider.Availability getAvailability() {
        if (PROVIDER.isEmpty()) {
            return CosmeticsProvider.Availability.NOT_INSTALLED;
        }

        try {
            CosmeticsProvider.Availability availability = PROVIDER.get().availability();
            return availability == null
                    ? CosmeticsProvider.Availability.SERVICE_UNAVAILABLE
                    : availability;
        } catch (RuntimeException exception) {
            return CosmeticsProvider.Availability.SERVICE_UNAVAILABLE;
        }
    }

    /**
     * Returns an immutable equipped-cosmetics snapshot for the requested
     * Minecraft UUID, or an empty result if no trusted provider can answer.
     */
    public static Optional<CosmeticsProvider.EquippedCosmetics> getEquipped(UUID playerId) {
        if (playerId == null || getAvailability() != CosmeticsProvider.Availability.AVAILABLE) {
            return Optional.empty();
        }

        try {
            Optional<CosmeticsProvider.EquippedCosmetics> result = PROVIDER.orElseThrow()
                    .getEquipped(playerId);
            if (result == null) {
                return Optional.empty();
            }
            return result.filter(snapshot -> playerId.equals(snapshot.playerId()));
        } catch (RuntimeException exception) {
            return Optional.empty();
        }
    }

    private static Optional<CosmeticsProvider> discoverProvider() {
        try {
            return ServiceLoader.load(CosmeticsProvider.class).findFirst();
        } catch (ServiceConfigurationError | LinkageError exception) {
            return Optional.empty();
        }
    }
}
