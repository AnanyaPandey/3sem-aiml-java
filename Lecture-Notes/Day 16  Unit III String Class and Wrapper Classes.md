# Unit III: String Class and Wrapper Classes

These notes are in simple English. Each topic starts with a real-life example, then the "why", then the "how" with code. All The Best. 

------

# PART 1: STRING CLASS

## 1.1 What is a String?

A String is **text**: a name, a city, a sentence, a password.

Think of beads on a thread. Each bead is one character, and the whole thread is the String.

```java
String name = "Ananya";
String city = "Jagdalpur";
```

- A String is placed inside **double quotes** `" "`.
- A single character uses **single quotes** `' '` and is the type `char`. Example: `'A'`.
- `"A"` is a String. `'A'` is a char. They are not the same.

## 1.2 Why is String a class and not a simple type like int?

Text needs many actions: find its length, change to capital letters, check if a word is inside, cut a part. A class can carry such actions (methods). A simple type like `int` cannot.

So `String` is a class from `java.lang`. We do not need to import it.

## 1.3 Two ways to create a String

```java
String a = "Hello";                 // 1. String literal (most common)
String b = new String("Hello");     // 2. Using new
```

There is a difference between the two. It is explained in section 1.5 (String pool).

## 1.4 The most important idea: Strings are IMMUTABLE

**Immutable** means: once a String is created, it can never be changed.

**Analogy: a printed wedding card.** After printing, you cannot change the name on it. If the name must change, you print a new card. The old card stays as it was.

```java
String s = "Hello";
s.toUpperCase();                 // makes a NEW String "HELLO", but we did not keep it
System.out.println(s);           // Hello   (s is NOT changed)

s = s.toUpperCase();             // now s points to the new String
System.out.println(s);           // HELLO
```

**Very common mistake:** students think `s.toUpperCase()` changes `s`. It does not. It returns a new String. We must store it.

### Why did Java make String immutable?

1. **Safety:** many parts of a program can share one String, and nobody can spoil it for others.
2. **Security:** things like file names, user names and passwords should not change secretly.
3. **Speed:** Java can reuse the same String again and again (see String pool).

## 1.5 String pool (the shared stock room)

**Analogy:** a shop has a stock room. If you ask for an item already in stock, the shopkeeper gives you the same item. He does not make a new one.

Java keeps a special memory area called the **String pool**.

```java
String a = "Hello";
String b = "Hello";
```

Both `a` and `b` point to the **same** `"Hello"` in the pool. Only one "Hello" exists.

```java
String c = new String("Hello");
```

`new` always makes a **new, separate** object, outside the pool.

```
 a ----\
        >----> "Hello"   (in String pool)
 b ----/

 c --------> "Hello"     (separate object, made by new)
```

## 1.6 == versus equals() (the biggest trap)

**Analogy: identical twins.** Two twins look exactly the same, but they are two different persons.

- `==` asks: "Is it the **same object** (the same person)?"
- `equals()` asks: "Is the **content** the same (do they look the same)?"

```java
String a = "Hello";
String b = "Hello";
String c = new String("Hello");

System.out.println(a == b);        // true   (same object from pool)
System.out.println(a == c);        // false  (different objects)
System.out.println(a.equals(c));   // true   (same text)
```

**Golden rule: to compare text, always use `equals()`. Never use `==` for Strings.**

Other comparison methods:

| Method                | Use                                                         |
| --------------------- | ----------------------------------------------------------- |
| `equals(x)`           | Same text? (capital and small letters matter)               |
| `equalsIgnoreCase(x)` | Same text, ignoring capital/small                           |
| `compareTo(x)`        | Dictionary order. Returns negative, zero or positive number |

```java
"Java".equals("java");              // false
"Java".equalsIgnoreCase("java");    // true
"apple".compareTo("banana");        // negative (apple comes before banana)
"apple".compareTo("apple");         // 0
"banana".compareTo("apple");        // positive
```

## 1.7 Common String methods

Position counting starts from **0** (like in arrays).

```java
String s = "Ananya";
//          012345
```

