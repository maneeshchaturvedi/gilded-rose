package com.stackshala.gildedrose.statemachine;
class ExpiredState implements ItemState {
    @Override
    public ItemState tick(Item item) {
        item.quality = Math.max(0, item.quality + qualityDelta());
        
        if (item.quality <= 0) {
            return new WorthlessState();
        }
        return this;
    }
    
    @Override
    public int qualityDelta() { return -2; }
    
    @Override
    public String describe() { return "Expired"; }
}
