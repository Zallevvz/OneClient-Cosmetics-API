package dev.zallevvz.oneclientcosmetics.api;

import java.util.Objects;

/**
 * Public, presentation-safe metadata for a cosmetic.
 *
 * This type deliberately contains no account token, purchase state, or private
 * service credentials. Ownership/equip authorization must be decided upstream.
 */
public record CosmeticDescriptor(
        String id,
        String displayName,
        CosmeticSlot slot,
        String assetUri
) {
    public CosmeticDescriptor {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(displayName, "displayName");
        Objects.requireNonNull(slot, "slot");
        if (id.isBlank()) throw new IllegalArgumentException("id cannot be blank");
        if (displayName.isBlank()) throw new IllegalArgumentException("displayName cannot be blank");
    }

    public enum CosmeticSlot {
        CAPE,
        BACK,
        HEAD,
        FACE,
        AURA,
        WINGS,
        OTHER
    }
}