| Method             | Meaning                               | Example                     | Result       |
| ------------------ | ------------------------------------- | --------------------------- | ------------ |
| `length()`         | number of characters                  | `s.length()`                | `6`          |
| `charAt(i)`        | character at position i               | `s.charAt(0)`               | `'A'`        |
| `substring(a)`     | from position a to the end            | `s.substring(3)`            | `"nya"`      |
| `substring(a, b)`  | from a up to **b-1**                  | `s.substring(0, 3)`         | `"Ana"`      |
| `indexOf("x")`     | first position of x, or -1            | `s.indexOf("n")`            | `1`          |
| `lastIndexOf("x")` | last position of x                    | `s.lastIndexOf("a")`        | `5`          |
| `contains("x")`    | is x inside?                          | `s.contains("ya")`          | `true`       |
| `startsWith("x")`  | starts with x?                        | `s.startsWith("An")`        | `true`       |
| `endsWith("x")`    | ends with x?                          | `s.endsWith("a")`           | `true`       |
| `toUpperCase()`    | capital letters                       | `s.toUpperCase()`           | `"ANANYA"`   |
| `toLowerCase()`    | small letters                         | `s.toLowerCase()`           | `"ananya"`   |
| `trim()`           | removes extra spaces at start and end | `"  hi  ".trim()`           | `"hi"`       |
| `replace("a","b")` | replaces text                         | `"banana".replace("a","o")` | `"bonono"`   |
| `isEmpty()`        | length is 0?                          | `"".isEmpty()`              | `true`       |
| `concat(x)`        | joins text                            | `"Hi".concat(" there")`     | `"Hi there"` |

### split(): breaks a String into pieces

Very useful for file data (we will use this in File I/O).

```java
String line = "Ravi,78,Bhopal";
String[] parts = line.split(",");
// parts[0] = "Ravi", parts[1] = "78", parts[2] = "Bhopal"
```

Note: `parts[1]` is still **text** `"78"`, not a number. See the Wrapper classes part to know how to change it to a number.

### Looking at every character

```java
String s = "Java";
for (int i = 0; i < s.length(); i++) {
    System.out.println(s.charAt(i));
}
```

Note: for a String we write `s.length()` with brackets. For an array we write `arr.length` without brackets.

### Common errors

- `s.charAt(10)` on a 6-character String gives `StringIndexOutOfBoundsException`.
- Calling a method on a null String, like `String s = null; s.length();`, gives `NullPointerException`.

## 1.8 Joining Strings and the + sign

```java
String full = "Ananya" + " " + "Pandey";   // "Ananya Pandey"
```

With numbers, order matters. Java works from left to right:

```java
System.out.println("10" + 5 + 5);     // 1055   ("10"+5 becomes "105", then "105"+5 becomes "1055")
System.out.println(5 + 5 + "10");     // 1010   (5+5 becomes 10 first, then 10+"10" becomes "1010")
```

## 1.9 StringBuilder (when text changes many times)

**Analogy:** a String is a printed card. A StringBuilder is a **whiteboard**: you can erase and rewrite on the same board.

If we join text again and again in a loop using String, Java makes a new String every time. This wastes memory and time. StringBuilder changes the same object.

```java
StringBuilder sb = new StringBuilder("Hello");
sb.append(" World");       // Hello World
sb.insert(0, ">> ");       // >> Hello World
sb.reverse();              // dlroW olleH >>
String result = sb.toString();   // change back to a String
```

|                | String         | StringBuilder           |
| -------------- | -------------- | ----------------------- |
| Can it change? | No (immutable) | Yes (mutable)           |
| Use when       | text is fixed  | text changes many times |

Note: `StringBuffer` is the same as StringBuilder, but it is safe for use by many threads at the same time (thread-safe), and slightly slower. We can come back to it after Multi-threading.

## 1.10 Small example: check palindrome

```java
String s = "madam";
String rev = new StringBuilder(s).reverse().toString();
if (s.equals(rev)) {
    System.out.println("Palindrome");
} else {
    System.out.println("Not a palindrome");
}
```

## 1.11 Find the output (String)

**Q1.**

```java
String s = "Java";
s.concat(" Rocks");
System.out.println(s);
```

Answer: `Java` (concat returned a new String, and we did not store it).

**Q2.**

```java
System.out.println("10" + 5 + 5);
System.out.println(5 + 5 + "10");
```

Answer: `1055` and `1010`.

**Q3.**

```java
String a = "Hi";
String b = "Hi";
String c = new String("Hi");
System.out.println(a == b);
System.out.println(a == c);
System.out.println(a.equals(c));
```

