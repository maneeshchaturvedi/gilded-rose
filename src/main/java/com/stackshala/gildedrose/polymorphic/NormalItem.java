package com.stackshala.gildedrose.polymorphic;
class NormalItem extends Item {
    NormalItem(String name, int sellIn, int quality) {
        super(name, sellIn, quality);
    }
    
    @Override
    void updateQuality() {
        sellIn--;
        int degradation = (sellIn < 0) ? 2 : 1;
        decreaseQuality(degradation);
    }
}