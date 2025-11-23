# 📚 Library Management Console App

A simple yet feature-rich console-based library management system built in Java. This application allows you to manage a library's book inventory with ease, including adding, viewing, searching, and purchasing books.

## ✨ Features

- **📖 Add Books**: Add new books to the library with ISBN, title, author, and quantity
- **👀 View All Books**: Display a complete list of all books in the library with their details
- **🗑️ Remove Books**: Remove books from the library by ISBN
- **🔍 Search Books**: Search for books by ISBN to view their details
- **🛒 Buy Books**: Purchase books from the library and track inventory

## 🏗️ Project Structure

```
LibraryManagement/
├── src/
│   ├── Book.java        # Book model class
│   ├── Library.java     # Library management class
│   └── Main.java        # Main application with CLI interface
└── README.md
```

## 📋 Class Overview

### **Book.java**
Represents a single book in the library with the following attributes:
- `title` - The book's title
- `author` - The book's author
- `isbn` - Unique identifier for the book
- `count` - Number of copies available

**Key Methods:**
- `getTitle()`, `getAuthor()`, `getIsbn()`, `getCount()` - Getter methods
- `reduceCount(int)` - Reduces available copies when a book is purchased
- `increaseCount(int)` - Increases available copies (useful for restocking)
- `displayInfo()` - Prints book details
- `toString()` - Returns string representation for debugging

**Validation:** Constructor validates that title, author, and ISBN are not empty, and count is non-negative.

### **Library.java**
Manages the collection of books and provides core operations:

**Key Methods:**
- `addBook(Book)` - Adds a new book (prevents duplicate ISBNs)
- `viewBooks()` - Displays all books in the library
- `removeBook(String isbn)` - Removes a book by ISBN
- `searchBook(String isbn)` - Searches for a book by ISBN
- `buyBook(String isbn, int count)` - Purchases copies of a book
- `findBook(String isbn)` - Helper method to locate books (private)

**Features:**
- Duplicate ISBN prevention
- Case-insensitive ISBN search
- Inventory tracking with availability checks
- Comprehensive error handling

### **Main.java**
Provides the command-line user interface and orchestrates the application flow.

**Key Methods:**
- `main(String[] args)` - Application entry point
- `displayMenu()` - Shows the main menu
- `processUserChoice()` - Handles user input and routes to appropriate actions
- `addBook()` - Prompts user for book details and adds to library
- `buyBook()` - Prompts user to purchase books

**Features:**
- Input validation with type checking
- Graceful error handling with try-catch blocks
- Proper resource management with try-finally
- User-friendly prompts and error messages
- Emoji indicators for visual feedback

## 🚀 Getting Started

### Prerequisites
- Java JDK 11 or higher
- A terminal or command prompt

### How to Run

1. **Navigate to the project directory:**
   ```bash
   cd LibraryManagement
   ```

2. **Compile the Java files:**
   ```bash
   javac src/*.java
   ```

3. **Run the application:**
   ```bash
   java -cp src Main
   ```

## 📖 Usage Guide

Once the application starts, you'll see the main menu with six options:

### Menu Options

**1. Add Book**
- Enter the book's ISBN (unique identifier)
- Enter the book's title
- Enter the author's name
- Enter the number of copies available
- The system validates all inputs and prevents duplicate ISBNs

**2. View All Books**
- Displays all books currently in the library
- Shows ISBN, title, author, and available copies
- Displays a message if the library is empty

**3. Remove Book**
- Enter the ISBN of the book to remove
- Removes the entire book entry (all copies) from the library
- Shows an error if the book is not found

**4. Search Book by ISBN**
- Enter the ISBN to search for
- Displays the book's details if found
- Shows an error message if not found
- Search is case-insensitive

**5. Buy Book**
- Enter the ISBN of the book you want to purchase
- Enter the number of copies you want
- The system checks inventory and updates stock
- Shows an error if insufficient stock is available

**6. Exit**
- Safely closes the application
- Properly releases all resources

## 🛡️ Error Handling

The application includes comprehensive error handling:

- **Invalid Input Validation**: Non-numeric inputs for required numbers are caught and handled gracefully
- **Empty Field Validation**: All text fields are validated to ensure they're not empty or blank
- **Inventory Validation**: Purchase attempts validate available stock
- **Duplicate Prevention**: Prevents adding books with duplicate ISBNs
- **Exception Handling**: General exception handling provides user-friendly error messages

## 💡 Example Workflow

```
1. Add a book:
   ISBN: 978-0-13-468599-1
   Title: Clean Code
   Author: Robert C. Martin
   Copies: 5

2. View all books to verify it was added

3. Search for the book by its ISBN

4. Purchase 2 copies of the book

5. View books again to see updated inventory

6. Exit the application
```

## 🎨 Features Highlight

✅ **Input Validation** - Comprehensive validation of all user inputs  
✅ **Duplicate Prevention** - Prevents duplicate ISBN entries  
✅ **Case-Insensitive Search** - Find books regardless of ISBN case  
✅ **Inventory Management** - Accurate stock tracking  
✅ **User-Friendly Messages** - Emoji indicators and clear feedback  
✅ **Proper Resource Management** - Ensures scanner is properly closed  
✅ **Exception Handling** - Graceful error messages  

## 🔄 Future Enhancements

Potential improvements for future versions:
- Persistent storage (save/load from files or database)
- Book categories/genres
- Author-based search
- Multiple library locations
- User authentication/roles
- Borrowing/returning system
- Fine calculation for overdue books
- GUI interface instead of console

## 📝 License

This project is open source and available for educational purposes.

## 👨‍💻 Author

Created as a learning project for object-oriented programming principles in Java.

---

**Enjoy managing your library! 📚**
