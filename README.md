# Library and Inventory Management System

A relational database-backed **Library and Inventory Management System** built for the **Ministry of Labor and Social Affairs of Ethiopia**. The system implements object-oriented business logic, structured relational storage, and disciplined software testing using **Java**, **C++**, and **SQL**.

---

## Key Features

- **Library Management:** Catalog books and reference materials, manage member records, track borrowing/return transactions, and enforce due-date rules.
- **Inventory Tracking:** Record institutional assets, monitor stock levels, track item issuance and returns, and maintain audit-friendly movement logs.
- **Object-Oriented Business Logic:** Modular design separating domain entities, service/business rules, and data access layers for maintainability and extensibility.
- **Relational Database Layer:** Normalized SQL schema enforcing primary keys, foreign keys, uniqueness, and referential integrity constraints.
- **Structured Testing:** Unit and integration test cases covering core CRUD operations, validation rules, and edge-case handling.

---

## Tech Stack

- **Languages:** Java, C++
- **Database:** SQL (Relational Database Management System)
- **Concepts:** Object-Oriented Programming (OOP), Relational Schema Design, Structured Software Testing

---

## Repository Structure

```text
library-inventory-system.-/
├── src/
│   ├── java/          # Application logic & OOP domain models
│   └── cpp/           # C++ modules / utility components
├── database/
│   ├── schema.sql     # Tables, keys, constraints, and indexes
│   └── seed.sql       # Sample (non-sensitive) data for testing
├── tests/
│   ├── java/          # Java unit & integration tests
│   └── cpp/           # C++ test harnesses
├── docs/
│   └── architecture.md
├── .gitignore
├── LICENSE
└── README.md
