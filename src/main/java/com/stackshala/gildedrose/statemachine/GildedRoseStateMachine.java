package com.stackshala.gildedrose.statemachine;
public class GildedRoseStateMachine {
    public static void main(String[] args) {
        System.out.println("Gilded Rose - Improved State Machine Implementation\n");
        System.out.println("Key Improvements:");
        System.out.println("1. Bug fixes: Correct state transition ordering");
        System.out.println("2. Factory methods: Simplified item creation");
        System.out.println("3. Better encapsulation: Private constructor");
        System.out.println("4. Documentation: Explains state-data synchronization\n");
        
        Item[] items = new Item[] {
            Item.normal("Normal Item", 10, 20),
            Item.agedBrie("Aged Brie", 5, 10),
            Item.legendary("Sulfuras", 0, 80),
            Item.backstagePass("Backstage Pass", 15, 20),
            Item.conjured("Conjured Item", 3, 6)
        };
        
        GildedRose app = new GildedRose(items);
        
        for (int day = 0; day <= 20; day++) {
            System.out.println("-------- Day " + day + " --------");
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
