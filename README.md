# ☕ Java College Assignments & Practical Programs
### Learn Java • Understand OOP • Practice Programming

<p align="center">
  <img src="https://img.shields.io/badge/Language-Java-orange?style=for-the-badge&logo=openjdk&logoColor=white" />
  <img src="https://img.shields.io/badge/Focus-Core%20Java-blue?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Concepts-OOP%20%7C%20Generics%20%7C%20DSA-8B5CF6?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Type-College%20Assignments-16A34A?style=for-the-badge" />
</p>

<p align="center">
  <b>A Collection of Java College Assignments, Practical Programs & Object-Oriented Programming Concepts</b>
</p>

<p align="center">
  A beginner-friendly Java programming repository containing practical implementations of constructors, inheritance, abstraction, polymorphism, generics, stacks, matrix operations, string searching, and multithreading.
</p>

---

## 📌 Table of Contents

- [Project Overview](#-project-overview)
- [Repository Highlights](#-repository-highlights)
- [Programs Included](#-programs-included)
- [Detailed Program Explanation](#-detailed-program-explanation)
- [Java Concepts Covered](#-java-concepts-covered)
- [Repository Architecture](#-repository-architecture)
- [Program Execution Flow](#-program-execution-flow)
- [Project Structure](#-project-structure)
- [Technology Stack](#-technology-stack)
- [Prerequisites](#-prerequisites)
- [Installation & Setup](#-installation--setup)
- [How to Run the Programs](#-how-to-run-the-programs)
- [Sample Code Concepts](#-sample-code-concepts)
- [Learning Outcomes](#-learning-outcomes)
- [Future Improvements](#-future-improvements)
- [Author](#-author)

---

## 🌟 Project Overview

**Java College Assignments & Practical Programs** is a collection of Java programs created for academic learning, programming practice, and understanding fundamental Object-Oriented Programming concepts.

This repository brings together different Java practical implementations in one place, covering both basic programming techniques and important OOP concepts.

The programs demonstrate how Java can be used to:

- Create classes and objects.
- Implement different types of constructors.
- Perform method overloading.
- Apply inheritance and abstraction.
- Work with interfaces and generics.
- Implement stack data structures.
- Perform matrix multiplication.
- Search strings using linear search.
- Understand multithreading and synchronization.

The main purpose of this repository is to provide simple, readable, and practical Java examples that help students connect theoretical concepts with actual program implementation.

### 🎯 Core Learning Path

```text
       JAVA FUNDAMENTALS
              |
              v
       CLASSES & OBJECTS
              |
              v
       CONSTRUCTORS & METHODS
              |
              v
       OBJECT-ORIENTED PROGRAMMING
              |
              v
       INHERITANCE & ABSTRACTION
              |
              v
       GENERICS & DATA STRUCTURES
              |
              v
       MULTITHREADING
              |
              v
       PRACTICAL JAVA PROGRAMMING
```

---

## ✨ Repository Highlights

| Area | Description |
|---|---|
| ☕ Core Java | Practical Java programming examples. |
| 🧱 Constructors | No-argument, parameterized, and copy constructors. |
| 🔄 Polymorphism | Method overloading and runtime method implementation. |
| 🧬 Inheritance | Reusing and extending classes. |
| 🎭 Abstraction | Abstract classes and abstract methods. |
| 🔌 Interfaces | Interface implementation and generic interfaces. |
| 🧩 Generics | Reusable generic stack implementation. |
| 📚 Stack | Stack operations and browser history simulation. |
| 🔢 Matrix Operations | Matrix input, display, and multiplication. |
| 🔍 Searching | Case-insensitive linear string searching. |
| 🧵 Multithreading | Thread creation, execution, and synchronization. |

---

## 📚 Programs Included

The repository currently contains 10 Java source files.

| No. | Program File | Main Concept |
|---:|---|---|
| 01 | `Box.java` | Constructor Overloading & Copy Constructor |
| 02 | `GenericInterfaceDemo.java` | Generic Interface & Generic Stack |
| 03 | `GenericStackDemo.java` | Generic Stack Implementation |
| 04 | `Main.java` | Multithreading & Synchronization |
| 05 | `MatrixMultiplication.java` | Two-Dimensional Arrays & Matrix Multiplication |
| 06 | `Shape.java` | Method Overloading |
| 07 | `ShapeDemo.java` | Abstraction, Inheritance & Polymorphism |
| 08 | `StackDemo.java` | Stack Data Structure & Browser History |
| 09 | `StringSearch.java` | Linear Search in String Arrays |
| 10 | `TestBottle.java` | Classes, Objects & Real-World Calculations |

---

## 🔍 Detailed Program Explanation

This section explains what each Java file does, which concepts it demonstrates, and why it is useful.

### 01. Box.java — Constructor Overloading

**Concepts:**
- Classes and Objects
- Instance Variables
- Constructor Overloading
- Copy Constructor

This program demonstrates how a single class can have multiple constructors with different parameter lists.

The `Box` class contains three dimensions:

- Length
- Breadth
- Height

It implements four constructor variations:

| Constructor | Purpose |
|---|---|
| `Box()` | Initializes all dimensions to zero. |
| `Box(double side)` | Initializes all dimensions with one value. |
| `Box(double l, double b, double h)` | Initializes all three dimensions separately. |
| `Box(Box obj)` | Creates a new object by copying another object's dimensions. |

**What you learn:** How Java selects a constructor based on the arguments passed during object creation.

---

### 02. GenericInterfaceDemo.java — Generic Interface & Stack

**Concepts:**
- Java Interfaces
- Generics
- Generic Classes
- Interface Implementation
- Stack Operations

This program demonstrates how a generic interface can define a common structure for different data types.

The `Stack<T>` interface defines three operations:

- `push(T item)`
- `pop()`
- `display()`

The `GenericStack<T>` class implements this interface using an array.

**Important functionality:**

- Push elements into the stack.
- Pop elements from the stack.
- Display stack elements.
- Detect stack overflow.
- Detect stack underflow.

The program demonstrates the same stack implementation with both Integer and String data types.

**What you learn:** How generics make Java code reusable and type-specific without creating separate implementations for each data type.

---

### 03. GenericStackDemo.java — Generic Stack Implementation

**Concepts:**
- Stack Data Structure
- Generic Programming
- Interface Implementation
- Array-Based Stack

This program implements a generic stack using an array.

The stack follows the **LIFO (Last In, First Out)** principle.

The main operations include:

| Operation | Description |
|---|---|
| `push()` | Adds an element to the top. |
| `pop()` | Removes and returns the top element. |
| `peek()` | Returns the top element without removing it. |
| `isEmpty()` | Checks whether the stack is empty. |
| `display()` | Displays the stack elements. |

The implementation also checks stack overflow and underflow conditions.

**What you learn:** How stack operations work and how generic programming can be combined with interfaces.

---

### 04. Main.java — Multithreading & Synchronization

**Concepts:**
- Java Threads
- Runnable Interface
- Thread Creation
- `start()`
- `join()`
- `Thread.sleep()`
- Synchronization

This program demonstrates the difference between normal method execution across multiple threads and synchronized method execution.

It contains a `Print` class with two methods:

| Method | Purpose |
|---|---|
| `display()` | Executes without synchronization. |
| `synchronizedDisplay()` | Uses the synchronized keyword to control access to the shared object. |

The `A` class implements the `Runnable` interface and executes the appropriate method depending on the synchronization setting.

The main method creates multiple threads and compares their execution.

**Execution stages:**

1. Create a shared `Print` object.
2. Create three threads without synchronization.
3. Start the threads.
4. Use `join()` to wait for their completion.
5. Create threads using the synchronized method.
6. Observe the difference in execution order.

**What you learn:** How multiple threads execute concurrently and how synchronization helps prevent simultaneous access to a shared object's synchronized method.

---

### 05. MatrixMultiplication.java — Matrix Multiplication

**Concepts:**
- Two-Dimensional Arrays
- Scanner Input
- Nested Loops
- Classes and Objects
- Matrix Operations

This program performs matrix multiplication using Java two-dimensional arrays.

The `Matrix` class contains:

- Row and column dimensions.
- A two-dimensional integer array.
- Methods for accepting matrix elements.
- A method for displaying the matrix.
- A method for multiplying two matrices.

**Matrix Multiplication Condition**

Two matrices can be multiplied only when:

\[
\text{Columns of A} = \text{Rows of B}
\]

If matrix A has dimensions \(m \times n\) and matrix B has dimensions \(n \times p\), the resulting matrix has dimensions:

\[
m \times p
\]

**Multiplication Formula**

\[
C[i][j] = \sum_{k=0}^{n-1} A[i][k] \times B[k][j]
\]

**What you learn:** How nested loops are used to perform mathematical operations on two-dimensional arrays.

---

### 06. Shape.java — Method Overloading

**Concepts:**
- Method Overloading
- Compile-Time Polymorphism
- Different Parameter Lists
- Classes and Methods

This program demonstrates method overloading through a `Shape` class.

The class contains multiple methods named `area()` with different parameter lists.

The methods calculate:

- Area of a square.
- Area of a rectangle.
- Area of a triangle.

| Method | Calculation |
|---|---|
| `area(double side)` | Square area = side × side |
| `area(double length, double breadth)` | Rectangle area = length × breadth |
| `area(double base, double height, int type)` | Triangle area = ½ × base × height |

**What you learn:** How Java supports multiple methods with the same name but different parameter lists.

---

### 07. ShapeDemo.java — Abstraction, Inheritance & Polymorphism

**Concepts:**
- Abstract Classes
- Abstract Methods
- Inheritance
- Method Overriding
- Polymorphism
- Constructor Usage
- Coordinate Geometry

This program demonstrates object-oriented programming through geometric shapes.

It contains:

**Point Class**

Represents a two-dimensional point using X and Y coordinates.

It also provides a method to calculate the distance between two points.

**Abstract Shape Class**

Defines an abstract `area()` method that must be implemented by subclasses.

**Circle Class**

- Extends the `Shape` class.
- Uses two points to determine the radius.
- Calculates the area of a circle.

\[
A = \pi r^2
\]

**Rectangle Class**

- Extends the `Shape` class.
- Uses two coordinate points.
- Calculates length and breadth.
- Computes the rectangle's area.

\[
A = l \times b
\]

**Triangle Class**

- Extends the `Shape` class.
- Uses three coordinate points.
- Calculates the three side lengths.
- Uses Heron's formula to calculate the area.

\[
A = \sqrt{s(s-a)(s-b)(s-c)}
\]

Where:

\[
s = \frac{a+b+c}{2}
\]

**What you learn:** How abstract classes establish a common structure and how different subclasses provide their own implementations of the same abstract method.

---

### 08. StackDemo.java — Browser History Using Stack

**Concepts:**
- Stack Data Structure
- LIFO Principle
- Interface Implementation
- Dynamic Array
- Menu-Driven Programming

This program implements a simple browser history simulation using a stack.

The `StringStack` class maintains website history using a String array.

The `StackGrow` class provides a method to increase the array capacity when required.

**Main Operations**

| Option | Operation | Function |
|---|---|---|
| 1 | Visit Website | Adds a website to the history stack. |
| 2 | Back | Removes the current website and returns to the previous one. |
| 3 | Current Website | Displays the current website. |
| 4 | Display History | Displays browsing history. |
| 5 | Exit | Terminates the program. |

**How Browser History Works**

```text
Visit Website A
       |
       v
Visit Website B
       |
       v
Visit Website C
       |
       v
Current: Website C
       |
       v
Click Back
       |
       v
Current: Website B
```

The implementation follows the Last In, First Out principle.

**What you learn:** How a stack can be applied to a real-world use case such as browser navigation history.

---

### 09. StringSearch.java — Linear Search in String Array

**Concepts:**
- String Arrays
- Linear Search
- Scanner Input
- String Comparison
- Case-Insensitive Searching

This program searches for a specific string inside an array of strings.

The `StringArray` class provides methods for:

- Setting array length.
- Accepting strings from the user.
- Searching for a particular string.

The search operation compares the target string with each array element using:

```java
equalsIgnoreCase()
```

This allows case-insensitive comparison.

For example:

```text
Stored String: Java
Search String: java

Result: String found
```

**Time Complexity**

For an array containing \(n\) strings:

- Best Case: \(O(1)\)
- Average Case: \(O(n)\)
- Worst Case: \(O(n)\)

**What you learn:** How linear search works and how Java handles case-insensitive String comparisons.

---

### 10. TestBottle.java — Bottle Capacity & Weight Classification

**Concepts:**
- Classes and Objects
- Constructors
- Instance Variables
- Conditional Statements
- Mathematical Calculations
- Methods

This program models a bottle using its physical properties.

The `Bottle` class stores:

- Length
- Width
- Height
- Shape
- Material
- Colour

It calculates bottle capacity depending on the selected shape.

**Capacity Calculation**

For cylindrical bottles:

\[
V = \pi r^2 h
\]

For other shapes handled by the program:

\[
V = l \times w \times h
\]

The program also estimates weight using material-based density values.

| Material | Density Used |
|---|---:|
| Plastic | 0.95 |
| Glass | 2.5 |
| Steel | 8.0 |
| Other | 1.0 |

The estimated weight is then classified into three categories:

- Light
- Medium
- Heavy

**What you learn:** How Java classes can represent real-world objects and perform calculations based on their properties.

---

## 🧠 Java Concepts Covered

The repository covers several important Java programming concepts.

### 1. Object-Oriented Programming

| Concept | Related File |
|---|---|
| Classes & Objects | `Box.java`, `TestBottle.java` |
| Constructor Overloading | `Box.java` |
| Copy Constructor | `Box.java` |
| Method Overloading | `Shape.java` |
| Abstraction | `ShapeDemo.java` |
| Inheritance | `ShapeDemo.java` |
| Method Overriding | `ShapeDemo.java` |
| Polymorphism | `ShapeDemo.java` |

### 2. Data Structures & Algorithms

| Concept | Related File |
|---|---|
| Stack | `StackDemo.java` |
| Generic Stack | `GenericStackDemo.java` |
| Generic Interface | `GenericInterfaceDemo.java` |
| Dynamic Array Growth | `StackDemo.java` |
| Linear Search | `StringSearch.java` |
| Matrix Multiplication | `MatrixMultiplication.java` |

### 3. Multithreading

| Concept | Related File |
|---|---|
| Runnable Interface | `Main.java` |
| Thread Creation | `Main.java` |
| Thread Execution | `Main.java` |
| `sleep()` | `Main.java` |
| `join()` | `Main.java` |
| Synchronized Method | `Main.java` |

---

## 🏗️ Repository Architecture

The repository is organized as a collection of independent Java programs.

Each `.java` file focuses on a particular programming concept or practical problem.

### High-Level Architecture

```mermaid
flowchart TD
    A(["☕ JAVA ASSIGNMENT REPOSITORY"])

    A --> B["🧱 OOP PROGRAMS"]
    A --> C["📚 DATA STRUCTURES"]
    A --> D["🧵 MULTITHREADING"]
    A --> E["🔢 COMPUTATIONAL PROGRAMS"]

    B --> B1["Box.java"]
    B --> B2["Shape.java"]
    B --> B3["ShapeDemo.java"]
    B --> B4["TestBottle.java"]

    C --> C1["StackDemo.java"]
    C --> C2["GenericStackDemo.java"]
    C --> C3["GenericInterfaceDemo.java"]
    C --> C4["StringSearch.java"]

    D --> D1["Main.java"]

    E --> E1["MatrixMultiplication.java"]

    classDef root fill:#312E81,stroke:#A78BFA,color:#FFFFFF,stroke-width:3px
    classDef oop fill:#164E63,stroke:#22D3EE,color:#FFFFFF,stroke-width:2px
    classDef ds fill:#14532D,stroke:#4ADE80,color:#FFFFFF,stroke-width:2px
    classDef thread fill:#7C2D12,stroke:#FB923C,color:#FFFFFF,stroke-width:2px
    classDef math fill:#581C87,stroke:#C084FC,color:#FFFFFF,stroke-width:2px
    classDef file fill:#1F2937,stroke:#94A3B8,color:#FFFFFF

    class A root
    class B,B1,B2,B3,B4 oop
    class C,C1,C2,C3,C4 ds
    class D,D1 thread
    class E,E1 math
```

### Program Organization

Each source file contains its own implementation and entry-point class where applicable.

The programs are designed to be compiled and executed independently rather than as one combined application.

---

## 🔄 Program Execution Flow

Each Java assignment follows the standard Java execution lifecycle.

```mermaid
flowchart TD
    A(["👨‍💻 User Selects Program"])
    A --> B["📄 Open Java Source File"]
    B --> C["⚙️ Compile Using javac"]
    C --> D{"Compilation Successful?"}

    D -->|No| E["❌ Fix Compilation Errors"]
    E --> C

    D -->|Yes| F["🚀 Execute Using java"]
    F --> G["⌨️ Accept User Input"]
    G --> H["🧮 Execute Program Logic"]
    H --> I["📤 Display Output"]
    I --> J(["✅ Program Completed"])

    classDef start fill:#164E63,stroke:#22D3EE,color:#FFFFFF,stroke-width:2px
    classDef process fill:#1E3A8A,stroke:#60A5FA,color:#FFFFFF
    classDef decision fill:#713F12,stroke:#FACC15,color:#FFFFFF,stroke-width:2px
    classDef error fill:#7F1D1D,stroke:#F87171,color:#FFFFFF
    classDef success fill:#14532D,stroke:#4ADE80,color:#FFFFFF,stroke-width:2px

    class A,J start
    class B,C,F,G,H,I process
    class D decision
    class E error
```

---

## 📂 Project Structure

```text
java-clg-assignment-actuall-/
│
├── 📄 Box.java
│   └── Constructor overloading and copy constructor
│
├── 📄 GenericInterfaceDemo.java
│   └── Generic interface and generic stack
│
├── 📄 GenericStackDemo.java
│   └── Generic stack implementation
│
├── 📄 Main.java
│   └── Multithreading and synchronization
│
├── 📄 MatrixMultiplication.java
│   └── Matrix multiplication using 2D arrays
│
├── 📄 Shape.java
│   └── Method overloading
│
├── 📄 ShapeDemo.java
│   └── Abstract class, inheritance and polymorphism
│
├── 📄 StackDemo.java
│   └── Stack-based browser history
│
├── 📄 StringSearch.java
│   └── Linear search in string arrays
│
├── 📄 TestBottle.java
│   └── Bottle capacity and weight calculations
│
└── 📄 README.md
    └── Project documentation
```

---

## 💻 Technology Stack

### Programming Language

**Java**

Used to implement all the practical programs and demonstrate object-oriented programming concepts.

### Development Tools

| Tool | Purpose |
|---|---|
| Java JDK | Compiling and executing Java programs. |
| `javac` | Java source code compiler. |
| JVM | Executes compiled Java bytecode. |
| Visual Studio Code | Source code editing. |
| Git | Version control. |
| GitHub | Repository hosting and code management. |

### Technology Badges

<p align="center">
  <img src="https://skillicons.dev/icons?i=java,vscode,git,github" />
</p>

---

## ⚙️ Prerequisites

Before running the programs, make sure you have:

- Java Development Kit (JDK) installed.
- A working Java compiler.
- Visual Studio Code or another Java-supported IDE.
- Basic knowledge of Java syntax.
- Command Prompt or PowerShell terminal.

Verify Java installation:

```bash
java -version
```

Verify Java compiler:

```bash
javac -version
```

---

## 🚀 Installation & Setup

### Step 1: Clone the Repository

```bash
git clone https://github.com/Sanhita2006/java-clg-assignment-actuall-.git
```

### Step 2: Navigate to the Repository

```bash
cd java-clg-assignment-actuall-
```

### Step 3: Open the Project

```bash
code .
```

You can now explore all the Java source files.

---

## ▶️ How to Run the Programs

Each Java file can be compiled and executed separately.

### Example 1: Run Box.java

```bash
javac Box.java
java Box
```

### Example 2: Run MatrixMultiplication.java

```bash
javac MatrixMultiplication.java
java MatrixMultiplication
```

### Example 3: Run Shape.java

```bash
javac Shape.java
java Shape
```

### Example 4: Run ShapeDemo.java

```bash
javac ShapeDemo.java
java ShapeDemo
```

### Example 5: Run StackDemo.java

```bash
javac StackDemo.java
java StackDemo
```

### Example 6: Run StringSearch.java

```bash
javac StringSearch.java
java StringSearch
```

### Example 7: Run TestBottle.java

```bash
javac TestBottle.java
java TestBottle
```

### Example 8: Run GenericStackDemo.java

```bash
javac GenericStackDemo.java
java GenericStackDemo
```

### Example 9: Run GenericInterfaceDemo.java

```bash
javac GenericInterfaceDemo.java
java GenericInterfaceDemo
```

### Example 10: Run Main.java

```bash
javac Main.java
java Main
```

**Important:** Compile and execute each program from the directory containing its source file. Some programs accept keyboard input, so enter the requested values in the terminal.

---

## 💡 Sample Code Concepts

### 1. Constructor Overloading

```java
class Box {

    double length, breadth, height;

    Box() {
        length = breadth = height = 0;
    }

    Box(double side) {
        length = breadth = height = side;
    }

    Box(double l, double b, double h) {
        length = l;
        breadth = b;
        height = h;
    }
}
```

**Concept:** Multiple constructors can be defined within the same class using different parameter lists.

### 2. Method Overloading

```java
class Calculator {

    int add(int a, int b) {
        return a + b;
    }

    double add(double a, double b) {
        return a + b;
    }
}
```

**Concept:** The compiler selects the appropriate method based on the arguments.

### 3. Generic Programming

```java
class Box<T> {

    T value;

    void set(T value) {
        this.value = value;
    }

    T get() {
        return value;
    }
}
```

**Concept:** Generics allow classes and methods to work with different data types while maintaining type safety.

---

## 🎓 Learning Outcomes

By exploring the programs in this repository, students can develop an understanding of:

- Java syntax and program structure.
- Classes, objects, and constructors.
- Constructor and method overloading.
- Object-oriented programming principles.
- Abstract classes and interfaces.
- Inheritance and polymorphism.
- Generic classes and interfaces.
- Stack implementation and operations.
- Array-based searching.
- Two-dimensional array operations.
- Matrix multiplication.
- Thread creation and synchronization.
- Real-world problem-solving using Java.

### Why This Repository Is Useful

This repository can serve as a practical reference for students who want to:

- Revise Java programming concepts.
- Understand OOP implementations.
- Practice college assignments.
- Prepare for programming practical examinations.
- Explore basic data structures using Java.
- Understand how theoretical concepts work in actual code.

---

## 🔮 Future Improvements

The repository can be extended with additional Java practical programs and advanced concepts.

| Planned Enhancement | Description |
|---|---|
| 📚 More OOP Examples | Add encapsulation and additional inheritance examples. |
| 🔄 Exception Handling | Add try-catch and custom exception programs. |
| 📂 File Handling | Demonstrate reading and writing files. |
| 🧵 Advanced Multithreading | Explore thread priorities and thread communication. |
| 🧩 Collections Framework | Add ArrayList, LinkedList, HashMap, and HashSet examples. |
| 🔍 More Searching Algorithms | Add binary search and other searching techniques. |
| 📊 Sorting Algorithms | Add bubble, selection, insertion, and merge sort. |
| 📝 Documentation | Add individual explanations and sample outputs for each program. |

---

## 👩‍💻 Author

**Sanhita Bhattacharjee**

<p align="left">
  <a href="https://github.com/Sanhita2006">
    <img src="https://img.shields.io/badge/GitHub-Sanhita2006-181717?style=for-the-badge&logo=github" />
  </a>
</p>

**Repository:**  
https://github.com/Sanhita2006/java-clg-assignment-actuall-

---

## ⭐ Support

If you find this repository useful for learning Java programming and practicing college assignments, consider giving it a ⭐ on GitHub.

<p align="center">
  <b>☕ Learn Java. Practice OOP. Build Strong Programming Fundamentals.</b>
</p>

<p align="center">
  <i>Created for learning, practicing, and improving Java programming skills.</i>
</p>
