package com.stackshala.gildedrose.statemachine;
class LegendaryState implements ItemState {
    @Override
    public ItemState tick(Item item) {
        return this;
    }
    
    @Override
    public int qualityDelta() { return 0; }
    
    @Override
    public String describe() { return "Legendary"; }
}
