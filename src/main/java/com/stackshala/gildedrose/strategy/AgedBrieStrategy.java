package com.stackshala.gildedrose.strategy;
class AgedBrieStrategy implements UpdateStrategy {
    @Override
    public void update(Item item) {
        item.sellIn--;
        item.quality = Math.min(50, item.quality + 1);
    }
}