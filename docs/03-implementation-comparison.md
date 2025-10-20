# Gilded Rose Kata: Comparing Four Approaches

## The Implementations

We'll compare four distinct solutions to the Gilded Rose kata, each teaching different lessons:

1. **Traditional Strategy Pattern** - Most common
2. **Polymorphic Inheritance (Sandi Metz)** - Most elegant
3. **State Machine** - Temporal patterns
4. **Immutable Strategy** - Complexity management principles

---

## 1. Traditional Strategy Pattern

### Code Structure

```java
interface UpdateStrategy {
    void update(Item item);
}

class NormalItemStrategy implements UpdateStrategy {
    public void update(Item item) {
        item.sellIn--;
        int degradation = item.sellIn < 0 ? 2 : 1;
        item.quality = Math.max(0, item.quality - degradation);
    }
}

// Usage
strategy = StrategyFactory.forItem(item);
strategy.update(item);
```

### Strengths

✅ Clean separation of concerns
✅ Each item type in its own class
✅ Easy to test
✅ Follows Open/Closed Principle
✅ Simple to understand

### Weaknesses

❌ Mutable state (`item.quality = ...`)
❌ Temporal transitions hidden in conditionals
✅ Requires factory to select strategy
❌ Strategy is external to Item

### What It Teaches

- **Type-based polymorphism**
- **Strategy pattern basics**
- **Separation of concerns**

---

## 2. Polymorphic Inheritance (Sandi Metz)

### Code Structure

```java
abstract class Item {
    String name;
    int sellIn;
    int quality;

    abstract void updateQuality();
}

class BackstagePass extends Item {
    void updateQuality() {
        sellIn--;
        if (sellIn < 0) {
            quality = 0;
        } else if (sellIn <= 5) {
            quality = Math.min(50, quality + 3);
        } else if (sellIn <= 10) {
            quality = Math.min(50, quality + 2);
        } else {
            quality = Math.min(50, quality + 1);
        }
    }
}
```

### Strengths

✅ Code structure mirrors domain
✅ Extremely elegant
✅ Each subclass is complete
✅ Polymorphic dispatch
✅ "Duplication cheaper than wrong abstraction"

### Weaknesses

❌ Violates kata constraint (modifies Item class)
❌ Mutable state
❌ Temporal phases still in conditionals
❌ Harder to share behavior

### What It Teaches

- **Domain-driven design**
- **Inheritance as type modeling**
- **When to use subclassing**
- **Simplicity over abstraction**

---

## 3. State Machine

### Code Structure

```java
interface ItemState {
    ItemState tick(Item item);
}

class BackstagePassNearEvent implements ItemState {
    public ItemState tick(Item item) {
        item.sellIn--;
        if (item.sellIn < 0) {
            item.quality = 0;
            return new BackstagePassExpired();
        }
        item.quality = Math.min(50, item.quality + 2);

        if (item.sellIn <= 5) {
            return new BackstagePassVeryClose();
        }
        return this;
    }
}

// Item holds state
class Item {
    ItemState state;
    void tick() { state = state.tick(this); }
}
```

### Strengths

✅ Temporal transitions explicit
✅ State changes are first-class
✅ State diagram maps to code
✅ Phases are named entities
✅ Easy to add new phases

### Weaknesses

❌ More classes than other approaches
❌ State-data synchronization concern
❌ Mutable state
❌ Requires careful initialization
❌ Can be overkill for simple lifecycles

### What It Teaches

- **Temporal state patterns**
- **Finite state machines**
- **Time-based transitions**
- **When behavior changes over time**

---

## 4. Immutable Strategy (New)

### Code Structure

```java
sealed interface ItemType permits Normal, AgedBrie, BackstagePass, Legendary, Conjured {
    Item update(Item item);
}

final class BackstagePass implements ItemType {
    private final int qualityIncrease;

    public Item update(Item item) {
        int newSellIn = item.sellIn() - 1;

        if (newSellIn < 0) {
            return new Item(item.name(), newSellIn, 0, this);
        }

        int newQuality = increaseQuality(item.quality(), qualityIncrease);

        ItemType nextType = this;
        if (newSellIn <= 5 && qualityIncrease < 3) {
            nextType = new BackstagePass(3);
        }

        return new Item(item.name(), newSellIn, newQuality, nextType);
    }
}

record Item(String name, int sellIn, int quality, ItemType type) {
    public Item tick() {
        return type.update(this);
    }
}
```

### Strengths

