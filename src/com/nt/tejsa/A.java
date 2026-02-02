package com.nt.tejsa;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class A{
	/*
	1)Keyword in c++
	Def:Keywrod is a reserved word that have predifine meaning in the c++ langunge
	they have part of the syntax and cannot be used as names for variable ,funcation
	 or idetifires.
	 
	 int ,float,char,boolean,string,:data types
	 if ,else ,for ,,while( control flow)
	  retrun ,break,continue(funcation and  loop control)
	  class public private protectd(object oriented programming
	  new delete dyanmaic memory
	  
	  Absolutely, Tejas! Here's the **English version** of your detailed breakdown of **C++23 keywords and their meanings**, organized by category—ideal for course notes, cheat sheets, or outreach materials:

---

## 📘 **All Keywords in C++23 with Their Meanings**

---

### 🔹 **Data Types and Storage Keywords**

| Keyword         | Meaning |
|----------------|---------|
| `int`, `float`, `double`, `char`, `bool` | Basic data types |
| `void`         | Represents no value |
| `short`, `long`, `signed`, `unsigned` | Type modifiers |
| `wchar_t`, `char8_t`, `char16_t`, `char32_t` | Unicode character types |
| `auto`         | Automatically deduces data type |
| `const`        | Declares a constant value |
| `volatile`     | Value may change unexpectedly |
| `mutable`      | Allows modification in ` llopconst` objects |
| `static`       | Preserves value across function calls |
| `extern`       | Refers to external variables |
| `register`     | Suggests storing in CPU register |
| `thread_local` | Creates thread-specific variables |

---

### 🔹 **Control Flow and Decision-Making Keywords**

| Keyword         | Meaning |
|----------------|---------|
| `if`, `else`   | Conditional branching |
| `switch`, `case`, `default` | Multi-way branching |
| `for`, `while`, `do` | Looping constructs |
| `break`, `continue` | Loop control |
| `goto`         | Jumps to a labeled statement |
| `return`       | Exits a function and returns a value |

---

### 🔹 **Object-Oriented Programming Keywords**

| Keyword         | Meaning |
|----------------|---------|
| `class`, `struct`, `union`, `enum` | User-defined types |
| `public`, `private`, `protected` | Access specifiers |
| `virtual`, `override`, `final` | Polymorphism control |
| `this`          | Refers to current object |
| `friend`        | Grants access to another class |

---

### 🔹 **Casting and Templates Keywords**

| Keyword             | Meaning |
|--------------------|---------|
| `static_cast`, `dynamic_cast`, `reinterpret_cast`, `const_cast` | Type conversions |
| `template`, `typename` | Generic programming |
| `typeid`, `decltype` | Type inspection |

---

### 🔹 **Exception Handling Keywords**

| Keyword         | Meaning |
|----------------|---------|
| `try`, `catch`, `throw` | Exception handling |
| `noexcept`      | Declares functions that don’t throw exceptions |

---

### 🔹 **New in C++20 and C++23**

| Keyword         | Meaning |
|----------------|---------|
| `concept`, `requires` | Template constraints |
| `consteval`, `constinit`, `constexpr` | Compile-time evaluation |
| `co_await`, `co_return`, `co_yield` | Coroutines |
| `alignas`, `alignof` | Memory alignment |
| `import`, `module`, `export` | Module system |
| `static_assert` | Compile-time assertions |
| `nullptr`       | Null pointer |
| `true`, `false` | Boolean values |
| `new`, `delete` | Dynamic memory allocation |
| `using`         | Namespace or type alias |
| `namespace`     | Code organization |
| `operator`      | Operator overloading |
| `sizeof`        | Memory size of a type |

---

### 🔹 **Bitwise and Logical Operator Keywords**

| Keyword         | Meaning |
|----------------|---------|
| `and`, `or`, `not`, `xor` | Logical operators |
| `and_eq`, `or_eq`, `not_eq`, `xo r_eq` | Bitwise assignment operators |
| `compl`         | Bitwise complement |

---

This full list is also available on [GeeksforGeeks – C++ Keywords](https://www.geeksforgeeks.org/cpp/cpp-keywords/).

Let me know if you'd like this turned into a bilingual handout, formatted for WhatsApp outreach, or styled as a poster. Ready for your next topic!

	  
	  
	  identifirs:are the name of the assing to variable,funcation,class arrays etc.
	  ========
	  they help to  refer to enties inssinatil your code.
	  
	  Rules:of nameing idetifires:
	  
	  1)Must begin with a letter(A-Z or a-z) or undersource _
	  2)can contain latter,digit(0-9)and _undersocer
	  3)can not be keyword
	  4)Are case sensetive(Age and age are diffrent)
	  
	  Absolutely, Tejas! Here's a clear and structured explanation of **C++ data types** and **type qualifiers**, perfect for course notes, cheat sheets, or bilingual outreach.

---

## 📘 **C++ Data Types**

Data types define the kind of value a variable can hold and how much memory it occupies.

### 🔹 **1. Built-in (Primitive) Data Types**

| Type     | Description                         | Example               |
|----------|-------------------------------------|-----------------------|
| `int`    | Whole numbers                       | `int age = 25;`       |
| `float`  | Decimal numbers (single precision)  | `float pi = 3.14;`    |
| `double` | Decimal numbers (double precision)  | `double rate = 7.5;`  |
| `char`   | Single character                    | `char grade = 'A';`   |
| `bool`   | Logical true/false                  | `bool isPassed = true;` |
| `void`   | No value (used in functions)        | `void show();`        |

---

### 🔹 **2. Derived Data Types**

| Type      | Description                         | Example                        |
|-----------|-------------------------------------|--------------------------------|
| `array`   | Collection of elements of same type | `int marks[5];`                |
| `pointer` | Stores memory address               | `int* ptr = &age;`             |
| `function`| Block of reusable code              | `int sum(int a, int b);`       |

---

### 🔹 **3. User-Defined Data Types**

| Type      | Description                         | Example                        |
|-----------|-------------------------------------|--------------------------------|
| `struct`  | Group of variables under one name   | `struct Student { int id; };` |
| `class`   | Blueprint for objects (OOP)         | `class Car { ... };`           |
| `union`   | Shared memory among members         | `union Data { int i; float f; };` |
| `enum`    | Named constants                     | `enum Color { RED, GREEN };`   |

---

## 🧩 **C++ Type Qualifiers**

Type qualifiers modify the behavior of data types, adding constraints or flexibility.

### 🔸 `const`
- Declares a variable whose value **cannot be changed** after initialization.
- Helps prevent accidental modification and allows compiler optimization.

```cpp
const int maxMarks = 100;
```

### 🔸 `volatile`
- Tells the compiler that a variable's value **may change unexpectedly**, such as through hardware or multi-threading.
- Prevents compiler from optimizing access to that variable.

```cpp
volatile int sensorValue;
```

### 🔸 `mutable`
- Allows a class member to be modified even if the object is declared `const`.
- Useful for caching or internal state tracking.

```cpp
class Student {
    mutable int accessCount;
};
```

---

### 🧪 Mini Example Using Data Types & Qualifiers

```cpp
#include <iostream>
using namespace std;

int main() {
    const float PI = 3.14159;
    int radius = 5;
    float area = PI * radius * radius;

    cout << "Area of circle: " << area << endl;
    return 0;
}
```

🖨️ **Output:**
```
Area of circle: 78.5397
```

---

Let me know if you'd like this in Hindi, Marathi, or formatted for a poster or WhatsApp outreach. I can also help you build a bilingual cheat sheet for your students!

	  Variable;
	  =======
	  A variable is a memory location used to stored data.you must be deaclred a
	  variable with specfires data types before using it
	  syntax:type variablename =value
	  
	  int age =25;
	2)identifires in c++
	3)VAriable in c++
	
	*/