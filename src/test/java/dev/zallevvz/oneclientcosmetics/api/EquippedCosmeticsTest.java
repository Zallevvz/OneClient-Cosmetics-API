package dev.zallevvz.oneclientcosmetics.api;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class EquippedCosmeticsTest {
    @Test
    void snapshotCopiesInputList() {
        UUID playerId = UUID.randomUUID();
        List<CosmeticDescriptor> source = new ArrayList<>();
        source.add(cosmetic("cape"));

        CosmeticsProvider.EquippedCosmetics snapshot =
                new CosmeticsProvider.EquippedCosmetics(playerId, source);

        source.clear();
        assertEquals(1, snapshot.cosmetics().size());
        assertThrows(UnsupportedOperationException.class,
                () -> snapshot.cosmetics().clear());
    }

    @Test
    void rejectsDuplicateCosmeticIds() {
        UUID playerId = UUID.randomUUID();
        assertThrows(IllegalArgumentException.class, () ->
                new CosmeticsProvider.EquippedCosmetics(
                        playerId,
                        List.of(cosmetic("cape"), cosmetic("cape"))
                ));
    }

    private static CosmeticDescriptor cosmetic(String id) {
        return new CosmeticDescriptor(
                id,
                "Test " + id,
                CosmeticDescriptor.CosmeticSlot.CAPE,
                Optional.empty()
        );
    }
}