Answer: `true`, `false`, `true`.

**Q4.**

```java
String s = "Programming";
System.out.println(s.substring(3, 7));
System.out.println(s.indexOf("g"));
```

Answer: `gram` and `3`.

------

# PART 2: WRAPPER CLASSES

This part is explained slowly and in more depth. Read it step by step.

## 2.1 Step 1: Java has two kinds of values

1. **Primitives:** `int`, `double`, `char`, `boolean`, etc. These are simple, raw values like `25`, `3.5`, `'A'`, `true`.
2. **Objects:** things made from classes, like `String`. They can carry methods (actions).

A primitive is just a value. It has no actions. You cannot write `25.something()`.

The 8 primitive types:

| Type      | Stores                      | Example       |
| --------- | --------------------------- | ------------- |
| `byte`    | very small whole number     | `100`         |
| `short`   | small whole number          | `5000`        |
| `int`     | whole number                | `25`          |
| `long`    | big whole number            | `9000000000L` |
| `float`   | decimal number              | `3.5f`        |
| `double`  | decimal number (more exact) | `99.50`       |
| `char`    | one character               | `'A'`         |
| `boolean` | true or false               | `true`        |

## 2.2 Step 2: The problem

Some parts of Java accept **only objects**, not primitives. The best example is `ArrayList` (a list that grows as you add items).

```java
ArrayList<int> marks = new ArrayList<int>();           // ERROR
ArrayList<Integer> marks = new ArrayList<Integer>();   // OK
```

Java says: "I store objects only. A raw `int` is not an object."

## 2.3 Step 3: The analogy (courier box)

A courier company does not take loose items. If you want to send a loose coin, they refuse. But if you put the coin in a **packed and labelled box**, they accept it.

| In the story    | In Java                                               |
| --------------- | ----------------------------------------------------- |
| Loose coin      | primitive (`int`)                                     |
| Courier company | `ArrayList` and other parts of Java that want objects |
| Packed box      | **wrapper class** (`Integer`)                         |

**A wrapper class is a box (an object) that wraps one primitive value inside it.** The value inside is the same. Only the packing is new.

Another way to see it: the box also has **tools printed on it**. The loose coin has none. The box lets you do things like convert, compare, and find the biggest value.

## 2.4 Step 4: The 8 wrapper classes

Java already gives one ready-made class for each primitive. We do not create them.

| Primitive | Wrapper class   |
| --------- | --------------- |
| `byte`    | `Byte`          |
| `short`   | `Short`         |
| `int`     | **`Integer`**   |
| `long`    | `Long`          |
| `float`   | `Float`         |
| `double`  | `Double`        |
| `char`    | **`Character`** |
| `boolean` | `Boolean`       |

Remember: only `int` to `Integer` and `char` to `Character` have different spellings. The others just start with a capital letter.

All of them are in `java.lang`, so no import is needed.

## 2.5 Step 5: Boxing and unboxing

- **Boxing:** primitive goes into the box (primitive to object).
- **Unboxing:** value comes out of the box (object to primitive).

Old way (manual):

```java
Integer box = Integer.valueOf(25);   // boxing
int value = box.intValue();          // unboxing
```

New way (automatic, since Java 5). This is called **autoboxing** and **auto-unboxing**:

```java
Integer box = 25;      // autoboxing: Java packs 25 into an Integer
int value = box;       // auto-unboxing: Java takes 25 out
```

Autoboxing works in many places without us noticing:

```java
ArrayList<Integer> marks = new ArrayList<>();
marks.add(78);              // 78 is auto-boxed to Integer
int first = marks.get(0);   // auto-unboxed back to int
```

Math also works:

```java
Integer a = 10;
Integer b = 20;
int sum = a + b;     // both are unboxed, added, result is int 30
```

## 2.6 Step 6: Why do we need wrapper classes? (the uses)

1. **Collections need objects.** `ArrayList<Integer>`, `HashMap<String, Double>` and so on cannot hold raw primitives.

2. **Useful tools (methods and constants)** come with the box. Examples:

   - `Integer.MAX_VALUE` is the biggest int. `Integer.MIN_VALUE` is the smallest int.
   - `Integer.parseInt("25")` changes text to a number.
   - `Character.isDigit('7')` checks if a character is a digit.