✅ **Immutable** - no shared mutable state
✅ **Boolean Blindness** - explicit types (sealed interface)
✅ **Design Reflectivity** - Item HAS-A type
✅ **Method Call Protocol** - immutability enforces correct usage
✅ Thread-safe by default
✅ Easy to reason about
✅ State transitions visible (type changes)
✅ Combines Strategy + State patterns

### Weaknesses

❌ Creates many objects (GC pressure)
❌ Less familiar to OOP developers
❌ Slightly more verbose
❌ Requires modern Java features (records, sealed)

### What It Teaches

- **Immutability benefits**
- **Boolean blindness avoidance**
- **Design reflectivity**
- **Functional approach to state**
- **Type safety through sealed types**

---

## Deep Comparison

### Design Principles Applied

| Principle               | Traditional         | Sandi Metz      | State Machine | Immutable                     |
| ----------------------- | ------------------- | --------------- | ------------- | ----------------------------- |
| **Boolean Blindness**   | ❌ Magic conditions | ❌ Conditionals | △ Partially   | ✅ Sealed types               |
| **Case Splits**         | ✅ Polymorphism     | ✅ Inheritance  | ✅ States     | ✅ Sealed interface           |
| **Design Reflectivity** | △ External strategy | ✅ IS-A Item    | △ HAS-A state | ✅ HAS-A type                 |
| **Immutability**        | ❌ Mutable          | ❌ Mutable      | ❌ Mutable    | ✅ Records                    |
| **Explicit States**     | ❌ No               | ❌ No           | ✅ Yes        | △ Via type changes            |
| **Temporal Modeling**   | ❌ Hidden           | ❌ Hidden       | ✅ Explicit   | △ Visible in type transitions |

### Code Metrics

| Metric              | Traditional | Sandi Metz | State Machine      | Immutable |
| ------------------- | ----------- | ---------- | ------------------ | --------- |
| **Classes**         | 6           | 6          | 15 (10 simplified) | 6         |
| **Mutability**      | High        | High       | Medium             | None      |
| **Explicit States** | No          | No         | Yes                | Via types |
| **Testability**     | Good        | Good       | Excellent          | Excellent |
| **Thread Safety**   | No          | No         | No                 | Yes       |
| **GC Pressure**     | Low         | Low        | Low                | Medium    |

### Complexity Addressed

| Complexity Type           | Traditional      | Sandi Metz       | State Machine    | Immutable           |
| ------------------------- | ---------------- | ---------------- | ---------------- | ------------------- |
| **Nested Conditionals**   | ✅ Eliminated    | ✅ Eliminated    | ✅ Eliminated    | ✅ Eliminated       |
| **Type Dispatch**         | ✅ Strategy      | ✅ Polymorphism  | △ Via state      | ✅ Sealed interface |
| **Temporal Transitions**  | ❌ Hidden        | ❌ Hidden        | ✅ Explicit      | △ Type changes      |
| **State Synchronization** | N/A              | N/A              | ⚠️ Manual        | ✅ Automatic        |
| **Boolean Blindness**     | ❌ Still present | ❌ Still present | ❌ Still present | ✅ Eliminated       |

---

## Key Differentiators

### Traditional Strategy: "Behavior by Type"

**Focus:** Each item TYPE gets its own strategy class
**Best for:** Simple type-based variation
**Teaches:** Strategy pattern basics

### Sandi Metz: "Domain as Types"

**Focus:** Item types are DOMAIN entities
**Best for:** When types are truly distinct concepts
**Teaches:** Domain-driven design, elegant OOP

### State Machine: "Behavior by Temporal Phase"

**Focus:** Item STATES are lifecycle phases
**Best for:** Complex temporal transitions
**Teaches:** State machines, temporal modeling

### Immutable Strategy: "Complexity Management"

**Focus:** Multiple complexity patterns combined
**Best for:** Systems needing thread safety, immutability
**Teaches:** Boolean blindness, immutability, type safety

---

## The Unique Value of Immutable Strategy

### 1. Boolean Blindness Elimination

**Problem in other approaches:**

```java
if (item.sellIn <= 5) { /* ... */ }
// What does 5 mean? What state are we in?
```

**Immutable solution:**

```java
sealed interface ItemType { /* ... */ }
final class BackstagePass implements ItemType {
    private final int qualityIncrease; // Explicit parameter
}
```

**Benefit:** Types are named, not magic numbers/conditions

### 2. Design Reflectivity

**Problem in Strategy:**

