package dev.zallevvz.oneclientcosmetics.api;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Adapter contract for a future supported OneClient bridge.
 *
 * Implementations must return only cosmetics the upstream service has
 * authorized for the requested player. Implementations must never accept
 * client-supplied claims of ownership as proof.
 */
public interface CosmeticsProvider {
    Availability availability();

    Optional<EquippedCosmetics> getEquipped(UUID playerId);

    enum Availability {
        AVAILABLE,
        NOT_INSTALLED,
        UNSUPPORTED_VERSION,
        NOT_AUTHENTICATED,
        SERVICE_UNAVAILABLE
    }

    record EquippedCosmetics(UUID playerId, List<CosmeticDescriptor> cosmetics) {
        public EquippedCosmetics {
            cosmetics = List.copyOf(cosmetics);
        }
    }
}
