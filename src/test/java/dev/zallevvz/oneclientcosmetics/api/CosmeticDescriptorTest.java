package dev.zallevvz.oneclientcosmetics.api;

import org.junit.jupiter.api.Test;

import java.net.URI;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CosmeticDescriptorTest {
    @Test
    void acceptsValidDescriptorAndNormalizesDisplayName() {
        CosmeticDescriptor descriptor = new CosmeticDescriptor(
                "summer_cape",
                "  Summer Cape  ",
                CosmeticDescriptor.CosmeticSlot.CAPE,
                Optional.of(URI.create("https://cdn.example.com/cape.png"))
        );

        assertEquals("Summer Cape", descriptor.displayName());
        assertEquals("summer_cape", descriptor.id());
    }

    @Test
    void allowsDescriptorWithoutAssetUri() {
        assertDoesNotThrow(() -> new CosmeticDescriptor(
                "simple_hat",
                "Simple Hat",
                CosmeticDescriptor.CosmeticSlot.HEAD,
                Optional.empty()
        ));
    }

    @Test
    void rejectsUnsafeIdentifiers() {
        assertThrows(IllegalArgumentException.class, () -> new CosmeticDescriptor(
                "../private",
                "Invalid",
                CosmeticDescriptor.CosmeticSlot.OTHER,
                Optional.empty()
        ));
    }

    @Test
    void rejectsNonHttpsAssetUris() {
        assertThrows(IllegalArgumentException.class, () -> new CosmeticDescriptor(
                "cape",
                "Cape",
                CosmeticDescriptor.CosmeticSlot.CAPE,
                Optional.of(URI.create("http://example.com/cape.png"))
        ));
    }

    @Test
    void rejectsBlankDisplayNames() {
        assertThrows(IllegalArgumentException.class, () -> new CosmeticDescriptor(
                "cape",
                "   ",
                CosmeticDescriptor.CosmeticSlot.CAPE,
                Optional.empty()
        ));
    }
}