```java
// Strategy is EXTERNAL to Item
StrategyFactory.forItem(item).update(item);
```

**Immutable solution:**

```java
// Type is PART OF Item's identity
record Item(String name, int sellIn, int quality, ItemType type) {
    public Item tick() { return type.update(this); }
}
```

**Benefit:** Code structure mirrors domain structure

### 3. Immutability Enforces Protocol

**Problem in all mutable approaches:**

```java
item.sellIn = -1; // Oops, forgot to update state!
item.quality = 200; // Oops, violated bounds!
```

**Immutable solution:**

```java
// Can't modify fields - must go through tick()
item = item.tick(); // Returns new item with validated values
```

**Benefit:** Impossible to violate invariants

### 4. State Transitions as Type Changes

**Mutable approaches:**

```java
// State change is invisible
item.state = new BackstagePassVeryClose();
// or
item.updateQuality(); // What changed?
```

**Immutable approach:**

```java
Item before = item;
Item after = item.tick();

// Type might change!
before.type(); // BackstagePass(increase=2)
after.type();  // BackstagePass(increase=3)
```

**Benefit:** State changes are VISIBLE in type changes

---

## When to Use Each Approach

### Use Traditional Strategy When:

- ✅ You have 5-15 item types
- ✅ Behavior varies by type
- ✅ Team is comfortable with strategy pattern
- ✅ Mutability is acceptable
- ✅ **For Gilded Rose kata itself**

### Use Sandi Metz's Polymorphism When:

- ✅ You can modify the base class
- ✅ Types are distinct domain concepts
- ✅ Team values elegant OOP
- ✅ Simplicity over flexibility
- ✅ **When "duplication cheaper than abstraction"**

### Use State Machine When:

- ✅ Behavior changes significantly over TIME
- ✅ 4+ distinct temporal phases
- ✅ Multiple types share lifecycles
- ✅ Debugging requires "what state am I in?"
- ✅ **When temporal transitions are complex**

### Use Immutable Strategy When:

- ✅ Thread safety is required
- ✅ You want referential transparency
- ✅ Teaching complexity management
- ✅ You need audit trails (old Item + new Item)
- ✅ Team is comfortable with functional concepts
- ✅ **When multiple complexity principles matter**

---

## The Meta-Lesson

**Each approach teaches different lessons:**

| Approach          | Primary Lesson        | Secondary Lesson      |
| ----------------- | --------------------- | --------------------- |
| **Traditional**   | Strategy pattern      | Type-based dispatch   |
| **Sandi Metz**    | Domain modeling       | Simplicity wins       |
| **State Machine** | Temporal patterns     | State transitions     |
| **Immutable**     | Complexity principles | Immutability benefits |

**The Gilded Rose kata is rich enough to teach ALL of these lessons.**

Different solutions aren't "right" or "wrong"—they reveal different aspects of software design.

---

## Combining Approaches

You can actually combine multiple insights:

### State Machine + Immutability

```java
record Item(String name, int sellIn, int quality, ItemState state) {
    public Item tick() {
        return state.tick(this); // Returns new Item with new state
    }
}

interface ItemState {
    Item tick(Item current); // Returns new Item instead of mutating
}
```

### Polymorphism + State Machine

```java
abstract class Item {
    ItemState state;

    abstract ItemState initialState();

    Item tick() {
        state = state.tick(this);
        return this;
    }
}

class BackstagePass extends Item {
    ItemState initialState() {
        return new BackstagePassFarFuture();
    }
}
```

**The patterns are orthogonal—you can mix them!**

---

## Summary

**For the Gilded Rose kata specifically:**

- Traditional Strategy: ⭐⭐⭐⭐⭐ (Best balance)
- Sandi Metz: ⭐⭐⭐⭐⭐ (Most elegant)
- State Machine: ⭐⭐⭐ (Educational but overkill)
- Immutable: ⭐⭐⭐⭐ (Best for learning principles)

**For learning software design:**

- Traditional Strategy: ⭐⭐⭐ (Teaches one pattern)
- Sandi Metz: ⭐⭐⭐⭐ (Teaches domain modeling)
- State Machine: ⭐⭐⭐⭐⭐ (Teaches temporal patterns)
- Immutable: ⭐⭐⭐⭐⭐ (Teaches multiple principles)

**For real production systems:**

- Depends entirely on your constraints (mutability, scale, complexity, team skills)

**The real lesson:** There is no "best" solution. Each reveals different design forces at play.
