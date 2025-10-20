package com.stackshala.gildedrose.immutable;
import java.util.*;
/**
 * Sealed interface representing all possible item types in the Gilded Rose.
 * Each type encapsulates its own aging logic.
 */
sealed interface ItemType permits Normal, AgedBrie, BackstagePass, Legendary, Conjured {
    /**
     * Updates an item for one day, returning a new Item instance.
     * The original item is not modified (immutability).
     */
    Item update(Item item);
    
    // ========================================================================
    // HELPER METHODS - Shared quality bound enforcement
    // ========================================================================
    
    default int decreaseQuality(int quality, int amount) {
        return Math.max(0, quality - amount);
    }
    
    default int increaseQuality(int quality, int amount) {
        return Math.min(50, quality + amount);
    }
}
