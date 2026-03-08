# Library Management System

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Course](https://img.shields.io/badge/Course-ITCS214%20Data%20Structures-blue?style=for-the-badge)

A console-based library management system built as a course project for **ITCS214 — Data Structures** at university. The system manages books and library members using linked lists as the core data structure.

---

## Features

| #     | Service                               |
| ----- | ------------------------------------- |
| 1     | Add a book                            |
| 2     | Delete a book                         |
| 3     | Add a member                          |
| 4     | Delete a member                       |
| 5     | Search for a book by accession number |
| 6     | Search for a member by CPR            |
| 7     | Issue a book to a member              |
| 8     | Return a book                         |
| 9     | Print books issued to a member        |
| 10    | Check if a book is currently issued   |
| 11–14 | Inspect list sizes and empty status   |

---

## Project Structure

```
src/ProjectItcs214/
├── LibraryMain.java      # Entry point — menu loop & user input
├── LibrarySystem.java    # Core logic (add, delete, search, issue, return)
├── Book.java             # Book model
├── LibMember.java        # Library member model
└── utils.java            # Display helpers
```

---

## Data Structures Used

- **`LinkedList<Book>`** — dynamic book collection
- **`LinkedList<LibMember>`** — dynamic member collection
- **`Book[10]`** — fixed array per member for issued books (max 10 per member)

---

## Business Rules

- ISBN must be exactly **13 digits**
- Accession number must be **≥ 1001**
- A book cannot be deleted while it is issued to a member
- A member cannot be deleted while they hold any issued book
- A member can hold a maximum of **10 books** at a time

---

## How to Run

> The folder **must** be named `ProjectItcs214` because of the Java package declaration.

```bash
# 1 — Clone into a folder named ProjectItcs214
git clone https://github.com/YOUR_USERNAME/YOUR_REPO.git ProjectItcs214

# 2 — Go one level up
cd ..

# 3 — Compile
javac ProjectItcs214/*.java

# 4 — Run
java ProjectItcs214.LibraryMain
```

Or open in **IntelliJ IDEA** and run `LibraryMain` directly.
