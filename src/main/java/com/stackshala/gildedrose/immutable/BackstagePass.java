package com.stackshala.gildedrose.immutable;

/**
 * Backstage passes increase in quality as the concert approaches:
 * - +1 per day when sellIn > 10
 * - +2 per day when 5 < sellIn <= 10
 * - +3 per day when 0 < sellIn <= 5
 * - Quality drops to 0 after the concert (sellIn < 0)
 */
final class BackstagePass implements ItemType {
    private final int qualityIncrease;
    
    BackstagePass() {
        this(1); // Default: +1 per day
    }
    
    BackstagePass(int qualityIncrease) {
        this.qualityIncrease = qualityIncrease;
    }
    
    @Override
    public Item update(Item item) {
        int newSellIn = item.sellIn() - 1;
        
        // After concert: quality drops to 0
        if (newSellIn < 0) {
            return new Item(item.name(), newSellIn, 0, this);
        }
        
        // Increase quality by current rate
        int newQuality = increaseQuality(item.quality(), qualityIncrease);
        
        // Check if we need to transition to higher urgency for NEXT tick
        ItemType nextType = this;
        if (newSellIn <= 5 && qualityIncrease < 3) {
            nextType = new BackstagePass(3);
        } else if (newSellIn <= 10 && qualityIncrease < 2) {
            nextType = new BackstagePass(2);
        }
        
        return new Item(item.name(), newSellIn, newQuality, nextType);
    }
}