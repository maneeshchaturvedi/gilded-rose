package com.stackshala.gildedrose.statemachine;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Random;
class GildedRoseTest {
    
    @Test
    void normalItem_transitions_through_complete_lifecycle() {
        Item item = Item.normal("Normal", 2, 5);
        
        assertEquals("FreshState", item.state.getClass().getSimpleName());
        item.tick();
        assertEquals(4, item.quality);
        assertEquals(1, item.sellIn);
        
        item.tick();
        assertEquals("ExpiredState", item.state.getClass().getSimpleName());
        assertEquals(3, item.quality);
        
        item.tick();
        assertEquals(1, item.quality);
        
        item.tick();
        assertEquals("WorthlessState", item.state.getClass().getSimpleName());
        assertEquals(0, item.quality);
        
        item.tick();
        assertEquals(0, item.quality);
    }
    
    @Test
    void backstagePass_transitions_through_all_urgency_levels() {
        Item pass = Item.backstagePass("Backstage", 12, 10);
        
        pass.tick();
        assertEquals(11, pass.quality);
        assertEquals("BackstagePassFarFuture", pass.state.getClass().getSimpleName());
        
        pass.tick();
        assertEquals(12, pass.quality);
        assertEquals("BackstagePassNearEvent", pass.state.getClass().getSimpleName());
        
        for (int i = 0; i < 5; i++) {
            pass.tick();
        }
        assertEquals(22, pass.quality);
        assertEquals("BackstagePassVeryClose", pass.state.getClass().getSimpleName());
        
        for (int i = 0; i < 5; i++) {
            pass.tick();
        }
        assertEquals(37, pass.quality);
        
        pass.tick();
        assertEquals("BackstagePassExpired", pass.state.getClass().getSimpleName());
        assertEquals(0, pass.quality);
    }
    
    @Test
    void quality_bounds_are_enforced() {
        Item brie = Item.agedBrie("Aged Brie", 10, 49);
        brie.tick();
        assertEquals(50, brie.quality);
        assertEquals("MaxQualityState", brie.state.getClass().getSimpleName());
        
        brie.tick();
        assertEquals(50, brie.quality);
        
        Item expired = Item.normal("Normal", -5, 1);
        expired.tick();
        assertEquals(0, expired.quality);
        assertEquals("WorthlessState", expired.state.getClass().getSimpleName());
        
        expired.tick();
        assertEquals(0, expired.quality);
    }
    
    @Test
    void conjuredItems_degrade_at_2x_speed() {
        Item conjured = Item.conjured("Conjured", 3, 10);
        Item normal = Item.normal("Normal", 3, 10);
        
        for (int day = 0; day < 3; day++) {
            int conjuredBefore = conjured.quality;
            int normalBefore = normal.quality;
            
            conjured.tick();
            normal.tick();
            
            int conjuredDelta = conjured.quality - conjuredBefore;
            int normalDelta = normal.quality - normalBefore;
            
            assertEquals(2 * normalDelta, conjuredDelta);
        }
    }
    
    @Test
    void sulfuras_never_changes() {
        Item sulfuras = Item.legendary("Sulfuras", 10, 80);
        
        for (int i = 0; i < 100; i++) {
            sulfuras.tick();
        }
        
        assertEquals("LegendaryState", sulfuras.state.getClass().getSimpleName());
        assertEquals(80, sulfuras.quality);
        assertEquals(10, sulfuras.sellIn);
    }
    
    @Test
    void property_quality_always_within_bounds() {
        Random random = new Random(42);
        
        for (int trial = 0; trial < 100; trial++) {
            int initialSellIn = random.nextInt(30) - 10;
            int initialQuality = Math.max(0, Math.min(50, random.nextInt(60)));
            int daysToSimulate = random.nextInt(50) + 1;
            
            Item[] items = {
                Item.normal("Normal", initialSellIn, initialQuality),
                Item.agedBrie("Aged Brie", initialSellIn, initialQuality),
                Item.backstagePass("Backstage", initialSellIn, initialQuality)
            };
            
            GildedRose app = new GildedRose(items);
            
            for (int day = 0; day < daysToSimulate; day++) {
                app.updateQuality();
                
                for (Item item : items) {
                    assertTrue(item.quality >= 0, 
                        String.format("Trial %d, Day %d: %s quality negative: %d", 
                            trial, day, item.name, item.quality));
                    assertTrue(item.quality <= 50, 
                        String.format("Trial %d, Day %d: %s quality > 50: %d", 
                            trial, day, item.name, item.quality));
                }
            }
        }
    }
    
    @Test
    void factory_methods_initialize_correct_states() {
        // Normal items
        assertEquals("FreshState", Item.normal("Test", 5, 10).state.getClass().getSimpleName());
        assertEquals("ExpiredState", Item.normal("Test", -1, 10).state.getClass().getSimpleName());
        assertEquals("WorthlessState", Item.normal("Test", 5, 0).state.getClass().getSimpleName());
        
        // Backstage passes
        assertEquals("BackstagePassFarFuture", Item.backstagePass("Test", 15, 10).state.getClass().getSimpleName());
        assertEquals("BackstagePassNearEvent", Item.backstagePass("Test", 8, 10).state.getClass().getSimpleName());
        assertEquals("BackstagePassVeryClose", Item.backstagePass("Test", 3, 10).state.getClass().getSimpleName());
        assertEquals("BackstagePassExpired", Item.backstagePass("Test", -1, 0).state.getClass().getSimpleName());
        
        // Aged Brie
        assertEquals("AgingState", Item.agedBrie("Test", 5, 10).state.getClass().getSimpleName());
        assertEquals("MaxQualityState", Item.agedBrie("Test", 5, 50).state.getClass().getSimpleName());
    }
}
