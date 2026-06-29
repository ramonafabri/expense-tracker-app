# Expense Tracker API

## English

This is a small Spring Boot REST API for tracking personal expenses. The project was created as a beginner-friendly backend portfolio project to practice Spring Boot, REST endpoints, service logic, Spring Data JPA, validation, custom exceptions, and an H2 database.

The app allows users to create, list, update, delete, filter, and calculate totals for expenses.

## Features

- Create a new expense
- List all expenses
- Find an expense by id
- Update an expense
- Delete an expense
- Filter expenses by category
- Filter expenses by date range
- Calculate total spending
- Calculate total spending by category

## Project Structure

```text
expense_tracker_app/src/main/java/com/ramonafabri/projects/expense_tracker_app
├── controller
│   └── ExpenseController.java
├── service
│   └── ExpenseService.java
├── repository
│   └── ExpenseRepository.java
├── model
│   ├── domain
│   │   ├── Expense.java
│   │   └── ExpenseCategory.java
│   └── dto
│       └── ExpenseCommand.java
├── exception
│   └── ExpenseNotFoundException.java
└── ExpenseTrackerAppApplication.java
```

## Example Request

```json
{
  "title": "Groceries",
  "amount": 45.5,
  "category": "FOOD",
  "expenseDate": "2026-06-29",
  "note": "Weekly shopping"
}
```

## Example Endpoints

```text
POST   /api/expenses
GET    /api/expenses
GET    /api/expenses/{id}
PUT    /api/expenses/{id}
DELETE /api/expenses/{id}
GET    /api/expenses/category/FOOD
GET    /api/expenses/date-range?start=2026-06-01&end=2026-06-30
GET    /api/expenses/total
GET    /api/expenses/total/category/FOOD
```

## H2 Database

The project uses an H2 in-memory database for learning and development. The H2 console is available at:

```text
/h2-console
```

JDBC URL:

```text
jdbc:h2:mem:expenses
```

## Hungarian / Magyar

Ez egy kisebb Spring Boot REST API szemelyes kiadasok kovetesere. A projekt celja, hogy gyakorolja a Spring Boot alapokat, REST vegpontokat, service reteget, Spring Data JPA-t, validaciot, egyedi hibakezelest es a H2 adatbazis hasznalatat.

Az alkalmazasban kiadasokat lehet letrehozni, listazni, modositani, torolni, szurni, valamint osszesitett koltseget szamolni.

## Funkciok

- Uj kiadas letrehozasa
- Osszes kiadas listazasa
- Kiadas keresese id alapjan
- Kiadas modositasa
- Kiadas torlese
- Szures kategoria alapjan
- Szures datum intervallum alapjan
- Teljes koltes kiszamitasa
- Teljes koltes kiszamitasa kategoria alapjan

## Projekt felepitese

```text
controller
```

Itt vannak a REST vegpontok. Az `ExpenseController` fogadja a HTTP kereseket.

```text
service
```

Itt van az uzleti logika. Az `ExpenseService` kezeli a kiadasok letrehozasat, modositast, torlest, szurest es osszegzest.

```text
repository
```

Itt van az adatbazis kapcsolat. Az `ExpenseRepository` Spring Data JPA segitsegevel kezeli az adatbazis muveleteket.

```text
model/domain
```

Itt vannak az adatbazis entitasok es enumok, peldaul `Expense` es `ExpenseCategory`.

```text
model/dto
```

Itt van a request body osztaly, az `ExpenseCommand`.

```text
exception
```

Itt vannak az egyedi hibak, peldaul `ExpenseNotFoundException`.

## Pelda Vegpontok

```text
POST   /api/expenses
GET    /api/expenses
GET    /api/expenses/{id}
PUT    /api/expenses/{id}
DELETE /api/expenses/{id}
GET    /api/expenses/category/FOOD
GET    /api/expenses/total
```

## Future Improvements

- Add unit and controller tests
- Add global exception handling with `@ControllerAdvice`
- Add pagination and sorting
- Replace H2 with MySQL or PostgreSQL later
