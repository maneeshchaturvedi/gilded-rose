package com.stackshala.gildedrose.polymorphic;
class BackstagePass extends Item {
    BackstagePass(String name, int sellIn, int quality) {
        super(name, sellIn, quality);
    }
    
    @Override
    void updateQuality() {
        sellIn--;
        
        if (sellIn < 0) {
            quality = 0;
            return;
        }
        
        int increase;
        if (sellIn <= 5) {
            increase = 3;
        } else if (sellIn <= 10) {
            increase = 2;
        } else {
            increase = 1;
        }
        
        increaseQuality(increase);
    }
}