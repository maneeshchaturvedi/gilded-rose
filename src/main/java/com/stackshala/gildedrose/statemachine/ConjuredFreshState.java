package com.stackshala.gildedrose.statemachine;
class ConjuredFreshState extends FreshState {
    @Override
    public int qualityDelta() { return -2; }
    
    @Override
    public ItemState tick(Item item) {
        item.sellIn--;
        item.quality = Math.max(0, item.quality + qualityDelta());
        
        // Transition to ConjuredExpiredState when sellIn reaches 0 or below
        if (item.sellIn <= 0) {
            if (item.quality <= 0) {
                return new WorthlessState();
            }
            return new ConjuredExpiredState();
        }
        
        if (item.quality <= 0) {
            return new WorthlessState();
        }
        return this;
    }
    
    @Override
    public String describe() { return "Conjured (fresh)"; }
}