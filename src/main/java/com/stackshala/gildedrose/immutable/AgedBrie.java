package com.stackshala.gildedrose.immutable;


/**
 * Aged Brie improves in quality over time (increases by 1 per day).
 */
final class AgedBrie implements ItemType {
    @Override
    public Item update(Item item) {
        int newSellIn = item.sellIn() - 1;
        int newQuality = increaseQuality(item.quality(), 1);
        return new Item(item.name(), newSellIn, newQuality, this);
    }
}