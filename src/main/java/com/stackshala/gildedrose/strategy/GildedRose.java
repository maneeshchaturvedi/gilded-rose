package com.stackshala.gildedrose.strategy;
class GildedRose {
    Item[] items;
    
    GildedRose(Item[] items) {
        this.items = items;
    }
    
    void updateQuality() {
        for (Item item : items) {
            item.updateQuality();
        }
    }
}