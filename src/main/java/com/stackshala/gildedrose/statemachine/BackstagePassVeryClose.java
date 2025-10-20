package com.stackshala.gildedrose.statemachine;
class BackstagePassVeryClose implements ItemState {
    @Override
    public ItemState tick(Item item) {
        item.sellIn--;
        
        // BUGFIX: Set quality to 0 DURING transition
        if (item.sellIn < 0) {
            item.quality = 0;
            return new BackstagePassExpired();
        }
        
        item.quality = Math.min(50, item.quality + qualityDelta());
        
        return this;
    }
    
    @Override
    public int qualityDelta() { return 3; }
    
    @Override
    public String describe() { return "Backstage Pass (1-5 days)"; }
}