# Inventory Component

A reusable Java inventory management component developed as part of **CSE 2231: Software II — Software Development and Design** at The Ohio State University.

This project implements an inventory data abstraction that allows clients to store, organize, and manage quantities of different items. It follows the OSU CSE component-based software design discipline, using layered interfaces, an abstract secondary implementation, and a concrete map-backed implementation.

The component is demonstrated through two different client applications: a retail stockroom inventory system and a game-inspired loot inventory.

---

## Overview

The Inventory component provides a reusable way to represent collections of named items and their associated quantities.

Rather than building an inventory system around one specific application, the goal was to create a general-purpose component that can be reused by different clients without requiring them to understand its internal implementation.

For example, a retail stockroom might use an inventory to track how many units of each product are available, while a game might use the same component to track items collected by a player.

Both applications rely on the same underlying Inventory abstraction.

### Project Goals

- Apply object-oriented programming and abstraction.
- Implement a layered component architecture.
- Practice designing interfaces and abstract classes.
- Use the OSU `Map` component for data representation.
- Develop systematic unit tests using JUnit.
- Implement standard Java object methods.
- Build reusable software with separation of concerns.

---

## Features

### Inventory Management

The component supports fundamental inventory operations, including:

- Adding items and their quantities.
- Managing multiple quantities of the same item.
- Removing inventory entries.
- Retrieving the quantity associated with a particular item.
- Determining the current inventory size.
- Removing an available inventory entry when needed.

### Reusable Component Design

The Inventory component separates its public interface from its internal representation.

Clients interact with the `Inventory` abstraction rather than directly accessing the underlying map. This makes the component reusable and allows its implementation to change without requiring changes to client programs.

### Standard Object Methods

The secondary implementation provides common Java methods:

- `equals()` — compares inventories based on their contents.
- `hashCode()` — generates a hash code consistent with inventory equality.
- `toString()` — provides a readable representation of an inventory.

The hash code implementation is designed to be independent of the order in which inventory entries are stored.

### Systematic Testing

The project includes JUnit tests covering inventory operations, edge cases, and common object methods.

Testing includes:

- Adding items and quantities.
- Checking quantities for existing and nonexistent items.
- Case-sensitive item names.
- Empty and populated inventories.
- Inventory size behavior.
- Removing quantities and inventory entries.
- Verifying that query operations do not modify the inventory.
- Testing equality, hash codes, and string representations.

---

## Architecture and Design

The component follows the layered software design discipline taught in OSU CSE 2231.

Its architecture separates fundamental operations, enhanced operations, shared secondary implementations, and concrete data representation.

### 1. InventoryKernel

**File:** `InventoryKernel.java`

The kernel interface defines the fundamental operations required to manage an inventory.

It establishes the core behavior that every implementation of the Inventory component must support.

The kernel provides the foundation upon which the enhanced interface and concrete implementation are built.

### 2. Inventory

**File:** `Inventory.java`

The Inventory interface extends the kernel interface with additional functionality.

It provides the complete public interface that clients use when working with an inventory.

This allows clients to interact with the component without depending on its internal data structure.

### 3. InventorySecondary

**File:** `InventorySecondary.java`

The secondary abstract class provides implementations of common and secondary methods shared across Inventory implementations.

It includes methods such as:

- `equals()`
- `hashCode()`
- `toString()`

Centralizing these implementations avoids unnecessary duplication and keeps the concrete implementation focused on its fundamental operations.

### 4. Inventory1L

**File:** `Inventory1L.java`

The concrete implementation of the Inventory component.

It uses the OSU `Map<String, Integer>` abstraction to represent inventory entries, where:

- The key represents an item name.
- The value represents the quantity associated with that item.

This representation provides a straightforward way to associate item names with their quantities while keeping the underlying implementation hidden from clients.

---

## Project Structure

```text
inventory-component/
│
├── src/
│   └── components/
│       └── inventory/
│           ├── InventoryKernel.java
│           ├── Inventory.java
│           ├── InventorySecondary.java
│           └── Inventory1L.java
│
├── test/
│   └── components/
│       └── inventory/
│           ├── Inventory1LTest.java
│           └── InventoryTest.java
│
├── doc/
│   └── DIRECTIONS.md
│
├── lib/
│   └── Project libraries and dependencies
│
├── CHANGELOG.md
├── README.md
└── LICENSE
```

