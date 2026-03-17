## Multithreaded Coffee Shop

This project demonstrates **Java concurrency** concepts in the context of a simple coffee shop simulation.
Multiple `Customer` threads place orders concurrently while `Barista` threads prepare them in the background
using a thread-safe `OrderQueue` and an observer-style notification mechanism.

### Requirements

- Java 17+
- Maven 3.8+

### How to Run

```bash
mvn clean compile exec:java
```

You should see customers placing orders concurrently and baristas preparing them, with notifications printed
when each order is ready.

### Concepts Demonstrated

- Thread creation using `Thread` and `Runnable`
- Producer-consumer pattern with a blocking queue
- Synchronization and thread-safe collections
- Simple Observer-style callback from `CoffeeShop` to `Customer`

