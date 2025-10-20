package com.stackshala.gildedrose.immutable;
import java.util.*;

public class GildedRoseImmutable {
    public static void main(String[] args) {
        System.out.println("================================================================================");
        System.out.println("GILDED ROSE - IMMUTABLE STRATEGY IMPLEMENTATION");
        System.out.println("================================================================================");
        System.out.println("Design Principles Applied:");
        System.out.println("  ✅ Boolean Blindness: Explicit types (Normal, AgedBrie) instead of magic numbers");
        System.out.println("  ✅ Case Splits: Polymorphism eliminates conditionals");
        System.out.println("  ✅ Design Reflectivity: Code mirrors domain model (Item has Type)");
        System.out.println("  ✅ Sequencing Calls: Immutability enforces protocol");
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
