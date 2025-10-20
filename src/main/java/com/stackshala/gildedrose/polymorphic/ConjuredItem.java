package com.stackshala.gildedrose.polymorphic;
class ConjuredItem extends Item {
    ConjuredItem(String name, int sellIn, int quality) {
        super(name, sellIn, quality);
    }
    
    @Override
    void updateQuality() {
        sellIn--;
        int degradation = (sellIn < 0) ? 4 : 2;
        decreaseQuality(degradation);
    }
}