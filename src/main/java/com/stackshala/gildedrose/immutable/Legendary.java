package com.stackshala.gildedrose.immutable;

/**
 * Legendary items never change in quality or sellIn.
 */
final class Legendary implements ItemType {
    @Override
    public Item update(Item item) {
        return item; // No change - return same instance
    }
}
