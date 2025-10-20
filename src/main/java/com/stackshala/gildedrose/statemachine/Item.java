package com.stackshala.gildedrose.statemachine;
/**
 * Represents an item in the Gilded Rose inventory.
 * 
 * IMPORTANT: To maintain state-data synchronization, sellIn and quality
 * should only be modified through the tick() method. Direct modification
 * can cause the state object to become inconsistent with the data.
 */
class Item {
    final String name;
    int sellIn;    // Package-private to discourage direct modification
    int quality;   // Package-private to discourage direct modification
    ItemState state;
    
    // Private constructor - use factory methods instead
    private Item(String name, int sellIn, int quality, ItemState state) {
        this.name = name;
        this.sellIn = sellIn;
        this.quality = quality;
        this.state = state;
    }
    
    /**
     * Updates the item for one day, delegating to the current state.
     * This is the ONLY recommended way to modify sellIn and quality.
     */
    public void tick() {
        state = state.tick(this);
    }
    
    @Override
    public String toString() {
        return String.format("%s, %d, %d [%s]", name, sellIn, quality, state.describe());
    }
    
    // ============================================================================
    // FACTORY METHODS - Solves initialization complexity
    // ============================================================================
    
    /**
     * Creates a normal item with correct initial state based on sellIn value.
     */
    public static Item normal(String name, int sellIn, int quality) {
        ItemState initialState = sellIn >= 0 ? new FreshState() : new ExpiredState();
        if (quality <= 0) {
            initialState = new WorthlessState();
        }
        return new Item(name, sellIn, quality, initialState);
    }
    
    /**
     * Creates an Aged Brie item with correct initial state.
     */
    public static Item agedBrie(String name, int sellIn, int quality) {
        ItemState initialState = quality >= 50 ? new MaxQualityState() : new AgingState();
        return new Item(name, sellIn, quality, initialState);
    }
    
    /**
     * Creates a Backstage Pass with correct initial state based on sellIn.
     */
    public static Item backstagePass(String name, int sellIn, int quality) {
        ItemState initialState;
        if (sellIn < 0) {
            initialState = new BackstagePassExpired();
        } else if (sellIn <= 5) {
            initialState = new BackstagePassVeryClose();
        } else if (sellIn <= 10) {
            initialState = new BackstagePassNearEvent();
        } else {
            initialState = new BackstagePassFarFuture();
        }
        return new Item(name, sellIn, quality, initialState);
    }
    
    /**
     * Creates a legendary item (Sulfuras) that never changes.
     */
    public static Item legendary(String name, int sellIn, int quality) {
        return new Item(name, sellIn, quality, new LegendaryState());
    }
    
    /**
     * Creates a conjured item with correct initial state.
     */
    public static Item conjured(String name, int sellIn, int quality) {
        ItemState initialState = sellIn >= 0 ? new ConjuredFreshState() : new ConjuredExpiredState();
        if (quality <= 0) {
            initialState = new WorthlessState();
        }
        return new Item(name, sellIn, quality, initialState);
    }
}