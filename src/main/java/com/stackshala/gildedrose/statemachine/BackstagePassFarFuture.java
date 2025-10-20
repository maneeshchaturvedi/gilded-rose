package com.stackshala.gildedrose.statemachine;
class BackstagePassFarFuture implements ItemState {
    @Override
    public ItemState tick(Item item) {
        item.sellIn--;
        
        // BUGFIX: Set quality to 0 DURING transition, not after
        if (item.sellIn < 0) {
            item.quality = 0;
            return new BackstagePassExpired();
        }
        
        item.quality = Math.min(50, item.quality + qualityDelta());
        
        if (item.sellIn <= 10) {
            return new BackstagePassNearEvent();
        }
        return this;
    }
    
    @Override
    public int qualityDelta() { return 1; }
    
    @Override
    public String describe() { return "Backstage Pass (>10 days)"; }
}