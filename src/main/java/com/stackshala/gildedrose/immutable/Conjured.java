package com.stackshala.gildedrose.immutable;

/**
 * Conjured items degrade twice as fast as normal items.
 */
final class Conjured implements ItemType {
    @Override
    public Item update(Item item) {
        int newSellIn = item.sellIn() - 1;
        int qualityChange = (newSellIn < 0) ? 4 : 2;
        int newQuality = decreaseQuality(item.quality(), qualityChange);
        return new Item(item.name(), newSellIn, newQuality, this);
    }
}
