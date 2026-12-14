package com.example.demo.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Simple unit tests for Part min/max bounds using an InhousePart instance.
 * We use setters so this works regardless of constructors.
 */
public class PartTest {

    @Test
    void inventoryWithinBounds_returnsTrue() {
        InhousePart p = new InhousePart();
        p.setName("Test");
        p.setPrice(10.0);
        p.setMinInv(2);
        p.setMaxInv(10);
        p.setInv(5);

        assertTrue(p.isInventoryBetweenMinMax(), "Expected inv within [min,max] to be valid");
    }

    @Test
    void inventoryBelowMin_returnsFalse() {
        InhousePart p = new InhousePart();
        p.setName("Test");
        p.setPrice(10.0);
        p.setMinInv(3);
        p.setMaxInv(10);
        p.setInv(2);

        assertFalse(p.isInventoryBetweenMinMax(), "Expected inv below min to be invalid");
    }

    @Test
    void inventoryAboveMax_returnsFalse() {
        InhousePart p = new InhousePart();
        p.setName("Test");
        p.setPrice(10.0);
        p.setMinInv(1);
        p.setMaxInv(5);
        p.setInv(6);

        assertFalse(p.isInventoryBetweenMinMax(), "Expected inv above max to be invalid");
    }
}
