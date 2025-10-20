package com.stackshala.gildedrose.strategy;
class Item {
    String name;
    int sellIn;
    int quality;
    private UpdateStrategy strategy;
    
    Item(String name, int sellIn, int quality, UpdateStrategy strategy) {
        this.name = name;
        this.sellIn = sellIn;
        this.quality = quality;
        this.strategy = strategy;
    }
    
    void updateQuality() {
        strategy.update(this);
    }
    
    // Factory methods for convenience
    static Item normal(String name, int sellIn, int quality) {
        return new Item(name, sellIn, quality, new NormalItemStrategy());
    }
    
    static Item agedBrie(String name, int sellIn, int quality) {
        return new Item(name, sellIn, quality, new AgedBrieStrategy());
    }
    
    static Item backstagePass(String name, int sellIn, int quality) {
        return new Item(name, sellIn, quality, new BackstagePassStrategy());
    }
    
    static Item legendary(String name, int sellIn, int quality) {
        return new Item(name, sellIn, quality, new LegendaryItemStrategy());
    }
    
    static Item conjured(String name, int sellIn, int quality) {
        return new Item(name, sellIn, quality, new ConjuredItemStrategy());
    }
    
    @Override
    public String toString() {
        return String.format("%-25s sellIn: %3d, quality: %3d", name, sellIn, quality);
    }
}