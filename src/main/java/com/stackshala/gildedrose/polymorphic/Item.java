package com.stackshala.gildedrose.polymorphic;
abstract class Item {
    String name;
    int sellIn;
    int quality;
    
    Item(String name, int sellIn, int quality) {
        this.name = name;
        this.sellIn = sellIn;
        this.quality = quality;
    }
    
    abstract void updateQuality();
    
    protected void decreaseQuality(int amount) {
        quality = Math.max(0, quality - amount);
    }
    
    protected void increaseQuality(int amount) {
        quality = Math.min(50, quality + amount);
    }
    
    @Override
    public String toString() {
        String className = this.getClass().getSimpleName();
        return String.format("%-25s sellIn: %3d, quality: %3d [%s]", 
            name, sellIn, quality, className);
    }
}