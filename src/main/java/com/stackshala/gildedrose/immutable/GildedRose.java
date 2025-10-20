package com.stackshala.gildedrose.immutable;
class GildedRose {
    private Item[] items;
    
    GildedRose(Item[] items) {
        this.items = items;
    }
    
    /**
     * Updates all items by one day.
     * Since items are immutable, we replace each item with its updated version.
     */
    void updateQuality() {
        for (int i = 0; i < items.length; i++) {
            items[i] = items[i].tick();
        }
    }
    
    /**
     * Returns the current items array (for testing).
     */
    Item[] getItems() {
        return items;
    }
}
