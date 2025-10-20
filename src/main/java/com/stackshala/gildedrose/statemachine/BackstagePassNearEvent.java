package com.stackshala.gildedrose.statemachine;
class BackstagePassNearEvent implements ItemState {
    @Override
    public ItemState tick(Item item) {
        item.sellIn--;
        
        // BUGFIX: Set quality to 0 DURING transition
        if (item.sellIn < 0) {
            item.quality = 0;
            return new BackstagePassExpired();
        }
        
        item.quality = Math.min(50, item.quality + qualityDelta());
        
        if (item.sellIn <= 5) {
            return new BackstagePassVeryClose();
        }
        return this;
    }
    
    @Override
    public int qualityDelta() { return 2; }
    
    @Override
    public String describe() { return "Backstage Pass (6-10 days)"; }
}