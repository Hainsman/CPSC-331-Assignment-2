# Data Structures Algorithms in Java

## Overview
This project contains two Java implementations developed for **CPSC 331: Data Structures, Algorithms, and Their Analysis** at the **University of Calgary**.  
The code demonstrates practical applications of **stacks, queues, sorting algorithms, and expression parsing/evaluation**.

The focus of this project is on **core data-structure manipulation without relying on built-in shortcuts**, emphasizing algorithmic thinking and time-complexity analysis.

---

## Projects Included

### 1. Stack to Queue to Stack Sorting
**File:** `Stack_To_Queue_To_Stack.java`  

This program demonstrates how to sort a stack using a queue as an intermediate data structure.

#### Key Features
- Generates a stack of random integers
- Transfers elements from **stack → queue** following FIFO rules
- Sorts the queue using **Insertion Sort**
- Rebuilds a **sorted stack** with smallest elements at the bottom
- Avoids built-in sorting utilities

#### Concepts Used
- Stack (LIFO)
- Queue (FIFO)
- Insertion Sort
- Algorithm decomposition
- Time complexity analysis (worst-case **O(n²)**)

---

### 2. Modified Shunting Yard Algorithm & Postfix Evaluation
**File:** `Modified_ShuntingYard_Evaluation.java`  

This program implements a **Modified Shunting Yard Algorithm** to convert infix expressions into postfix notation and then evaluates the result.

#### Key Features
- Converts infix expressions (e.g., `3*2^4-7`) to postfix form
- Evaluates postfix expressions using a stack
- Supports operator precedence and associativity
- Performs expression evaluation without external parsing libraries

#### Concepts Used
- Stack-based parsing
- Expression evaluation
- Operator precedence handling
- Algorithmic correctness and efficiency
- Time complexity analysis (overall **O(n)**)

---

## Technologies Used
- **Language:** Java  
- **Data Structures:** Stack, Queue, Array  
- **Algorithms:** Insertion Sort, Shunting Yard Algorithm  
- **Paradigms:** Procedural Programming, Algorithm Analysis  

---

## File Structure
```
.
├── Stack_To_Queue_To_Stack.java
├── Modified_ShuntingYard_Evaluation.java
└── README.md
```

---

## How to Run
1. Ensure Java is installed (`javac` and `java` available)
2. Compile the programs:
   ```
   javac Stack_To_Queue_To_Stack.java
   javac Modified_ShuntingYard_Evaluation.java
   ```
3. Run:
   ```
   java Stack_To_Queue_To_Stack
   java Modified_ShuntingYard_Evaluation
   ```

---

## Academic Context
- **Course:** CPSC 331 – Data Structures, Algorithms, and Their Analysis  
- **Topics Covered:**
  - Stack and Queue ADTs
  - Sorting Algorithms
  - Expression Parsing
  - Time Complexity Analysis  

All implementations follow course guidelines and avoid prohibited libraries.

---

## Skills Demonstrated
- Data-structure implementation from first principles
- Algorithm design and analysis
- Stack-based parsing techniques
- Clean, modular Java programming
- Clear documentation and complexity reasoning

---

## Author
**Hyunmin Kim**  
University of Calgary – B.Sc. Computer Science  

GitHub: https://github.com/Hainsman  
LinkedIn: https://linkedin.com/in/
