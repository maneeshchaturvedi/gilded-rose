package com.stackshala.gildedrose.statemachine;
class MaxQualityState implements ItemState {
    @Override
    public ItemState tick(Item item) {
        item.sellIn--;
        item.quality = 50;
        return this;
    }
    
    @Override
    public int qualityDelta() { return 0; }
    
    @Override
    public String describe() { return "Max Quality"; }
}