package com.stackshala.gildedrose.statemachine;
class GildedRose {
    Item[] items;
    
    public GildedRose(Item[] items) {
        this.items = items;
    }
    
    public void updateQuality() {
        for (Item item : items) {
            item.tick();
        }
    }
}