package com.stackshala.gildedrose.polymorphic;
class AgedBrie extends Item {
    AgedBrie(String name, int sellIn, int quality) {
        super(name, sellIn, quality);
    }
    
    @Override
    void updateQuality() {
        sellIn--;
        increaseQuality(1);
    }
}