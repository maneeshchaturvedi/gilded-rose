package com.stackshala.gildedrose.immutable;
import java.util.*;

/**
 * Immutable data record representing an item in the Gilded Rose inventory.
 * 
 * Key Design Decisions:
 * - Immutable: All fields are final, no setters
 * - Delegating: Behavior is delegated to the ItemType strategy
 * - Self-contained: tick() returns a new Item, doesn't modify this one
 */
record Item(String name, int sellIn, int quality, ItemType type) {
    
    /**
     * Advances this item by one day, returning a new Item instance.
     * The original item is not modified.
     */
    public Item tick() {
        return type.update(this);
    }
    
    // ========================================================================
    // FACTORY METHODS - Provide clean, intention-revealing API
    // ========================================================================
    
    public static Item normal(String name, int sellIn, int quality) {
        return new Item(name, sellIn, quality, new Normal());
    }
    
    public static Item agedBrie(String name, int sellIn, int quality) {
        return new Item(name, sellIn, quality, new AgedBrie());
    }
    
    public static Item backstagePass(String name, int sellIn, int quality) {
        return new Item(name, sellIn, quality, new BackstagePass());
    }
    
    public static Item legendary(String name, int sellIn, int quality) {
        return new Item(name, sellIn, quality, new Legendary());
    }
    
    public static Item conjured(String name, int sellIn, int quality) {
        return new Item(name, sellIn, quality, new Conjured());
    }
    
    @Override
    public String toString() {
        String typeName = type.getClass().getSimpleName();
        return String.format("%-25s sellIn: %3d, quality: %3d [%s]", 
            name, sellIn, quality, typeName);
    }
}