3. **A box can be empty (`null`).** A plain `int` always has a value. Sometimes "no value" is needed, for example a student who has not got marks yet:

   ```java
   Integer marks = null;    // no marks yet
   ```

4. **Conversion between text and numbers** (the most common use in real programs, see the next section).

## 2.7 Step 7: Why do we convert text to numbers?

First understand: **text and number are different things for a computer.**

**Analogy:** a photo of 25 rupees is not 25 rupees. You can look at the photo, but you cannot buy anything with it.

The text `"25"` is the photo. It is just two characters: `'2'` and `'5'`. The number `25` is the real money.

```java
int a = 25 + 5;            // 30    (real addition)
String b = "25" + "5";     // "255" (only joins two pieces of text)
```

With text, the `+` sign only joins. It does not add.

### Where does text come from in real programs?

Data very often arrives as **text**, even if it looks like a number:

1. **Keyboard input** read as a line (example: user types `78`, you get `"78"`).
2. **Files:** a line like `Ravi,78` is all text.
3. **Command line arguments:** `args[0]` is always a String.
4. **Text boxes and forms** in apps and websites.

To calculate with such data, we must first **convert text to number**.

## 2.8 Step 8: How to convert text to number

### The methods

```java
int n       = Integer.parseInt("25");
double d    = Double.parseDouble("99.50");
long l      = Long.parseLong("9000000000");
boolean f   = Boolean.parseBoolean("true");
```

- `parseXxx` is the family of methods for this job: `parseInt`, `parseDouble`, `parseLong`, `parseBoolean`.
- They are `static` methods, so we call them with the class name (`Integer.parseInt(...)`) and we do not need to create an object.
- `parseInt` returns a **primitive** `int`.

Also there is `valueOf`, which is similar but returns the **wrapper object**:

```java
Integer x = Integer.valueOf("25");   // returns Integer object
int y = Integer.parseInt("25");      // returns int primitive
```

Both are fine, because autoboxing converts between them. In class, we can teach `parseInt` first.

### How does parseInt think?

You do not need to do this by hand, but it helps to understand. `Integer.parseInt("78")` reads the characters from left to right:

- `'7'` is digit 7, so the result so far is 7.
- `'8'` is digit 8, so the result is 7 x 10 + 8 = **78**.

The wrapper class already has this ready as a method. That is the real "use" of the box: it carries the tool.

### Full example: file line with marks

```java
String line = "Ravi,78";
String[] parts = line.split(",");          // parts[0]="Ravi", parts[1]="78"
int marks = Integer.parseInt(parts[1]);    // text "78" becomes number 78
marks = marks + 5;                         // 83
System.out.println(parts[0] + " got " + marks);   // Ravi got 83
```

Without `parseInt`, `parts[1] + 5` would give `"785"`, which is wrong.

### The opposite: number to text

```java
String s1 = Integer.toString(25);    // "25"
String s2 = String.valueOf(25);      // "25"
String s3 = 25 + "";                 // "25"  (quick trick)
```

## 2.9 Step 9: What if the text is not a valid number?

```java
Integer.parseInt("abc");    // NumberFormatException
Integer.parseInt("12.5");   // NumberFormatException (12.5 is not a whole number)
Integer.parseInt("");       // NumberFormatException (empty)
Integer.parseInt(" 78");    // NumberFormatException (space is not allowed)
Integer.parseInt("78 ");    // NumberFormatException
```

Photo analogy: you cannot turn a photo into money if the photo is not of money.

**Tip:** use `trim()` first to remove extra spaces: `Integer.parseInt(text.trim())`.

### Handling it safely with try-catch

```java
String text = "abc";
try {
    int n = Integer.parseInt(text);
    System.out.println("Number is " + n);
} catch (NumberFormatException e) {
    System.out.println("Please enter a valid number");
}
```

This is also a good link to Exception Handling. In File I/O, data from files is often not clean, so this try-catch will be used a lot.

## 2.10 Step 10: Other useful methods of wrapper classes

### Integer and Double

```java
Integer.MAX_VALUE                 // 2147483647
Integer.MIN_VALUE                 // -2147483648

Integer.compare(5, 8)             // negative (5 is smaller than 8)
Integer.toBinaryString(10)        // "1010"
Integer.toHexString(255)          // "ff"

Integer num = 50;
num.doubleValue()                 // 50.0 (box to another primitive type)
num.equals(50)                    // true
```

### Character

