package com.stackshala.gildedrose.immutable;

/**
 * Normal items degrade by 1 per day before sell date,
 * by 2 per day after sell date.
 */
final class Normal implements ItemType {
    @Override
    public Item update(Item item) {
        int newSellIn = item.sellIn() - 1;
        int qualityChange = (newSellIn < 0) ? 2 : 1;
        int newQuality = decreaseQuality(item.quality(), qualityChange);
        return new Item(item.name(), newSellIn, newQuality, this);
    }
}