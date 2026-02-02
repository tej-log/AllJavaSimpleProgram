package com.nt.tj;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

class A {
	//public static void main(String args[]) {
		private String name;
		/*
		 keyword 
		 =======
		 keyword are reserved word in c++ that have predifine meaning.
		 these words are part of the langunge and syntax and can not be used 
		 as names for variable,funcaton,or any other idetifires
		 
		 in c++ has around 93 keyword as of the lates staraed 23 including never once constexpr,decltype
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
| `mutable`      | Allows modification in `const` objects |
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
| `and_eq`, `or_eq`, `not_eq`, `xor_eq` | Bitwise assignment operators |
| `compl`         | Bitwise complement |

---

This full list is also available on [GeeksforGeeks – C++ Keywords](https://www.geeksforgeeks.org/cpp/cpp-keywords/).

Let me know if you'd like this turned into a bilingual handout, formatted for WhatsApp outreach, or styled as a poster. Ready for your next topic!

		 identired
		 ========are the names  you assigne to element in a program - such as variable,
		 funcation,arrays,classes etc.
		 they are user define and must follo specific rule.
		 
		 must be begin with a latter(A-Z or a-z)or and undescore
		 =Can contain latter,digit(0=9) and undescore
		 cannot be keyword
		 are case -sensitive(Age  and age) are differnt
		 
		 */
		private int age;
		
		//public gettera and setter method
		public String getname() {
		return name;
		}
		public void setname(String newname) {
			name =newname;
			
		
		}
		public int age()		{
			return age;
		}
		public void setage(int newage) {
			if(newage>18) {
				age =newage;
			}
		}
}