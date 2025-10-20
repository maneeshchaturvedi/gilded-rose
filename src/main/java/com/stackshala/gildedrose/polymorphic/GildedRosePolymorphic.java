package com.stackshala.gildedrose.polymorphic;
public class GildedRosePolymorphic {
    public static void main(String[] args) {
        System.out.println("================================================================================");
        System.out.println("GILDED ROSE - SANDI METZ'S POLYMORPHIC APPROACH");
        System.out.println("================================================================================");
        System.out.println("Characteristics:");
        System.out.println("  • Most elegant OOP solution");
        System.out.println("  • Each item type is a subclass");
        System.out.println("  • Behavior is intrinsic to the object");
        System.out.println("  • Perfect domain modeling");
        System.out.println("  • Violates 'don't modify Item' constraint (but worth it!)");
        System.out.println("================================================================================\n");
        
        Item[] items = new Item[] {
            new NormalItem("Normal Item", 10, 20),
            new AgedBrie("Aged Brie", 5, 10),
            new LegendaryItem("Sulfuras, Hand of Ragnaros", 0, 80),
            new BackstagePass("Backstage passes to a TAFKAL80ETC concert", 15, 20),
            new ConjuredItem("Conjured Mana Cake", 3, 6)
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