package com.stackshala.gildedrose.strategy;
class ConjuredItemStrategy implements UpdateStrategy {
    @Override
    public void update(Item item) {
        item.sellIn--;
        
        int degradation = (item.sellIn < 0) ? 4 : 2;
        item.quality = Math.max(0, item.quality - degradation);
    }
}