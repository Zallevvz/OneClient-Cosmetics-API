package dev.zallevvz.oneclientcosmetics.api;

import java.net.URI;
import java.util.Objects;
import java.util.Optional;
import java.util.regex.Pattern;

/**
 * Presentation-safe metadata for one cosmetic.
 *
 * <p>This object deliberately contains no account token, purchase state, or
 * private service credentials. Ownership and equip authorization must be
 * decided by the upstream service.</p>
 */
public record CosmeticDescriptor(
        String id,
        String displayName,
        CosmeticSlot slot,
        Optional<URI> assetUri
) {
    private static final Pattern VALID_ID = Pattern.compile("[a-zA-Z0-9][a-zA-Z0-9._:-]{0,127}");
    private static final int MAX_DISPLAY_NAME_LENGTH = 64;

    public CosmeticDescriptor {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(displayName, "displayName");
        Objects.requireNonNull(slot, "slot");
        Objects.requireNonNull(assetUri, "assetUri");

        if (!VALID_ID.matcher(id).matches()) {
            throw new IllegalArgumentException("id must be 1-128 safe identifier characters");
        }

        displayName = displayName.strip();
        if (displayName.isEmpty() || displayName.length() > MAX_DISPLAY_NAME_LENGTH) {
            throw new IllegalArgumentException("displayName must contain 1-64 characters");
        }

        assetUri.ifPresent(CosmeticDescriptor::validateAssetUri);
    }

    private static void validateAssetUri(URI uri) {
        Objects.requireNonNull(uri, "assetUri value");
        if (!"https".equalsIgnoreCase(uri.getScheme())
                || uri.getHost() == null
                || uri.getHost().isBlank()
                || uri.getUserInfo() != null) {
            throw new IllegalArgumentException("assetUri must be an HTTPS URL without user info");
        }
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
