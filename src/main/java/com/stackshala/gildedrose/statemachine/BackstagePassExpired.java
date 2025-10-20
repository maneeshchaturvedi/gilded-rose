package com.stackshala.gildedrose.statemachine;
class BackstagePassExpired implements ItemState {
    @Override
    public ItemState tick(Item item) {
        item.quality = 0;
        return this;
    }
    
    @Override
    public int qualityDelta() { return 0; }
    
    @Override
    public String describe() { return "Backstage Pass (expired)"; }
}