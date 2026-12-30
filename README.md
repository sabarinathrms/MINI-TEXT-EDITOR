# MINI-TEXT-EDITOR
A menu-driven Java text editor featuring text insertion, range-based deletion, undo operations, OOP concepts, collections, generics and custom exception handling.
# MINI-TEXT-EDITOR

## 📘 Project Overview

MINI-TEXT-EDITOR is a simple menu-driven text editing application developed using Java. It allows users to add text, delete characters between specified positions, and undo the most recent operation.

This project demonstrates the practical implementation of Object-Oriented Programming, Java Collections, Generics, and Exception Handling.

---

## 🎯 Objectives

- To develop a simple text editing application using Java.
- To implement the four pillars of OOP.
- To understand stack-based undo operations.
- To handle invalid user inputs using custom exceptions.
- To implement meaningful naming conventions.

---

## ⚙️ Features

- Add text dynamically.
- Delete characters between specified positions.
- Undo the most recent successful operation.
- Display updated text after every operation.
- Interactive menu-driven interface.
- Custom exception handling.

---

## 🛠️ Technologies Used

- **Language:** Java
- **IDE:** Visual Studio Code
- **Concepts:**
  - Encapsulation
  - Inheritance
  - Abstraction
  - Polymorphism
  - Collections Framework
  - Generics
  - Exception Handling
  - Stack (LIFO)

---

## 🧩 Class Structure

| Class / Interface | Responsibility |
|---|---|
| Editor | Defines editor operations |
| TextEditor | Manages text and undo history |
| InvalidTextException | Handles invalid operations |
| EditorApplication | Manages user input and menu |
| Main | Entry point of the application |

---

## 🧠 How It Works

- The user enters the initial text.
- The application displays Add, Delete, Undo and Exit options.
- Before every successful modification, the current text is stored in an ArrayDeque.
- The delete operation removes characters between the specified positions.
- The undo operation restores the most recently saved text.
- The menu repeats until the user selects Exit.

ArrayDeque is used because its LIFO behaviour makes it suitable for undo operations.

---

## 🚀 How to Run

**Step 1: Clone the repository**

`git clone https://github.com/sabarinathrms/MINI-TEXT-EDITOR.git`

**Step 2: Navigate to the project folder**

`cd MINI-TEXT-EDITOR`

**Step 3: Compile the program**

`javac Main.java`

**Step 4: Run the program**

`java Main`

---

## 🧪 Test Cases

| Operation | Input | Expected Output |
|---|---|---|
| Add | Hello World | Hello World |
| Delete | Position 4 to 9 | Helld |
| Undo | Select option 3 | Hello World |
| Invalid Add | Empty text | Empty text error |
| Invalid Delete | Position 5 to 50 | Invalid positions error |

---

## 📂 Project Structure

MINI-TEXT-EDITOR/

- Main.java
- README.md

---

## 🎓 Educational Use

This project is ideal for:

- Java programming practice.
- Object-Oriented Programming.
- Java Collections and Generics.
- College mini projects.
- Technical interview preparation.

---

## 📌 Future Enhancements

- Implement redo functionality.
- Add file saving and loading.
- Develop a graphical user interface.
- Implement search and replace operations.
- Improve input validation.

---

## 👤 Author

**Sabarinath S**

GitHub: https://github.com/sabarinathrms
