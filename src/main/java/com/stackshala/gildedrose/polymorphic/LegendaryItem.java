package com.stackshala.gildedrose.polymorphic;
class LegendaryItem extends Item {
    LegendaryItem(String name, int sellIn, int quality) {
        super(name, sellIn, quality);
    }
    
    @Override
    void updateQuality() {
        // Legendary items never change
    }
}