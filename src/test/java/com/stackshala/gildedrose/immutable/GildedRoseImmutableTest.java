package com.stackshala.gildedrose.immutable;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GildedRoseImmutableTest {
    
    @Test
    void normalItem_complete_lifecycle() {
        Item item = Item.normal("Bread", 2, 5);
        
        assertEquals(5, item.quality());
        assertEquals(2, item.sellIn());
        
        item = item.tick();
        assertEquals(4, item.quality());
        assertEquals(1, item.sellIn());
        
        item = item.tick();
        assertEquals(3, item.quality());
        assertEquals(0, item.sellIn());
        
        item = item.tick();
        assertEquals(1, item.quality()); // Degrades by 2 after sellIn < 0
        assertEquals(-1, item.sellIn());
        
        item = item.tick();
        assertEquals(0, item.quality()); // Can't go below 0
        assertEquals(-2, item.sellIn());
    }
    
    @Test
    void backstagePass_urgency_increases_over_time() {
        Item pass = Item.backstagePass("Concert", 12, 10);
        
        pass = pass.tick(); // sellIn: 12→11
        assertEquals(11, pass.quality());
        
        pass = pass.tick(); // sellIn: 11→10, transitions to +2/day for next tick
        assertEquals(12, pass.quality()); // Still +1 this tick
        
        // Near event: +2/day for 5 days (sellIn goes from 10 to 5)
        for (int i = 0; i < 5; i++) {
            pass = pass.tick();
        }
        assertEquals(22, pass.quality()); // 12 + (2*5)
        assertEquals(5, pass.sellIn());
        
        // Very close: +3/day for 5 days (sellIn goes from 5 to 0)
        for (int i = 0; i < 5; i++) {
            pass = pass.tick();
        }
        assertEquals(37, pass.quality()); // 22 + (3*5)
        assertEquals(0, pass.sellIn());
        
        // Concert passes: quality drops to 0
        pass = pass.tick();
        assertEquals(0, pass.quality());
        assertEquals(-1, pass.sellIn());
    }
    
    @Test
    void agedBrie_improves_until_max_quality() {
        Item brie = Item.agedBrie("Aged Brie", 10, 48);
        
        brie = brie.tick();
        assertEquals(49, brie.quality());
        
        brie = brie.tick();
        assertEquals(50, brie.quality());
        
        // Stays at max
        brie = brie.tick();
        assertEquals(50, brie.quality());
    }
    
    @Test
    void legendary_never_changes() {
        Item sulfuras = Item.legendary("Sulfuras", 10, 80);
        
        for (int i = 0; i < 100; i++) {
            sulfuras = sulfuras.tick();
        }
        
        assertEquals(80, sulfuras.quality());
        assertEquals(10, sulfuras.sellIn());
    }
    
    @Test
    void conjured_degrades_twice_as_fast() {
        Item conjured = Item.conjured("Conjured Cake", 5, 20);
        Item normal = Item.normal("Normal Cake", 5, 20);
        
        for (int day = 0; day < 5; day++) {
            int cBefore = conjured.quality();
            int nBefore = normal.quality();
            
            conjured = conjured.tick();
            normal = normal.tick();
            
            int cDelta = conjured.quality() - cBefore;
            int nDelta = normal.quality() - nBefore;
            
            assertEquals(2 * nDelta, cDelta, "Day " + day);
        }
    }
    
    @Test
    void quality_bounds_enforced() {
        Item[] items = {
            Item.normal("Normal", 1, 1),
            Item.agedBrie("Brie", 1, 49),
            Item.backstagePass("Pass", 3, 48)
        };
        
        GildedRose shop = new GildedRose(items);
        
        for (int day = 0; day < 20; day++) {
            shop.updateQuality();
            
            for (Item item : shop.getItems()) {
                assertTrue(item.quality() >= 0, "Quality should never be negative");
                assertTrue(item.quality() <= 50, "Quality should never exceed 50");
            }
        }
    }
    
    @Test
    void immutability_enforced() {
        Item original = Item.normal("Bread", 5, 10);
        Item updated = original.tick();
        
        // Original item is unchanged
        assertEquals(5, original.sellIn());
        assertEquals(10, original.quality());
        
        // Updated item has new values
        assertEquals(4, updated.sellIn());
        assertEquals(9, updated.quality());
        
        // They are different instances
        assertNotSame(original, updated);
    }
}