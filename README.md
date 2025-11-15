
# 📦 Payment Processing System (Java)

A clean, beginner-friendly Java project demonstrating **Strategy Pattern**, **Factory Pattern**, and **SOLID principles** through a simple yet extensible **Payment Processing System**.

---
# ⭐ 1. What is this project?

A **console-based Java application** that simulates an e-commerce payment system.
It supports multiple payment methods:

* 💳 Credit Card
* 🅿️ PayPal
* 🔗 UPI

The payment method is selected **dynamically at runtime** using the **Strategy Pattern**.
A **Factory Pattern** is used to create payment strategies cleanly.

---

# 🎯 2. Why did I build this?


* Good OOP knowledge
* Understanding of design patterns
* Code that follows SOLID

---

# 🧠 3. How does it work?

### 👉 Step 1: User selects a payment method (e.g., "card")

### 👉 Step 2: The Factory creates the correct strategy object

### 👉 Step 3: ShoppingCart receives the strategy

### 👉 Step 4: Strategy’s `pay()` method executes dynamically

This means you can add:

* New payment types
* New implementations
* New business logic

…without touching existing code (OCP — Open/Closed Principle).

---

# 🏗 4. Architecture

```
payment-system/
 ├─ src/com/payments/strategy/
 │      ├─ PaymentStrategy.java
 │      ├─ CreditCardPayment.java
 │      ├─ PayPalPayment.java
 │      ├─ UpiPayment.java
 │
 ├─ src/com/payments/factory/
 │      └─ PaymentFactory.java
 │
 ├─ src/com/payments/cart/
 │      └─ ShoppingCart.java
 │
 ├─ src/com/payments/main/
 │      └─ Main.java
 └─ README.md
```

---

# 🧩 5. Design Patterns Used

## 🔹 **Strategy Pattern**

Used for switching payment methods dynamically.

```java
public interface PaymentStrategy {
    void pay(int amount);
}
```

Each payment type implements this interface.

---

## 🔹 **Factory Pattern**

Used to create the correct payment strategy based on user input.

```java
PaymentStrategy method =
    PaymentFactory.getPaymentMethod("card", "1234-5678-9012");
```

This avoids:

❌ `new CreditCardPayment(...)` everywhere
✔ Clean, extendable creation logic

---

# 🛠 6. Example Usage

```java
ShoppingCart cart = new ShoppingCart();

PaymentStrategy method1 =
        PaymentFactory.getPaymentMethod("card", "1234-5678-9012");

cart.setPaymentStrategy(method1);
cart.checkout(500);
```

**Output**
![Demo](demo.png)

# ✔ 7. SOLID Principles Implemented

| Principle                     | How it's implemented                                                       |
| ----------------------------- | -------------------------------------------------------------------------- |
| **S — Single Responsibility** | Each class has one purpose (Card class handles only card payment).         |
| **O — Open/Closed**           | Add new payments without editing existing code.                            |
| **L — Liskov**                | All strategies substitute the interface correctly.                         |
| **I — Interface Segregation** | Only one interface: PaymentStrategy.                                       |
| **D — Dependency Inversion**  | ShoppingCart depends on `PaymentStrategy` interface, not concrete classes. |

---

# 🚀 8. How to Run

1. Clone repo
2. Open folder in IntelliJ / VS Code / Eclipse
3. Run `Main.java`

No external libraries needed.

---

