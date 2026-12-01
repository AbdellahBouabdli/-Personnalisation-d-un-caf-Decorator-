# Beverage Decorator Pattern (`tp6(exercice2)`)

A Java implementation of the **Decorator** structural design pattern applied to a coffee shop beverage ordering example. Base beverages can be dynamically wrapped with one or more condiment decorators to compose descriptions and calculate total costs in Moroccan Dirhams (`DH`).

## Project Structure

| File | Role in Pattern | Details |
| :--- | :--- | :--- |
| [`Boisson.java`](Boisson.java) | Component (`interface`) | Defines `description()` and `cout()` for all beverages and decorators. |
| [`Cafe.java`](Cafe.java) | Concrete Component | Represents a coffee beverage (defaults to `"Café"`, `10.0 DH`, or custom `nom` and `prix` via `Cafe(String, double)`). |
| [`DecorateurBoisson.java`](DecorateurBoisson.java) | Abstract Decorator | Implements `Boisson`, wraps a `Boisson` instance, and delegates `description()` and `cout()`. |
| [`Lait.java`](Lait.java) | Concrete Decorator | Appends `", Lait"` to the description and adds `2.0 DH`. |
| [`Chocolat.java`](Chocolat.java) | Concrete Decorator | Appends `", Chocolat"` to the description and adds `3.0 DH`. |
| [`Sucre.java`](Sucre.java) | Concrete Decorator | Appends `", Sucre"` to the description and adds `1.0 DH`. |
| [`Main.java`](Main.java) | Client / Demo | Demonstrates five beverage and condiment combinations. |

## Class Diagram

```mermaid
classDiagram
    class Boisson {
        <<interface>>
        +description() String
        +cout() double
    }

    class Cafe {
        -String nom
        -double prix
        +Cafe()
        +Cafe(String nom, double prix)
        +description() String
        +cout() double
    }

    class DecorateurBoisson {
        <<abstract>>
        -Boisson boisson
        +DecorateurBoisson(Boisson b)
        +description() String
        +cout() double
    }

    class Lait {
        -double supplement
        +Lait(Boisson b)
        +description() String
        +cout() double
    }

    class Chocolat {
        -double supplement
        +Chocolat(Boisson b)
        +description() String
        +cout() double
    }

    class Sucre {
        -double supplement
        +Sucre(Boisson b)
        +description() String
        +cout() double
    }

    Boisson <|.. Cafe
    Boisson <|.. DecorateurBoisson
    DecorateurBoisson o--> Boisson
    DecorateurBoisson <|-- Lait
    DecorateurBoisson <|-- Chocolat
    DecorateurBoisson <|-- Sucre
```

## Menu & Pricing

| Item | Type | Description Addition | Price / Supplement |
| :--- | :--- | :--- | :--- |
| `Cafe()` | Base beverage | `"Café"` | `10.0 DH` |
| `Lait` | Condiment | `", Lait"` | `+2.0 DH` |
| `Chocolat` | Condiment | `", Chocolat"` | `+3.0 DH` |
| `Sucre` | Condiment | `", Sucre"` | `+1.0 DH` |

## Getting Started

### Prerequisites

- Java Development Kit (JDK) installed and available on `PATH` (no external libraries required).

### Compile and Run

From the project root directory:

```bash
javac -encoding UTF-8 *.java
java Main
```

On Windows PowerShell/CMD, if accented characters (`é` in `Café`) do not display properly, run with UTF-8 console output:

```powershell
java -Dstdout.encoding=UTF-8 Main
```

### Expected Output

```text
Café : 10.0 DH
Café, Lait : 12.0 DH
Café, Chocolat : 13.0 DH
Café, Lait, Chocolat : 15.0 DH
Café, Lait, Chocolat, Sucre : 16.0 DH
```

## Extending the Project

- **Add a new base beverage:** Create a class implementing `Boisson` (for example, `The`) and implement `description()` and `cout()`.
- **Add a new condiment:** Create a class extending `DecorateurBoisson`, pass the wrapped `Boisson` to `super(b)`, and override `description()` and `cout()` to append the supplement label and cost.
