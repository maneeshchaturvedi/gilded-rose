package com.stackshala.gildedrose.strategy;
public class GildedRoseStrategy {
    public static void main(String[] args) {
        System.out.println("================================================================================");
        System.out.println("GILDED ROSE - STRATEGY PATTERN IMPLEMENTATION");
        System.out.println("================================================================================");
        System.out.println("Characteristics:");
        System.out.println("  • Most common refactoring approach");
        System.out.println("  • Each item type has its own strategy class");
        System.out.println("  • Mutable Item with delegated behavior");
        System.out.println("  • Simple and straightforward");
        System.out.println("================================================================================\n");
        
        Item[] items = new Item[] {
            Item.normal("Normal Item", 10, 20),
            Item.agedBrie("Aged Brie", 5, 10),
            Item.legendary("Sulfuras, Hand of Ragnaros", 0, 80),
            Item.backstagePass("Backstage passes to a TAFKAL80ETC concert", 15, 20),
            Item.conjured("Conjured Mana Cake", 3, 6)
        };
        
        GildedRose app = new GildedRose(items);
        
        for (int day = 0; day <= 20; day++) {
            System.out.println("Day " + day + ":");
            System.out.println("--------------------------------------------------------------------------------");
            for (Item item : items) {
                System.out.println(item);
            }
            System.out.println();
            
            if (day < 20) {
                app.updateQuality();
            }
        }
    }
}