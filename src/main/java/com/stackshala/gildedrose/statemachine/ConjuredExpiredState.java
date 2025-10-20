package com.stackshala.gildedrose.statemachine;
class ConjuredExpiredState extends ExpiredState {
    @Override
    public int qualityDelta() { return -4; }
    
    @Override
    public String describe() { return "Conjured (expired)"; }
}