The two client programs, `StoreStockroom` and `LootBag`, demonstrate how the Inventory component can be reused in different application scenarios.

### Source Code

| File | Responsibility |
|---|---|
| `InventoryKernel.java` | Defines the fundamental inventory operations. |
| `Inventory.java` | Defines the complete public Inventory interface. |
| `InventorySecondary.java` | Implements shared secondary and common methods. |
| `Inventory1L.java` | Provides the concrete map-backed implementation. |

### Testing

| File | Responsibility |
|---|---|
| `Inventory1LTest.java` | Tests the concrete `Inventory1L` implementation. |
| `InventoryTest.java` | Tests the Inventory component's shared behavior. |

### Documentation

| File | Responsibility |
|---|---|
| `DIRECTIONS.md` | Contains the portfolio project reflection and assignment documentation. |
| `CHANGELOG.md` | Records project changes and development history. |
| `README.md` | Provides an overview of the project, architecture, and use cases. |

---

## Client Applications and Use Cases

The component is demonstrated through two different applications.

Both use the same Inventory abstraction, showing how a reusable component can support different client requirements.

### 1. StoreStockroom

A retail stockroom inventory application.

This client uses the Inventory component to represent products and the quantities available in a stockroom.

For example, a stockroom might track:

| Item | Quantity |
|---|---:|
| Apples | 25 |
| Bananas | 18 |
| Oranges | 12 |
| Milk | 8 |

The inventory can be updated as products are received or removed. The client uses the Inventory interface to manage stock without needing to understand the underlying map representation.

### 2. LootBag

A game-inspired inventory application.

This client uses the same Inventory component to represent items collected by a player.

For example, a player's inventory might contain:

| Item | Quantity |
|---|---:|
| Health Potions | 5 |
| Gold Coins | 120 |
| Iron Swords | 2 |
| Healing Herbs | 8 |

The player can collect items, track quantities, and remove items from their inventory.

Unlike the stockroom application, this client demonstrates how the same component can support a game-related scenario.

### Why Two Use Cases?

These applications demonstrate the flexibility of component-based software design.

Although both applications manage item quantities, they serve different purposes:

- `StoreStockroom` focuses on managing retail product stock.
- `LootBag` focuses on managing a player's collected game items.

Neither client needs to know how the Inventory component stores its data internally.

---

## Technologies and Tools

| Technology | Purpose |
|---|---|
| Java | Primary programming language. |
| OSU Components | Component interfaces and map abstraction. |
| JUnit | Unit testing and verification. |
| VS Code | Development environment. |
| Git | Version control. |
| GitHub | Source code hosting and collaboration. |

---

## Testing

Testing is an important part of the project.

The Inventory component includes systematic JUnit tests designed to verify the behavior of its kernel, enhanced, and common methods.

The tests cover normal operations, boundary conditions, and different inventory states.

Particular attention is given to ensuring that methods behave correctly when inventories are empty, contain multiple entries, or are queried for items that do not exist.

The test suite also verifies that query methods do not unintentionally modify the inventory.

---

## Key Concepts Demonstrated

This project provided practical experience with several important software engineering concepts:

- **Abstraction:** Defining component behavior through interfaces without exposing implementation details.
- **Encapsulation:** Hiding the underlying map representation from client applications.
- **Layered Architecture:** Separating kernel methods, enhanced methods, secondary implementations, and concrete implementations.
- **Data Structures:** Using maps to associate item names with quantities.
- **Software Testing:** Designing systematic tests for normal cases, edge cases, and common methods.
- **Code Reusability:** Creating one component that supports multiple independent client applications.
- **Version Control:** Managing project development using Git and GitHub.

---

## Learning Outcomes

Through this project, I gained experience designing and implementing reusable Java components while following the OSU software development discipline.

I developed a stronger understanding of how interfaces, abstract classes, and concrete implementations work together to create modular software.

I also gained practical experience writing systematic JUnit tests, implementing common object methods, documenting code, and building client applications around reusable abstractions.

Most importantly, this project reinforced the importance of separating a component's behavior from its implementation so that software can be reused in different contexts.

---

## Author

**Tejas Naik**

Computer Engineering Student  
The Ohio State University

Developed as part of **CSE 2231 — Software II: Software Development and Design**.

---
