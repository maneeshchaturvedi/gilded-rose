package com.stackshala.gildedrose.polymorphic;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GildedRosePolymorphicTest {
    
    @Test
    void normalItem_complete_lifecycle() {
        Item item = new NormalItem("Bread", 2, 5);
        
        assertEquals(5, item.quality);
        assertEquals(2, item.sellIn);
        
        item.updateQuality();
        assertEquals(4, item.quality);
        assertEquals(1, item.sellIn);
        
        item.updateQuality();
        assertEquals(3, item.quality);
        assertEquals(0, item.sellIn);
        
        item.updateQuality();
        assertEquals(1, item.quality);
        assertEquals(-1, item.sellIn);
        
        item.updateQuality();
        assertEquals(0, item.quality);
        assertEquals(-2, item.sellIn);
    }
    
    @Test
    void backstagePass_urgency_increases() {
        Item pass = new BackstagePass("Concert", 12, 10);
        
        pass.updateQuality();
        assertEquals(11, pass.quality);
        assertEquals(11, pass.sellIn);
        
        pass.updateQuality();
        assertEquals(13, pass.quality);
        assertEquals(10, pass.sellIn);
        
        for (int i = 0; i < 5; i++) {
            pass.updateQuality();
        }
        assertEquals(24, pass.quality);
        assertEquals(5, pass.sellIn);
        
        for (int i = 0; i < 5; i++) {
            pass.updateQuality();
        }
        assertEquals(39, pass.quality);
        assertEquals(0, pass.sellIn);
        
        pass.updateQuality();
        assertEquals(0, pass.quality);
        assertEquals(-1, pass.sellIn);
    }
    
    @Test
    void agedBrie_improves() {
        Item brie = new AgedBrie("Aged Brie", 10, 48);
        
        brie.updateQuality();
        assertEquals(49, brie.quality);
        
        brie.updateQuality();
        assertEquals(50, brie.quality);
        
        brie.updateQuality();
        assertEquals(50, brie.quality);
    }
    
    @Test
    void legendary_never_changes() {
        Item sulfuras = new LegendaryItem("Sulfuras", 10, 80);
        
        for (int i = 0; i < 100; i++) {
            sulfuras.updateQuality();
        }
        
        assertEquals(80, sulfuras.quality);
        assertEquals(10, sulfuras.sellIn);
    }
    
    @Test
    void conjured_degrades_twice_as_fast() {
        Item conjured = new ConjuredItem("Conjured Cake", 5, 20);
        Item normal = new NormalItem("Normal Cake", 5, 20);
        
        for (int day = 0; day < 5; day++) {
            int cBefore = conjured.quality;
            int nBefore = normal.quality;
            
            conjured.updateQuality();
            normal.updateQuality();
            
            int cDelta = conjured.quality - cBefore;
            int nDelta = normal.quality - nBefore;
            
            assertEquals(2 * nDelta, cDelta);
        }
    }
    
    @Test
    void quality_bounds_enforced() {
        Item[] items = {
            new NormalItem("Normal", 1, 1),
            new AgedBrie("Brie", 1, 49),
            new BackstagePass("Pass", 3, 48)
        };
        
        GildedRose shop = new GildedRose(items);
        
        for (int day = 0; day < 20; day++) {
            shop.updateQuality();
            
            for (Item item : items) {
                assertTrue(item.quality >= 0);
                assertTrue(item.quality <= 50);
            }
        }
    }
}