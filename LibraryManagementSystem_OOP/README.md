# OOP-Based Library Management System

A Java Swing desktop application demonstrating all four pillars of Object-Oriented Programming (OOP).

## Features
- Add Book and Magazine items
- Search items by ID
- Update book information
- Delete items (only when no copies are issued)
- Issue and return copies
- View all records and available-copy count
- Show polymorphic item descriptions

## Four OOP pillars used

### 1. Encapsulation
- `LibraryItem` keeps fields such as `itemId`, `title`, `author`, `totalCopies`, and `availableCopies` private.
- `Member` keeps member details private.
- Data is accessed and validated through public getters and setters.

### 2. Inheritance
- `Book extends LibraryItem`
- `Magazine extends LibraryItem`
- Both child classes reuse common item data and behaviour from the parent class.

### 3. Polymorphism
- `LibraryService` stores both `Book` and `Magazine` objects in `ArrayList<LibraryItem>`.
- Both classes override `getItemType()` and `displayDetails()`.
- Calling `item.displayDetails()` uses the correct subclass implementation at runtime.

### 4. Abstraction
- `LibraryItem` is an abstract class.
- It defines common structure and requires subclasses to implement `getItemType()` and `displayDetails()`.

## Project structure
```text
src/
  main/Main.java
  model/LibraryItem.java
  model/Book.java
  model/Magazine.java
  model/Member.java
  service/LibraryService.java
  ui/LibraryManagementGUI.java
```

## Run in Eclipse
1. Extract the ZIP file.
2. Create a Java Project named `LibraryManagementSystem_OOP`.
3. Copy the `src` folder into the project.
4. Run `main.Main` as a Java Application.

## Sample records
The application starts with two books and one magazine.

## Note
This is an educational in-memory project. Records are reset when the application closes. It does not yet store member borrowing history or use a database.
