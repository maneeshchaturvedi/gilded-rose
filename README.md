# Gilded Rose: Complexity Patterns Analysis

A comprehensive exploration of four distinct approaches to the famous [Gilded Rose Refactoring Kata](https://github.com/emilybache/GildedRose-Refactoring-Kata), each teaching different software complexity patterns.

## 🎯 What This Repository Offers

Four complete implementations, each revealing different insights:

1. **Traditional Strategy Pattern** - Industry-standard approach
2. **Polymorphic Inheritance** (Sandi Metz) - Elegant domain modeling
3. **State Machine** - Temporal state transitions
4. **Immutable Strategy** - Complexity management patterns

## 📚 Quick Start

```bash
# Clone the repository
git clone https://github.com/maneeshchaturvedi/gilded-rose.git
cd gilded-rose

# Run a specific demo:
mvn exec:java -Dexec.mainClass="com.stackshala.gildedrose.strategy.GildedRoseStrategy"

mvn exec:java -Dexec.mainClass="com.stackshala.gildedrose.polymorphic.GildedRosePolymorphic"

mvn exec:java -Dexec.mainClass="com.stackshala.gildedrose.statemachine.GildedRoseStateMachine"


mvn exec:java -Dexec.mainClass="com.stackshala.gildedrose.immutable.GildedRoseImmutable"

# Run all tests
mvn test
```

## 📖 Documentation

- [What Everyone Misses](docs/01-what-everyone-misses.md) - State Machine approach
- [Four Complexity Patterns](docs/02-four-complexity-patterns.md) - Immutable approach
- [Complete Comparison](docs/03-implementation-comparison.md) - All approaches compared

## 🔍 Implementation Overview

### 1. Traditional Strategy Pattern ⭐⭐⭐⭐⭐

**Best for:** Production use, interviews, teaching basics

**Key Lesson:** Strategy pattern for type-based variation

### 2. Polymorphic Inheritance ⭐⭐⭐⭐⭐

**Best for:** Domain modeling, elegant OOP

**Key Lesson:** Code structure mirrors domain structure

### 3. State Machine ⭐⭐⭐⭐

**Best for:** Complex temporal lifecycles, learning patterns

**Key Lesson:** Temporal state transitions made explicit

### 4. Immutable Strategy ⭐⭐⭐⭐⭐

**Best for:** Thread safety, teaching multiple patterns

**Key Lesson:** Boolean blindness, immutability, design reflectivity

## 🎓 Learning Path

### Week 1: Understand the Basics

- Implement Traditional Strategy
- Read Sandi Metz's approach
- Compare both solutions

### Week 2: See Deeper Patterns

- Read "What Everyone Misses"
- Implement State Machine
- Understand temporal patterns

### Week 3: Learn Complexity Patterns

- Read "Four Complexity Patterns"
- Implement Immutable version
- Identify patterns in your code

### Week 4: Apply to Real Code

- Find similar patterns in production
- Refactor using learned patterns
- Measure impact

## 🔧 Requirements

- **Java 11+** for most implementations
- **Java 17+** for Immutable Strategy (uses records and sealed interfaces)
- **JUnit 5** for running tests

## 📊 Comparison Matrix

| Aspect                | Traditional | Sandi Metz | State Machine | Immutable  |
| --------------------- | ----------- | ---------- | ------------- | ---------- |
| **Simplicity**        | ⭐⭐⭐⭐⭐  | ⭐⭐⭐⭐⭐ | ⭐⭐⭐        | ⭐⭐⭐⭐   |
| **Learning Value**    | ⭐⭐⭐      | ⭐⭐⭐⭐   | ⭐⭐⭐⭐⭐    | ⭐⭐⭐⭐⭐ |
| **Thread Safety**     | ❌          | ❌         | ❌            | ✅         |
| **Temporal Modeling** | ❌          | ❌         | ✅            | △          |
| **Immutability**      | ❌          | ❌         | ❌            | ✅         |

## 🤝 Contributing

Contributions welcome! See [CONTRIBUTING.md](CONTRIBUTING.md) for guidelines.

## 📝 Credits

- **Original Kata**: Terry Hughes (2011)
- **Kata Maintenance**: [Emily Bache](https://github.com/emilybache)
- **Polymorphic Approach**: [Sandi Metz](https://www.youtube.com/watch?v=8bZh5LMaSmE)
- **This Analysis**: [Maneesh Chaturvedi - Stackshala]

## 📄 License

MIT License - See [LICENSE](LICENSE) for details

Original Gilded Rose kata is freely available for educational use.

## 🔗 Links

- [Original Kata Repository](https://github.com/emilybache/GildedRose-Refactoring-Kata)
- [Sandi Metz's Talk](https://www.youtube.com/watch?v=8bZh5LMaSmE)
- [Our Course: Managing Software Complexity](https://www.stackshala.com)

---

**⭐ Star this repository if you found it valuable!**

**💬 Have questions or insights? Open an issue or discussion!**