Very useful for checking text character by character.

```java
Character.isDigit('7')         // true
Character.isLetter('A')        // true
Character.isUpperCase('a')     // false
Character.isWhitespace(' ')    // true
Character.toUpperCase('a')     // 'A'
Character.getNumericValue('7') // 7  (digit character to number)
```

Example: count digits in a String

```java
String s = "abc123xyz45";
int count = 0;
for (int i = 0; i < s.length(); i++) {
    if (Character.isDigit(s.charAt(i))) {
        count++;
    }
}
System.out.println(count);    // 5
```

### Boolean

```java
Boolean.parseBoolean("true")    // true
Boolean.parseBoolean("TRUE")    // true  (capital/small does not matter)
Boolean.parseBoolean("yes")     // false (anything except "true" gives false)
```

## 2.11 Step 11: Wrapper objects are also immutable

Just like String, a wrapper object cannot be changed after it is made. `Integer a = 10; a = a + 1;` does not change the old box. It makes a new box with 11 and `a` now points to it. (Java does this quietly because of autoboxing.)

## 2.12 Step 12: Two traps to warn the students about

### Trap 1: == on wrapper objects

This is the same lesson as String.

```java
Integer a = 100, b = 100;
System.out.println(a == b);        // true

Integer c = 1000, d = 1000;
System.out.println(c == d);        // false
System.out.println(c.equals(d));   // true
```

Why? Java keeps a small shared stock of Integer boxes for values from **-128 to 127**. Inside that range the same box is reused, so `==` happens to give true. Outside that range, new boxes are made, so `==` gives false.

**Rule: for wrapper objects, compare with `equals()`, not `==`.**

### Trap 2: null and unboxing

```java
Integer marks = null;
int m = marks;      // NullPointerException
```

An empty box cannot be unpacked. If a wrapper can be null, check before using:

```java
if (marks != null) {
    int m = marks;
}
```

## 2.13 Summary of Wrapper classes (five lines)

1. Primitives (`int`) are loose values. Some parts of Java want objects.
2. A wrapper class (`Integer`) wraps a primitive inside an object, like a loose coin in a labelled box.
3. Boxing and unboxing between them is automatic (autoboxing).
4. Data from users and files comes as text, and text `"25"` is not the number 25.
5. `parseInt`, `parseDouble`, etc. from the wrapper classes convert text to numbers. `NumberFormatException` comes if the text is not valid.

## 2.14 Find the output (Wrapper)

**Q1.**

```java
String a = "25";
String b = "5";
System.out.println(a + b);
System.out.println(Integer.parseInt(a) + Integer.parseInt(b));
```

Answer: `255` and `30`.

**Q2.**

```java
Integer x = 127, y = 127;
Integer p = 128, q = 128;
System.out.println(x == y);
System.out.println(p == q);
System.out.println(p.equals(q));
```

Answer: `true`, `false`, `true`.

**Q3.**

```java
int n = Integer.parseInt("12.5");
```

Answer: `NumberFormatException` (12.5 is not a whole number).

**Q4.**

```java
Integer marks = null;
int m = marks;
```

Answer: `NullPointerException` (cannot unbox a null).

**Q5.**

```java
System.out.println(Character.isDigit('8'));
System.out.println(Boolean.parseBoolean("yes"));
```

Answer: `true` and `false`.

------

# PRACTICE QUESTIONS

## Theory

1. What does "immutable" mean? Why is String immutable?
2. Explain String pool with an example.
3. Difference between `==` and `equals()` for Strings.
4. Difference between String and StringBuilder.
5. What is a wrapper class? Why is it needed? Name all 8.
6. What is autoboxing and auto-unboxing? Give an example.
7. Why do we need to convert text to number? Which method is used?
8. What is `NumberFormatException`? When does it come?

## Programs

1. Read a String and count vowels in it.
2. Check if a String is a palindrome.
3. Take a line like `Ravi,78,Bhopal`, split it, and print marks + 5.
4. Take 5 numbers as text in a String array, convert them with `parseInt`, and print their sum. Use try-catch to skip wrong values.
5. Count the digits, letters and spaces in a String using the `Character` methods.

## Harder applied question

Take a String like `"Ravi:78,Sita:85,Amit:abc,Neha:90"`. Split it and then find the average marks of all valid students. Skip the wrong entry safely, and print a message for it.