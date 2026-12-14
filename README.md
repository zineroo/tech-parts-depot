# Tech Parts Depot: Inventory Management (Spring Boot)

A web app for a fictional computer parts shop. It tracks **parts** (CPUs, RAM, SSDs, power supplies, fans) and the **products** built from them (pre-built PCs), with inventory limits, validation and a "Buy Now" purchase flow.

Built with **Java 17, Spring Boot, Spring Data JPA, Thymeleaf and H2**.

---

## Features

- **Parts and products:** add, update, delete and search, with in-house and outsourced parts.
- **Min / max inventory per part:** every part has a minimum and maximum stock level.
- **Validation with clear messages:**
  - A part's stock must stay between its min and max ("Inventory cannot be below Min", "Inventory cannot exceed Max", "Min cannot exceed Max").
  - Raising a product's stock uses up its parts. Before saving, the app checks that no part would drop below its minimum. If one would, the form stays open with the user's values and shows one clear error instead of a server error page.
- **Buy Now:** each product has a Buy Now button that takes one unit out of stock. It uses a single atomic database update (`UPDATE … WHERE inv > 0`), so stock can never go negative, even with two purchases at the same moment.
- **Sample data on first run:** 5 parts and 5 products (Starter PC, Office PC, Silent PC, Gaming Lite, Creator PC) load only when the database is empty, so real data is never overwritten.
- **About page** describing the shop, linked from the main screen.
- **Persistent storage:** data is saved to a local H2 database file, so it survives restarts.

## Tests

JUnit tests cover the domain classes, repository and service layers, including the inventory rules:

- stock below min → invalid
- stock above max → invalid
- stock exactly at min or max → valid

Run them with:

```bash
mvn test
```

## Run it

**Requirements:** Java 17 or newer and Maven 3.6+. Or open the folder in IntelliJ IDEA and run `DemoApplication`.

```bash
mvn spring-boot:run
```

Then open **http://localhost:8080/mainscreen**.

The database is created in a `data/` folder on first run. Delete that folder to reset to the sample data.

The H2 database console is at http://localhost:8080/h2-console (JDBC URL `jdbc:h2:file:./data/inventory`, user `sa`, no password).

## How it's organized

```
src/main/java/com/example/demo/
├── domain/        # Part (base), InhousePart, OutsourcedPart, Product
├── repositories/  # Spring Data JPA repositories (incl. the atomic buy query)
├── service/       # service layer between controllers and repositories
├── validators/    # custom Bean Validation annotations and validators
├── controllers/   # web controllers: main screen, part/product forms, buy, about
└── bootstrap/     # sample data loaded on first run

src/main/resources/
├── templates/     # Thymeleaf pages
└── application.properties
```

## What I built

The app started from a basic Spring Boot parts-and-products starter. My additions:

- the shop customization and About page
- first-run sample data with an empty-database guard
- the Buy Now flow with the atomic stock update and success/failure messages
- min/max inventory fields on parts, the bounds validator and form error messages
- the product inventory pre-check that protects part minimums
- unit tests for the inventory rules

## Author

Jawad Ahmad, [@zineroo](https://github.com/zineroo)

## License

MIT © 2026 Jawad Ahmad (@zineroo). See [LICENSE](LICENSE).
