package com.stackshala.gildedrose.statemachine;

class FreshState implements ItemState {
    @Override
    public ItemState tick(Item item) {
        item.sellIn--;
        item.quality = Math.max(0, item.quality + qualityDelta());
        
        // Transition to ExpiredState when sellIn reaches 0 or below
        if (item.sellIn <= 0) {
            if (item.quality <= 0) {
                return new WorthlessState();
            }
            return new ExpiredState();
        }
        
        if (item.quality <= 0) {
            return new WorthlessState();
        }
        
        return this;
    }
    
    @Override
    public int qualityDelta() { return -1; }
    
    @Override
    public String describe() { return "Fresh"; }
}