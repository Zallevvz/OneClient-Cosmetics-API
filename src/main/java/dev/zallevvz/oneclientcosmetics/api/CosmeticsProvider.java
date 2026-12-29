package dev.zallevvz.oneclientcosmetics.api;

import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

/**
 * Adapter contract for a supported cosmetics bridge.
 *
 * <p>Implementations must return only cosmetics authorized by the upstream
 * service for the requested player. Client-supplied ownership claims are
 * never proof of ownership.</p>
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

    /**
     * Immutable snapshot of cosmetics currently equipped by one player.
     */
    record EquippedCosmetics(UUID playerId, List<CosmeticDescriptor> cosmetics) {
        public EquippedCosmetics {
            Objects.requireNonNull(playerId, "playerId");
            cosmetics = List.copyOf(Objects.requireNonNull(cosmetics, "cosmetics"));

            Set<String> ids = new HashSet<>();
            for (CosmeticDescriptor cosmetic : cosmetics) {
                if (!ids.add(cosmetic.id())) {
                    throw new IllegalArgumentException("Duplicate cosmetic id: " + cosmetic.id());
                }
            }
        }
    }
}
