package com.stackshala.gildedrose.statemachine;
class AgingState implements ItemState {
    @Override
    public ItemState tick(Item item) {
        item.sellIn--;
        item.quality = Math.min(50, item.quality + qualityDelta());
        
        if (item.quality >= 50) {
            return new MaxQualityState();
        }
        return this;
    }
    
    @Override
    public int qualityDelta() { return 1; }
    
    @Override
    public String describe() { return "Aging (improving)"; }
}