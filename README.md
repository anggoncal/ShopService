# ShopService

A Java command-line shop where customers can find products by ID, add several products to a cart, and place an order. Products and orders are stored in memory.

## Build and Test

From the project folder containing `pom.xml`, run `mvn clean verify` to build the JAR in `target/` and run the JUnit tests with AssertJ. Use the JDK version configured in `pom.xml`.

```powershell
mvn clean verify
```

## Run the Command-Line Interface

Run `Main` in IntelliJ, or run this command after building:

```powershell
java -cp target/classes Main
```

| ID | Product | Price |
| --- | --- | ---: |
| `p1` | Keyboard | €40.00 |
| `p2` | Mouse | €20.00 |
| `p3` | Screen | €140.00 |

Enter a product ID and quantity for each item. Press Enter at the ID prompt to finish adding items. Then enter an ID to remove that item, or press Enter again to keep everything.

Example session:

```text
Product ID: p1
Quantity: 2
Product ID: p2
Quantity: 1
Product ID: [Enter]
Product ID to remove: [Enter]
Total price for order: 100.00 €
```

## Bonus Features

- Multiple products per order, each with its own quantity
- Item removal before checkout
- Order totals calculated with `BigDecimal`