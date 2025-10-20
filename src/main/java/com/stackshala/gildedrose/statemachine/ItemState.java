package com.stackshala.gildedrose.statemachine;
/**
 * Represents the state of an item in its lifecycle.
 * Each state encapsulates behavior and transitions to the next state.
 */
interface ItemState {
    ItemState tick(Item item);
    int qualityDelta();
    String describe();
}