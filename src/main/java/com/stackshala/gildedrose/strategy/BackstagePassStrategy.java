package com.stackshala.gildedrose.strategy;
class BackstagePassStrategy implements UpdateStrategy {
    @Override
    public void update(Item item) {
        item.sellIn--;
        
        if (item.sellIn < 0) {
            item.quality = 0;
            return;
        }
        
        int increase;
        if (item.sellIn <= 5) {
            increase = 3;
        } else if (item.sellIn <= 10) {
            increase = 2;
        } else {
            increase = 1;
        }
        
        item.quality = Math.min(50, item.quality + increase);
    }
}