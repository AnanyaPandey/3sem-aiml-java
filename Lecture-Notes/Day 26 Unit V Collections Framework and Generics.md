# Unit V (Part 1): Collections Framework and Generics

**Part 1 covers:** the basics you need first, Generics (first look), the Collections Framework, Iterator, List (ArrayList, LinkedList, Vector), Set (HashSet, TreeSet), sorting with Comparable and Comparator, Map (HashMap, TreeMap, Hashtable), and Generics in detail.

**Part 2 (later) covers:** creating and running an executable JAR file.

**How to use these notes:** Read the sections in order. Each new idea starts with a real-life example, then the explanation, then a Java program with its output. Every program in these notes was compiled and run, and the output shown is the real output.

------

## 0. The learning path

We will go in this order, one step at a time. Each step needs only the steps before it.

1. The basics you need first (arrays, speed, interfaces, wrapper classes)
2. Generics: a first look (the `<String>` that you see everywhere)
3. What is the Collections Framework?
4. Iterator (how to walk through any collection)
5. List: ArrayList, LinkedList, Vector
6. Set: HashSet (and the `equals()` and `hashCode()` methods)
7. Sorting objects: Comparable and Comparator
8. TreeSet
9. Map: HashMap, TreeMap, Hashtable
10. Which collection should I use?
11. Generics in detail
12. A mini program that uses everything
13. Revision points
14. Practice questions

------

## 1. The basics you need first

### 1.1 What is a data structure?

Think of your kitchen. You have different containers for different jobs:

1. A plate rack: you take the top plate first.
2. A tiffin box with fixed compartments: each compartment has its own place.
3. A recipe book with an index: you look up a dish name and go straight to the page.

Each container stores things in a **different way**, and each way is good for a **different job**.

A **data structure** is a way of storing and organising data in a program so that we can use it easily and quickly. A list, a set, a stack, a queue and a map are all data structures. In this unit, we learn the ready-made data structures that Java gives us.

### 1.2 Arrays: what we know, and where they hurt

We already know arrays. An array is like a **row of lockers**. The number of lockers is decided when the row is built, and each locker has a number (index) starting from 0.

Arrays are good, but they have problems:

1. **The size is fixed.** If you made 3 lockers, you cannot add a 4th one.
2. **To grow an array**, you must build a new bigger array and copy every item. We have to write this code ourselves.
3. **To remove an item**, we leave a gap, or we must shift all the other items ourselves.
4. An array has no ready-made methods like `add()`, `remove()` or `contains()`.

```java
public class ArrayLimits {
    public static void main(String[] args) {

        // Problem 1: the size is fixed
        String[] names = new String[3];
        names[0] = "Asha";
        names[1] = "Ravi";
        names[2] = "Meena";

        try {
            names[3] = "Kiran";   // there is no 4th seat
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Problem 1: the array is full. Error: " + e.getMessage());
        }

        // Problem 2: to "grow" an array we must build a new one and copy everything
        String[] bigger = new String[4];
        for (int i = 0; i < names.length; i++) {
            bigger[i] = names[i];
        }
        bigger[3] = "Kiran";
        System.out.println("Problem 2: we copied into a bigger array of size " + bigger.length);

        // Problem 3: removing an item leaves a gap. We must shift the others ourselves.
        bigger[1] = null;   // remove Ravi
        System.out.println("Problem 3: after removing Ravi, position 1 holds: " + bigger[1]);
    }
}
```

**Output:**

```
Problem 1: the array is full. Error: Index 3 out of bounds for length 3
Problem 2: we copied into a bigger array of size 4
Problem 3: after removing Ravi, position 1 holds: null
```

So we need containers that **grow and shrink by themselves** and come with many ready-made methods. Java's Collections Framework gives us exactly that.

### 1.3 Speed in simple words (how many steps?)

When we compare data structures later, we will say things like "this is fast" or "this is slow". Here is what that means.

We count **how many steps** the computer needs, as the number of items (n) becomes big.

| Speed                          | Steps needed                                             | Real-life example                                            |
| ------------------------------ | -------------------------------------------------------- | ------------------------------------------------------------ |
| **Constant** (very fast)       | Always about 1 step, even for a million items            | Opening locker number 25. You go straight to it.             |
| **Logarithmic** (fast)         | Very few steps. A million items need only about 20 steps | Finding a word in a dictionary: open the middle, then the middle of the correct half, and so on. |
| **Linear** (slow for big data) | Steps grow with the number of items                      | Finding a name in a list by reading every line from the top. |

Programmers write these as O(1), O(log n) and O(n). You do not need to calculate anything. Just remember: **constant is best, logarithmic is good, linear is slowest.** We will use these words in the comparison tables.

### 1.4 Interfaces and the interface reference

An **interface** is a list of method names (the rules) without the code. A **class** that follows these rules is said to **implement** the interface.

Real-life example: a TV remote has standard buttons (power, volume, channel). It works with any TV brand that follows the standard. The remote is the interface. Each TV brand is a class.

In Java we can write:

```java
List<String> names = new ArrayList<>();
```

Here `names` is a reference of the **interface type** (`List`), but the real object is an `ArrayList`. If we change our mind later, we change only one word:

```java
List<String> names = new LinkedList<>();
```

The rest of the program stays the same, because both classes follow the `List` rules. In our notes, we often write the class name on both sides (`ArrayList<String> names = new ArrayList<>();`) to keep things simple. In real projects you will often see the interface type on the left.

### 1.5 Wrapper classes and autoboxing (quick recap)

Java collections can store only **objects**. They cannot store primitive types like `int` or `double`. So Java gives us a **wrapper class** for each primitive:

| Primitive | Wrapper   |
| --------- | --------- |
| int       | Integer   |
| double    | Double    |
| char      | Character |
| boolean   | Boolean   |
| long      | Long      |

**Autoboxing** means Java converts `int` to `Integer` automatically. **Unboxing** means Java converts `Integer` back to `int` automatically.

```java
import java.util.ArrayList;

public class AutoboxingDemo {
    public static void main(String[] args) {

        // Boxing: int -> Integer (Java does it automatically)
        int a = 10;
        Integer boxed = a;

        // Unboxing: Integer -> int (Java does it automatically)
        int b = boxed;
        System.out.println("boxed = " + boxed + ", unboxed = " + b);

        // Collections can store only objects, so we use wrapper classes
        ArrayList<Integer> marks = new ArrayList<>();
        marks.add(85);                // the int 85 is boxed to Integer automatically
        marks.add(72);
        int first = marks.get(0);     // the Integer is unboxed to int automatically
        System.out.println("First mark = " + first);

        // ArrayList<int> wrong = new ArrayList<>();   // ERROR: primitive types are not allowed
    }
}
```

**Output:**

```
boxed = 10, unboxed = 10
First mark = 85
```

**Remember:** We write `ArrayList<Integer>`, never `ArrayList<int>`.

### 1.6 Check yourself before moving on

1. Why is an array not enough in many programs?
2. What is the difference between a constant-speed and a linear-speed operation?
3. If `List` is an interface and `ArrayList` is a class, what is the connection?
4. Why do we write `ArrayList<Integer>` and not `ArrayList<int>`?

------

## 2. Generics: a first look

You will see angle brackets like `ArrayList<String>` in every collection program, so let us understand them now. We will study generics fully in Section 11.

**Real-life example:** A tiffin box with a label "Only Rice".

1. If the box has a label, nobody puts dal in it. The mistake is stopped **before** lunch time.
2. If the box has no label, anything can go in. You find the mistake **at lunch time**, when it is too late.

In Java:

1. **Without generics**, a list can hold anything. A mistake shows up only when the program is **running** (the worst time).
2. **With generics**, we write the type inside `< >`. The Java compiler then checks it while we write the program (**compile time**). Wrong types are stopped immediately.

```java
import java.util.ArrayList;

public class GenericsFirstLook {

    @SuppressWarnings({"rawtypes", "unchecked"})
    public static void main(String[] args) {

        // WITHOUT generics: the list accepts anything
        ArrayList oldList = new ArrayList();
        oldList.add("Asha");
        oldList.add(25);                  // a number sneaked in and Java does not complain
        try {
            String s = (String) oldList.get(1);   // we believe every item is a String
        } catch (ClassCastException e) {
            System.out.println("Without generics: the mistake appears at RUN time (ClassCastException)");
        }

        // WITH generics: the list accepts only Strings
        ArrayList<String> names = new ArrayList<>();
        names.add("Asha");
        // names.add(25);                 // ERROR at COMPILE time: int cannot be converted to String
        String first = names.get(0);      // no cast needed
        System.out.println("With generics: no cast needed -> " + first);
    }
}
```

**Output:**

```
Without generics: the mistake appears at RUN time (ClassCastException)
With generics: no cast needed -> Asha
```

**What generics give us:**

1. **Type safety:** only the correct type can go into the collection.
2. **No casting:** we do not need to write `(String)` when we take an item out.
3. **Clean code:** the type is written once, at the top.

**Rules for now:**

1. The type inside `< >` must be a class (`String`, `Integer`, `Student`). It cannot be a primitive (`int`).
2. On the right side we can write empty brackets `<>`. This is called the **diamond operator**. Java works out the type from the left side.

------

## 3. The Collections Framework

### 3.1 What is it, and why do we need it?

The **Collections Framework** is a set of ready-made interfaces and classes in the package `java.util`. They store and handle **groups of objects**.

Without it, every programmer would write their own list, set and map again and again. That wastes time and has more bugs. With it:

1. The code is already written, tested and fast.
2. Many classes use the **same method names** (`add`, `remove`, `size`, `contains`). Learn once, use everywhere.
3. We can change one collection to another easily.

Real-life example: instead of making your own containers every time, you buy ready-made ones from a shop. Each one is best for a different job.

### 3.2 The family tree

```
Iterable
 └── Collection
      ├── List   : ArrayList, LinkedList, Vector   (Stack is a child of Vector)
      ├── Set    : HashSet, TreeSet
      └── Queue  : LinkedList (it also works as a queue)

Map  (a separate family. It is NOT under Collection)
 ├── HashMap
 ├── Hashtable
 └── TreeMap
```

### 3.3 The three big families

| Family   | Main idea                                        | Duplicates?                        | Real-life example                    |
| -------- | ------------------------------------------------ | ---------------------------------- | ------------------------------------ |
| **List** | Items kept in order, each with a position number | Allowed                            | Attendance register                  |
| **Set**  | A group of unique items                          | Not allowed                        | Membership list of a club            |
| **Map**  | Pairs of key and value                           | Keys: not allowed. Values: allowed | Phone contact list (name and number) |

### 3.4 Methods common to List and Set (from the Collection interface)

| Method           | What it does                                  |
| ---------------- | --------------------------------------------- |
| `add(item)`      | Adds an item                                  |
| `addAll(other)`  | Adds all items of another collection          |
| `remove(item)`   | Removes an item                               |
| `contains(item)` | Checks if the item is present (true or false) |
| `size()`         | Number of items                               |
| `isEmpty()`      | True if there are no items                    |
| `clear()`        | Removes all items                             |
| `iterator()`     | Gives an Iterator to walk through the items   |

**Import:** Collection classes are in `java.util`. We write, for example, `import java.util.ArrayList;`

------

## 4. Iterator: walking through a collection

**Real-life example:** A tour guide in a museum. The guide asks, "Is there another room?" (`hasNext`), then takes you to the next room (`next`). If a room is closed for good, the guide can remove it from the tour list (`remove`).

An **Iterator** works for **every** collection (list, set and more), so we learn one way to walk through all of them.

| Method      | What it does                                 |
| ----------- | -------------------------------------------- |
| `hasNext()` | Returns true if there is one more item       |
| `next()`    | Moves to the next item and returns it        |
| `remove()`  | Removes the item that `next()` just returned |

The for-each loop (`for (String n : names)`) is a short form that uses an Iterator inside.

```java
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;

public class IteratorDemo {
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>();
        names.add("Asha");
        names.add("Ravi");
        names.add("Meena");
        names.add("Kiran");

        // Going through the list with an Iterator
        Iterator<String> it = names.iterator();
        while (it.hasNext()) {
            String n = it.next();
            System.out.println("Visiting: " + n);
        }

        // Removing items safely, using the iterator's own remove()
        it = names.iterator();
        while (it.hasNext()) {
            String n = it.next();
            if (n.startsWith("R")) {
                it.remove();                 // safe
            }
        }
        System.out.println("After safe removal: " + names);

        // Removing inside a for-each loop is NOT safe
        try {
            for (String n : names) {
                if (n.equals("Asha")) {
                    names.remove(n);         // changing the list while we loop over it
                }
            }
        } catch (ConcurrentModificationException e) {
            System.out.println("Unsafe removal -> ConcurrentModificationException");
        }
        System.out.println("List now: " + names);
    }
}
```

**Output:**

```
Visiting: Asha
Visiting: Ravi
Visiting: Meena
Visiting: Kiran
After safe removal: [Asha, Meena, Kiran]
Unsafe removal -> ConcurrentModificationException
List now: [Meena, Kiran]
```

**Important points:**

1. To remove items **while looping**, use `it.remove()`. This is safe.
2. If you call `names.remove(...)` directly inside a for-each loop, Java throws a **ConcurrentModificationException**. Collections are **fail-fast**: like a tour guide who stops the tour when someone changes the building plan in the middle of the tour.
3. Notice that in the last step, `Asha` was removed before the error appeared.

------

## 5. List: ArrayList, LinkedList, Vector

### 5.1 What is a List?

**Real-life example:** An attendance register with numbered lines.

1. Items are kept **in the order we add them**.
2. Every item has a **position number** (index), starting from **0**.
3. **Duplicates are allowed**. The same name can appear twice.

`List` is an interface. Its main classes are `ArrayList`, `LinkedList` and `Vector`. They have the same methods but work differently inside. This difference decides which one is better for which job.

**Common List methods:**

| Method                           | What it does                                           |
| -------------------------------- | ------------------------------------------------------ |
| `add(item)`                      | Adds at the end                                        |
| `add(index, item)`               | Inserts at a position. The items after it shift right. |
| `get(index)`                     | Reads the item at a position                           |
| `set(index, item)`               | Replaces the item at a position                        |
| `remove(index)`                  | Removes the item at a position                         |
| `remove(object)`                 | Removes the first matching item                        |
| `indexOf(item)`                  | Position of the item, or -1 if not found               |
| `contains(item)`                 | True if the item is present                            |
| `size()`, `isEmpty()`, `clear()` | Number of items, empty check, remove all               |

If you give a wrong position (for example `get(10)` when there are only 4 items), Java throws an **IndexOutOfBoundsException**.

### 5.2 ArrayList

**Real-life example:** A row of seats in a cinema hall that can stretch.

1. Seats are numbered, so if I say "seat 5", you go straight there. This is very fast.
2. When the row is full, the hall builds a bigger row and moves everyone there. Java does this automatically.
3. If someone is inserted in the middle, every person after that seat must shift one seat. This is slow for a big row.

**Inside:** An ArrayList is a normal array that grows by itself (a *resizable array*).

**Important points:**

1. Fast: `get()` and `set()` by position, and adding at the end.
2. Slow: adding or removing in the middle or at the start (items must shift), and searching by value (`contains`, `indexOf`) because it checks one by one.
3. Allows duplicates and null.
4. **Not synchronized** (not thread-safe). It is fast, but two threads changing it at the same time can cause problems.

```java
import java.util.ArrayList;
import java.util.Arrays;

public class ArrayListDemo {
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>();

        // Adding
        names.add("Asha");
        names.add("Ravi");
        names.add("Meena");
        names.add(1, "Kiran");            // insert at position 1, the others shift right
        System.out.println("After adding   : " + names);
        System.out.println("Size           : " + names.size());

        // Reading and changing
        System.out.println("Item at 2      : " + names.get(2));
        names.set(0, "Anita");            // replace the item at position 0
        System.out.println("After set      : " + names);

        // Searching
        System.out.println("Contains Ravi? : " + names.contains("Ravi"));
        System.out.println("Index of Meena : " + names.indexOf("Meena"));
        System.out.println("Index of Zoya  : " + names.indexOf("Zoya") + "   (-1 means not found)");

        // Removing
        names.remove("Ravi");             // remove by value
        names.remove(0);                  // remove by position
        System.out.println("After remove   : " + names);

        // Going through all the items
        System.out.println("Normal for loop:");
        for (int i = 0; i < names.size(); i++) {
            System.out.println("  " + i + " -> " + names.get(i));
        }
        System.out.println("For-each loop:");
        for (String n : names) {
            System.out.println("  " + n);
        }

        // The remove() trap with Integer lists
        ArrayList<Integer> nums = new ArrayList<>();
        nums.add(10);
        nums.add(20);
        nums.add(30);
        nums.remove(1);                       // removes the item at POSITION 1 (that is 20)
        System.out.println("remove(1)                   : " + nums);
        nums.remove(Integer.valueOf(30));     // removes the VALUE 30
        System.out.println("remove(Integer.valueOf(30)) : " + nums);

        // Making a list from ready values
        ArrayList<Integer> marks = new ArrayList<>(Arrays.asList(85, 72, 91));
        System.out.println("Marks list     : " + marks);

        names.clear();
        System.out.println("After clear, isEmpty? " + names.isEmpty());
    }
}
```

**Output:**

```
After adding   : [Asha, Kiran, Ravi, Meena]
Size           : 4
Item at 2      : Ravi
After set      : [Anita, Kiran, Ravi, Meena]
Contains Ravi? : true
Index of Meena : 3
Index of Zoya  : -1   (-1 means not found)
After remove   : [Kiran, Meena]
Normal for loop:
  0 -> Kiran
  1 -> Meena
For-each loop:
  Kiran
  Meena
remove(1)                   : [10, 30]
remove(Integer.valueOf(30)) : [10]
Marks list     : [85, 72, 91]
After clear, isEmpty? true
```

**Things to notice:**

1. **The `remove()` trap.** In a list of `Integer`, `nums.remove(1)` removes the item at **position** 1. To remove the **value** 30, write `nums.remove(Integer.valueOf(30))`. In a list of Strings there is no confusion, because a String is not a position number.
2. `Arrays.asList(...)` is a quick way to make a list from ready values. We wrap it in `new ArrayList<>(...)` so that the list can grow. (The list from `Arrays.asList` alone has a fixed size.)
3. We can walk through a list with a normal for loop (using `get(i)`), a for-each loop, or an Iterator.

### 5.3 LinkedList

**Real-life example:** A train.

1. Each coach holds one item and is **linked** to the coach before it and the coach after it.
2. To add a coach in the middle, we only change two couplings. No other coach moves.
3. But there are no seat numbers. To reach the 50th coach, you must **walk** through the coaches from the front (or from the back).

**Inside:** A LinkedList is a **doubly linked list**. Each item is stored in a small box called a *node*. The node holds the data, a link to the previous node and a link to the next node.

**Important points:**

1. Fast: adding or removing at the **start or end**, and adding or removing in the middle once you have reached that place.
2. Slow: `get(index)`, because Java must walk through the nodes.
3. Uses more memory than an ArrayList, because of the links.
4. It implements `List` **and** `Queue/Deque`, so it also has methods like `addFirst()`, `addLast()`, `removeFirst()`, `removeLast()`, `getFirst()`, `getLast()`, `poll()` and `peek()`.
5. Allows duplicates and null. Not synchronized.

**Queue idea:** A queue is "first come, first served", like a line at a ticket counter. `add()` joins the line at the end, `poll()` removes and returns the person at the front, and `peek()` only looks at the front person.

```java
import java.util.LinkedList;

public class LinkedListDemo {
    public static void main(String[] args) {

        // A train made of coaches
        LinkedList<String> train = new LinkedList<>();
        train.add("Engine");
        train.add("S1");
        train.add("S2");
        System.out.println("Train           : " + train);

        train.addFirst("Guard");          // add at the front
        train.addLast("Pantry");          // add at the end
        train.add(2, "AC");               // add in the middle (position 2)
        System.out.println("After adding    : " + train);

        System.out.println("First coach     : " + train.getFirst());
        System.out.println("Last coach      : " + train.getLast());

        train.removeFirst();
        train.removeLast();
        System.out.println("After removing  : " + train);

        // LinkedList as a queue (first come, first served)
        LinkedList<String> counter = new LinkedList<>();
        counter.add("Asha");              // joins the line
        counter.add("Ravi");
        counter.add("Meena");
        System.out.println("Line at the counter : " + counter);

        String served = counter.poll();   // removes and returns the first person
        System.out.println("Served              : " + served);
        System.out.println("Next in line (peek) : " + counter.peek());
        System.out.println("Line now            : " + counter);
    }
}
```

**Output:**

```
Train           : [Engine, S1, S2]
After adding    : [Guard, Engine, AC, S1, S2, Pantry]
First coach     : Guard
Last coach      : Pantry
After removing  : [Engine, AC, S1, S2]
Line at the counter : [Asha, Ravi, Meena]
Served              : Asha
Next in line (peek) : Ravi
Line now            : [Ravi, Meena]
```

### 5.4 Vector

**Real-life example:** An ArrayList with a **lock on the door**. Only one person (one thread) can enter at a time. It is safe, but slower.

**Important points:**

1. A Vector works like an ArrayList (a resizable array), but it is **synchronized**: it is **thread-safe**. (Remember threads from Unit III.)
2. Because of the locking, it is **slower** than ArrayList.
3. It is an **old (legacy) class** from Java 1.0. It was made before the Collections Framework, and was later fitted into it. That is why it has old-style methods too: `addElement()`, `elementAt()`, `firstElement()`, `lastElement()` and `elements()` (which gives an `Enumeration`, the old form of an Iterator).
4. It has a **capacity**. The default capacity is 10. When it is full, it **doubles** its capacity. (An ArrayList grows by about half.)
5. `Stack` is a child of `Vector`. A stack is **last in, first out**, like a pile of plates: `push()` puts a plate on top, `pop()` removes the top plate, and `peek()` looks at the top plate.

```java
import java.util.Enumeration;
import java.util.Stack;
import java.util.Vector;

public class VectorDemo {
    public static void main(String[] args) {
        Vector<Integer> v = new Vector<>();
        System.out.println("Starting capacity : " + v.capacity());

        for (int i = 1; i <= 10; i++) {
            v.add(i * 10);
        }
        System.out.println("After 10 items    : size = " + v.size() + ", capacity = " + v.capacity());

        v.add(110);       // the 11th item: the vector is full, so it grows
        System.out.println("After 11 items    : size = " + v.size() + ", capacity = " + v.capacity());

        // New-style method (same as ArrayList)
        System.out.println("get(0)            : " + v.get(0));

        // Old-style methods (only in Vector)
        v.addElement(120);
        System.out.println("elementAt(1)      : " + v.elementAt(1));
        System.out.println("firstElement()    : " + v.firstElement());
        System.out.println("lastElement()     : " + v.lastElement());

        // Old-style way to go through a Vector: Enumeration
        Enumeration<Integer> en = v.elements();
        System.out.print("Using Enumeration : ");
        while (en.hasMoreElements()) {
            System.out.print(en.nextElement() + " ");
        }
        System.out.println();

        // Stack is a child of Vector: last in, first out
        Stack<String> plates = new Stack<>();
        plates.push("Plate 1");
        plates.push("Plate 2");
        plates.push("Plate 3");
        System.out.println("Top plate (peek)  : " + plates.peek());
        System.out.println("Removed (pop)     : " + plates.pop());
        System.out.println("Stack now         : " + plates);
    }
}
```

**Output:**

```
Starting capacity : 10
After 10 items    : size = 10, capacity = 10
After 11 items    : size = 11, capacity = 20
get(0)            : 10
elementAt(1)      : 20
firstElement()    : 10
lastElement()     : 120
Using Enumeration : 10 20 30 40 50 60 70 80 90 100 110 120 
Top plate (peek)  : Plate 3
Removed (pop)     : Plate 3
Stack now         : [Plate 1, Plate 2]
```

**Note:** In modern code, programmers prefer ArrayList. When thread safety is needed, there are newer tools for that. But Vector is in our syllabus and in many exams, so we must know it.

### 5.5 ArrayList vs LinkedList vs Vector

| Point                                       | ArrayList                              | LinkedList                                | Vector                            |
| ------------------------------------------- | -------------------------------------- | ----------------------------------------- | --------------------------------- |
| Inside                                      | Resizable array                        | Doubly linked list                        | Resizable array                   |
| Get by position                             | Fast                                   | Slow                                      | Fast                              |
| Add or remove at the end                    | Fast                                   | Fast                                      | Fast                              |
| Add or remove at the start or in the middle | Slow (items shift)                     | Fast (once you are there)                 | Slow (items shift)                |
| Memory                                      | Less                                   | More (links)                              | Less                              |
| Thread-safe (synchronized)                  | No                                     | No                                        | **Yes**                           |
| Speed overall                               | Fast                                   | Depends on the job                        | Slower (locking)                  |
| Growth when full                            | About 50% more                         | Not needed                                | Doubles                           |
| Duplicates and null                         | Allowed                                | Allowed                                   | Allowed                           |
| Since                                       | Java 1.2                               | Java 1.2                                  | Java 1.0 (legacy)                 |
| Best for                                    | Reading by position, most general uses | Queues, many adds and removes at the ends | Old code that needs thread safety |

------

## 6. Set: HashSet

### 6.1 What is a Set?

**Real-life example:** The membership list of a club. A person cannot become a member twice. Nobody asks "who is the 3rd member?", we only ask "is this person a member?".

1. A Set stores **unique items**. Duplicates are **not allowed**.
2. A Set has **no position numbers**. So there is no `get(index)`. We use a for-each loop or an Iterator.
3. `add()` returns `true` if the item was added, and `false` if it was already there.

### 6.2 HashSet

**Real-life example:** A library with 10 shelves.

1. Each book gets a shelf by a **formula** that uses its code (say, last digit of the code).
2. To find a book, you apply the formula, go **straight to that shelf**, and check only the few books there. You do not search the whole library.
3. The books are not in any order. The order depends on the formula.

**How HashSet works:**

1. Java calls the item's **`hashCode()`** method. This gives a number that decides the shelf (called a *bucket*).
2. Inside that bucket, Java uses **`equals()`** to check whether the same item is already there.
3. If it is there, the new item is a duplicate and is not added.

**Important points:**

1. No duplicates.
2. **No guaranteed order.** The order you see can be different from the order you added. Do not depend on it.
3. Very fast for `add`, `contains` and `remove` (about constant time).
4. Allows **one** null.
5. Not synchronized.

```java
import java.util.HashSet;

public class HashSetDemo {
    public static void main(String[] args) {
        HashSet<String> names = new HashSet<>();
        System.out.println("add Asha       : " + names.add("Asha"));
        System.out.println("add Ravi       : " + names.add("Ravi"));
        System.out.println("add Meena      : " + names.add("Meena"));
        System.out.println("add Asha again : " + names.add("Asha"));   // duplicate: add() returns false
        System.out.println("Set            : " + names);
        System.out.println("Size           : " + names.size());
        System.out.println("Contains Ravi? : " + names.contains("Ravi"));
        names.remove("Ravi");
        System.out.println("After remove   : " + names);

        // Set operations with two clubs
        HashSet<String> cricket = new HashSet<>();
        cricket.add("Asha");
        cricket.add("Ravi");
        cricket.add("Meena");
        cricket.add("Kiran");

        HashSet<String> chess = new HashSet<>();
        chess.add("Meena");
        chess.add("Kiran");
        chess.add("Sita");

        HashSet<String> both = new HashSet<>(cricket);
        both.retainAll(chess);            // keep only the names that are in both
        System.out.println("In both clubs  : " + both);

        HashSet<String> either = new HashSet<>(cricket);
        either.addAll(chess);             // all the names, no repeats
        System.out.println("In either club : " + either);

        HashSet<String> onlyCricket = new HashSet<>(cricket);
        onlyCricket.removeAll(chess);     // remove the names that are in chess
        System.out.println("Only cricket   : " + onlyCricket);

        // A set has no index, so we use for-each to go through it
        for (String n : either) {
            System.out.println("  member: " + n);
        }
    }
}
```

**Output:**

```
add Asha       : true
add Ravi       : true
add Meena      : true
add Asha again : false
Set            : [Asha, Ravi, Meena]
Size           : 3
Contains Ravi? : true
After remove   : [Asha, Meena]
In both clubs  : [Kiran, Meena]
In either club : [Kiran, Asha, Ravi, Sita, Meena]
Only cricket   : [Asha, Ravi]
  member: Kiran
  member: Asha
  member: Ravi
  member: Sita
  member: Meena
```

**Notes:**

1. The order of the output may be different on your computer. That is normal for a HashSet.
2. `retainAll()` keeps only the common items (the **intersection**), `addAll()` joins both sets (the **union**), and `removeAll()` takes away the items found in the other set (the **difference**). We made copies first, so the original sets stayed safe.

### 6.3 equals() and hashCode(): when we put our own objects in a HashSet

A HashSet decides "is this a duplicate?" using `hashCode()` and `equals()`.

1. Strings and wrapper classes (`Integer`, `Double`) already have these two methods written correctly.
2. For **our own classes** (like `Student`), Java's default version treats two objects as the same **only if they are the very same object in memory**. So two different `Student` objects with the same roll number look different.
3. To fix this, we **override both methods** in our class.

**The golden rule:** If two objects are equal (`equals()` returns true), they **must** have the same `hashCode()`. Otherwise they land on different shelves, and the set never even compares them. So always override **both together**.

```java
import java.util.HashSet;

class StudentA {                  // NO equals() and hashCode()
    int roll;
    String name;

    StudentA(int roll, String name) {
        this.roll = roll;
        this.name = name;
    }

    @Override
    public String toString() {
        return roll + " " + name;
    }
}

class StudentB {                  // WITH equals() and hashCode()
    int roll;
    String name;

    StudentB(int roll, String name) {
        this.roll = roll;
        this.name = name;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof StudentB)) return false;
        StudentB other = (StudentB) obj;
        return this.roll == other.roll;        // same roll number = same student
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(roll);         // must agree with equals()
    }

    @Override
    public String toString() {
        return roll + " " + name;
    }
}

public class HashSetStudents {
    public static void main(String[] args) {

        HashSet<StudentA> setA = new HashSet<>();
        setA.add(new StudentA(1, "Asha"));
        setA.add(new StudentA(1, "Asha"));     // the same student, added twice
        setA.add(new StudentA(2, "Ravi"));
        System.out.println("Without equals/hashCode: size = " + setA.size());

        HashSet<StudentB> setB = new HashSet<>();
        setB.add(new StudentB(1, "Asha"));
        setB.add(new StudentB(1, "Asha"));     // the same student, added twice
        setB.add(new StudentB(2, "Ravi"));
        System.out.println("With equals/hashCode   : size = " + setB.size());
        System.out.println("Set B                  : " + setB);
    }
}
```

**Output:**

```
Without equals/hashCode: size = 3
With equals/hashCode   : size = 2
Set B                  : [1 Asha, 2 Ravi]
```

**What happened:**

1. `StudentA` has no `equals()` and `hashCode()`. The two "1 Asha" objects were treated as different, so all three were stored.
2. `StudentB` says "same roll number means same student". The set found the duplicate and kept only two.

(The same two methods are needed when our own class is used as a **key** in a HashMap, as we will see later.)

------

## 7. Sorting objects: Comparable and Comparator

### 7.1 Why do we need this now?

`TreeSet` and `TreeMap` (next topics) keep their items **sorted**. To sort, Java must know **how to compare two items**.

1. For `String` and wrapper classes it already knows. Numbers go from small to big. Strings go in alphabetical order. This is called the **natural order**.
2. For **our own class** (like `Student`), Java cannot guess. Should it sort by roll number, name or marks? We must tell Java.

There are two ways to tell Java: **Comparable** and **Comparator**.

### 7.2 Comparable: the "natural order" built into the class

**Real-life example:** In school, students normally stand in line **by roll number**. This default order is part of the student list itself.

1. The class implements the interface `Comparable<T>` (from `java.lang`).
2. We write one method: `compareTo(T other)`.
3. This gives **one** natural way to sort.

### 7.3 Comparator: a separate rule from outside

**Real-life example:** Today the PT teacher says, "Stand in line by height." This is a **new rule from outside**. The students themselves did not change.

1. We write a **separate class** that implements `Comparator<T>` (from `java.util`).
2. We write one method: `compare(T a, T b)`.
3. We can have **many** Comparators (by name, by marks, and so on) without changing the original class.

### 7.4 How the result of compareTo() and compare() works

| Result          | Meaning                                    |
| --------------- | ------------------------------------------ |
| Negative number | The first item comes **before** the second |
| Zero            | The two items are **equal** in order       |
| Positive number | The first item comes **after** the second  |

Use `Integer.compare(x, y)` to compare numbers. (Writing `x - y` looks shorter, but can give wrong answers for very big or very small numbers.)

### 7.5 Comparable vs Comparator

| Point                                 | Comparable               | Comparator          |
| ------------------------------------- | ------------------------ | ------------------- |
| Package                               | `java.lang`              | `java.util`         |
| Method                                | `compareTo(T other)`     | `compare(T a, T b)` |
| Where we write it                     | Inside the class itself  | In a separate class |
| Number of sort orders                 | Only one (natural order) | Many                |
| Needs a change in the original class? | Yes                      | No                  |

```java
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;

class Student implements Comparable<Student> {
    int roll;
    String name;
    int marks;

    Student(int roll, String name, int marks) {
        this.roll = roll;
        this.name = name;
        this.marks = marks;
    }

    // Natural order: by roll number (smallest first)
    @Override
    public int compareTo(Student other) {
        return Integer.compare(this.roll, other.roll);
    }

    @Override
    public String toString() {
        return roll + " " + name + " " + marks;
    }
}

class ByMarksHighFirst implements Comparator<Student> {
    @Override
    public int compare(Student a, Student b) {
        return Integer.compare(b.marks, a.marks);     // b first = highest marks come first
    }
}

class ByName implements Comparator<Student> {
    @Override
    public int compare(Student a, Student b) {
        return a.name.compareTo(b.name);              // String already has its own compareTo()
    }
}

public class SortingObjects {

    static void show(String title, ArrayList<Student> list) {
        System.out.println(title);
        for (Student s : list) {
            System.out.println("  " + s);
        }
    }

    public static void main(String[] args) {
        ArrayList<Student> list = new ArrayList<>();
        list.add(new Student(3, "Meena", 91));
        list.add(new Student(1, "Asha", 85));
        list.add(new Student(4, "Kiran", 60));
        list.add(new Student(2, "Ravi", 72));

        Collections.sort(list);                          // natural order: uses compareTo()
        show("Sorted by roll (Comparable):", list);

        Collections.sort(list, new ByMarksHighFirst());  // our own rule: a Comparator
        show("Sorted by marks, highest first (Comparator):", list);

        Collections.sort(list, new ByName());
        show("Sorted by name (Comparator):", list);

        // A shorter way using a lambda (you will study lambdas later)
        list.sort((a, b) -> Integer.compare(a.marks, b.marks));
        show("Sorted by marks, lowest first (lambda):", list);

        // The Collections class: ready-made helper methods
        ArrayList<Integer> nums = new ArrayList<>(Arrays.asList(40, 15, 90, 15, 62));
        Collections.sort(nums);
        System.out.println("sort            : " + nums);
        Collections.reverse(nums);
        System.out.println("reverse         : " + nums);
        System.out.println("max             : " + Collections.max(nums));
        System.out.println("min             : " + Collections.min(nums));
        System.out.println("frequency of 15 : " + Collections.frequency(nums, 15));
    }
}
```

**Output:**

```
Sorted by roll (Comparable):
  1 Asha 85
  2 Ravi 72
  3 Meena 91
  4 Kiran 60
Sorted by marks, highest first (Comparator):
  3 Meena 91
  1 Asha 85
  2 Ravi 72
  4 Kiran 60
Sorted by name (Comparator):
  1 Asha 85
  4 Kiran 60
  3 Meena 91
  2 Ravi 72
Sorted by marks, lowest first (lambda):
  4 Kiran 60
  2 Ravi 72
  1 Asha 85
  3 Meena 91
sort            : [15, 15, 40, 62, 90]
reverse         : [90, 62, 40, 15, 15]
max             : 90
min             : 15
frequency of 15 : 2
```

**Notes:**

1. `Collections.sort(list)` uses the natural order (`compareTo`). `Collections.sort(list, comparator)` uses our Comparator.
2. In `ByMarksHighFirst` we write `Integer.compare(b.marks, a.marks)` with **b first**. This reverses the order, so the highest marks come first.
3. The lambda line is only a shorter way to write a Comparator. You will study lambdas later, so you can skip it for now.
4. The `Collections` class has useful ready-made methods: `sort`, `reverse`, `max`, `min`, `frequency` (how many times an item appears) and `shuffle` (random order).

------

## 8. TreeSet

**Real-life example:** A dictionary, or a rank list. No matter in which order you add the words, the dictionary always keeps them in alphabetical order, because each new word is placed at its correct place.

**Inside:** A TreeSet is stored as a balanced **tree**. At each step, Java chooses the left or the right branch, so it cuts the search in half. This is why it is **logarithmic** (fast), not constant.

**Important points:**

1. Items are always kept **sorted** (ascending by default).
2. No duplicates.
3. **No null** (a NullPointerException is thrown).
4. Items must be `Comparable`, or we must give a `Comparator` when creating the TreeSet. Otherwise, you get a ClassCastException.
5. A little slower than HashSet, but gives sorted data and extra methods.

**Extra methods (because it is sorted):**

| Method                      | What it gives                                   |
| --------------------------- | ----------------------------------------------- |
| `first()`, `last()`         | Smallest and biggest item                       |
| `lower(x)`                  | The item just **below** x                       |
| `higher(x)`                 | The item just **above** x                       |
| `floor(x)`                  | x itself if present, else the next smaller item |
| `ceiling(x)`                | x itself if present, else the next bigger item  |
| `headSet(x)`                | All items smaller than x                        |
| `tailSet(x)`                | All items x and bigger                          |
| `descendingSet()`           | The items in reverse order                      |
| `pollFirst()`, `pollLast()` | Remove and return the smallest or the biggest   |

```java
import java.util.TreeSet;

public class TreeSetDemo {
    public static void main(String[] args) {

        TreeSet<String> names = new TreeSet<>();
        names.add("Meena");
        names.add("Asha");
        names.add("Ravi");
        names.add("Kiran");
        names.add("Asha");                // duplicate, ignored
        System.out.println("Sorted names : " + names);

        TreeSet<Integer> marks = new TreeSet<>();
        marks.add(72);
        marks.add(91);
        marks.add(85);
        marks.add(60);
        marks.add(91);                    // duplicate, ignored
        System.out.println("Sorted marks : " + marks);

        System.out.println("first()      : " + marks.first());
        System.out.println("last()       : " + marks.last());
        System.out.println("lower(85)    : " + marks.lower(85));       // just below 85
        System.out.println("higher(85)   : " + marks.higher(85));      // just above 85
        System.out.println("ceiling(80)  : " + marks.ceiling(80));     // 80 or the next bigger one
        System.out.println("floor(80)    : " + marks.floor(80));       // 80 or the next smaller one
        System.out.println("headSet(85)  : " + marks.headSet(85));     // smaller than 85
        System.out.println("tailSet(85)  : " + marks.tailSet(85));     // 85 and bigger
        System.out.println("Descending   : " + marks.descendingSet());

        System.out.println("pollFirst()  : " + marks.pollFirst());     // remove and return the smallest
        System.out.println("After poll   : " + marks);

        try {
            names.add(null);
        } catch (NullPointerException e) {
            System.out.println("TreeSet does not allow null -> NullPointerException");
        }
    }
}
```

**Output:**

```
Sorted names : [Asha, Kiran, Meena, Ravi]
Sorted marks : [60, 72, 85, 91]
first()      : 60
last()       : 91
lower(85)    : 72
higher(85)   : 91
ceiling(80)  : 85
floor(80)    : 72
headSet(85)  : [60, 72]
tailSet(85)  : [85, 91]
Descending   : [91, 85, 72, 60]
pollFirst()  : 60
After poll   : [72, 85, 91]
TreeSet does not allow null -> NullPointerException
```

**Understanding the four "neighbour" methods with the marks 60, 72, 85, 91:**

1. `lower(85)` is 72 (strictly smaller). `higher(85)` is 91 (strictly bigger).
2. `floor(80)`: 80 is not in the set, so we get the next smaller one: 72.
3. `ceiling(80)`: 80 is not in the set, so we get the next bigger one: 85.

### The important TreeSet rule: it uses compareTo(), not equals()

A HashSet uses `equals()` and `hashCode()` to find duplicates. A **TreeSet uses `compareTo()` or `compare()`**. If the comparison gives **0**, the TreeSet thinks the two items are the same, and **the new one is dropped**.

```java
import java.util.Comparator;
import java.util.TreeSet;

class Student implements Comparable<Student> {
    String name;
    int marks;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    // Natural order: by marks only
    @Override
    public int compareTo(Student other) {
        return Integer.compare(this.marks, other.marks);
    }

    @Override
    public String toString() {
        return name + "(" + marks + ")";
    }
}

class ByMarksThenName implements Comparator<Student> {
    @Override
    public int compare(Student a, Student b) {
        int result = Integer.compare(a.marks, b.marks);
        if (result != 0) {
            return result;                    // the marks are different, so they decide
        }
        return a.name.compareTo(b.name);      // same marks, so the name decides
    }
}

class Plain {                                 // a class that is NOT Comparable
}

public class TreeSetStudents {
    public static void main(String[] args) {

        // 1. Uses compareTo(): two students with the same marks look "equal"
        TreeSet<Student> set1 = new TreeSet<>();
        set1.add(new Student("Asha", 85));
        set1.add(new Student("Ravi", 72));
        set1.add(new Student("Meena", 91));
        set1.add(new Student("Kiran", 85));   // same marks as Asha
        System.out.println("By marks only     : size = " + set1.size() + "  " + set1);

        // 2. Uses our Comparator: the name breaks the tie
        TreeSet<Student> set2 = new TreeSet<>(new ByMarksThenName());
        set2.add(new Student("Asha", 85));
        set2.add(new Student("Ravi", 72));
        set2.add(new Student("Meena", 91));
        set2.add(new Student("Kiran", 85));
        System.out.println("Marks, then name  : size = " + set2.size() + "  " + set2);

        // 3. A class that is not Comparable cannot go into a TreeSet
        try {
            TreeSet<Plain> set3 = new TreeSet<>();
            set3.add(new Plain());
        } catch (ClassCastException e) {
            System.out.println("Not Comparable    : ClassCastException");
        }
    }
}
```

**Output:**

```
By marks only     : size = 3  [Ravi(72), Asha(85), Meena(91)]
Marks, then name  : size = 4  [Ravi(72), Asha(85), Kiran(85), Meena(91)]
Not Comparable    : ClassCastException
```

**What happened:**

1. In the first set, we compared by marks only. Asha and Kiran both have 85, so the comparison gave 0, and **Kiran was dropped silently**. The size is 3, not 4.
2. In the second set, our Comparator uses the name to break the tie, so all four students stay.
3. In the third test, `Plain` is not Comparable, so Java throws a ClassCastException.

**Rule to remember:** When you sort objects in a TreeSet, make sure your comparison gives 0 **only** for objects you really want to treat as the same.

### HashSet vs TreeSet

| Point                  | HashSet                            | TreeSet                                                      |
| ---------------------- | ---------------------------------- | ------------------------------------------------------------ |
| Order                  | No guaranteed order                | Sorted                                                       |
| Speed                  | Constant (faster)                  | Logarithmic (a bit slower)                                   |
| Null                   | One null allowed                   | Not allowed                                                  |
| Finds duplicates using | `hashCode()` and `equals()`        | `compareTo()` or `compare()`                                 |
| Extra methods          | Few                                | `first`, `last`, `floor`, `ceiling`, `headSet`, `tailSet` and more |
| Use when               | You only need uniqueness and speed | You need uniqueness and sorted order                         |

(There is also a `LinkedHashSet`. It keeps items in the order you added them. It is not in our syllabus, but good to know it exists.)

------

## 9. Map: HashMap, TreeMap, Hashtable

### 9.1 What is a Map?

**Real-life examples:**

1. A phone contact list: **name** gives the **number**.
2. A dictionary: **word** gives the **meaning**.
3. A class record: **roll number** gives the **student name**.

A Map stores data as **key and value pairs**.

1. Each **key is unique**. Two entries cannot have the same key.
2. **Values can repeat.** Two different keys can have the same value.
3. We find a value by giving its key.
4. One key-value pair is called an **entry**.
5. A Map is **not** a Collection. It is a separate family. We do not use `add()`, we use `put()`.

**Common Map methods:**

| Method                           | What it does                                                 |
| -------------------------------- | ------------------------------------------------------------ |
| `put(key, value)`                | Adds a pair. If the key is already there, the **old value is replaced**. |
| `get(key)`                       | Gives the value for the key, or `null` if the key is not found |
| `getOrDefault(key, x)`           | Gives the value, or `x` if the key is not found              |
| `putIfAbsent(key, value)`        | Adds the pair only if the key is not already there           |
| `containsKey(key)`               | True if the key is present                                   |
| `containsValue(value)`           | True if the value is present                                 |
| `remove(key)`                    | Removes the pair for that key                                |
| `size()`, `isEmpty()`, `clear()` | Number of pairs, empty check, remove all                     |
| `keySet()`                       | All the keys (as a Set)                                      |
| `values()`                       | All the values (as a collection)                             |
| `entrySet()`                     | All the key-value pairs (each is a `Map.Entry`)              |

### 9.2 HashMap

**Real-life example:** The same library shelves as in HashSet, but now each item is a **key-value pair**, and the shelf is chosen using the **key**.

**Important points:**

1. Keys are unique. Using `put()` with an existing key **replaces the value** and returns the old value.
2. **No guaranteed order.**
3. Very fast `put`, `get`, `containsKey` and `remove` (about constant time).
4. Allows **one null key** and **many null values**.
5. Not synchronized.
6. If we use our own class as a key, it needs `equals()` and `hashCode()` (as we saw in Section 6.3).
7. Inside, a `HashSet` is built on a `HashMap`: the items of the set are the keys of the map.

```java
import java.util.HashMap;
import java.util.Map;

public class HashMapDemo {
    public static void main(String[] args) {

        HashMap<Integer, String> students = new HashMap<>();    // roll number -> name
        students.put(101, "Asha");
        students.put(102, "Ravi");
        students.put(103, "Meena");
        System.out.println("Map              : " + students);
        System.out.println("get(102)         : " + students.get(102));
        System.out.println("get(999)         : " + students.get(999) + "   (null means the key is not found)");
        System.out.println("getOrDefault     : " + students.getOrDefault(999, "Not found"));

        // The same key again: the old value is replaced
        String old = students.put(102, "Rahul");
        System.out.println("Old value of 102 : " + old);
        System.out.println("Map now          : " + students);

        System.out.println("containsKey(101)     : " + students.containsKey(101));
        System.out.println("containsValue(Meena) : " + students.containsValue("Meena"));
        students.putIfAbsent(104, "Kiran");     // adds only if the key is not already there
        students.remove(103);
        System.out.println("After changes    : " + students);
        System.out.println("Size             : " + students.size());

        // Three ways to go through a map
        System.out.println("Keys only:");
        for (Integer k : students.keySet()) {
            System.out.println("  " + k);
        }
        System.out.println("Values only:");
        for (String v : students.values()) {
            System.out.println("  " + v);
        }
        System.out.println("Key and value together:");
        for (Map.Entry<Integer, String> e : students.entrySet()) {
            System.out.println("  " + e.getKey() + " -> " + e.getValue());
        }

        // One null key is allowed in a HashMap
        students.put(null, "Unknown");
        System.out.println("null key allowed : " + students.get(null));

        // Counting words
        String sentence = "java is fun and java is powerful";
        HashMap<String, Integer> count = new HashMap<>();
        for (String word : sentence.split(" ")) {
            count.put(word, count.getOrDefault(word, 0) + 1);
        }
        System.out.println("Word count       : " + count);
    }
}
```

**Output:**

```
Map              : {101=Asha, 102=Ravi, 103=Meena}
get(102)         : Ravi
get(999)         : null   (null means the key is not found)
getOrDefault     : Not found
Old value of 102 : Ravi
Map now          : {101=Asha, 102=Rahul, 103=Meena}
containsKey(101)     : true
containsValue(Meena) : true
After changes    : {101=Asha, 102=Rahul, 104=Kiran}
Size             : 3
Keys only:
  101
  102
  104
Values only:
  Asha
  Rahul
  Kiran
Key and value together:
  101 -> Asha
  102 -> Rahul
  104 -> Kiran
null key allowed : Unknown
Word count       : {java=2, powerful=1, and=1, is=2, fun=1}
```

**Notes:**

1. The order of the output (especially the word count) may be different on your computer.
2. **Three ways to go through a map:** `keySet()` gives only the keys, `values()` gives only the values, and `entrySet()` gives the key and value together. The last one is the most useful.
3. **The word-counting pattern:** for each word, `count.put(word, count.getOrDefault(word, 0) + 1)`. If the word is new, we start from 0. If the word was seen before, we add one to its old count. Learn this pattern. It is used a lot.

### 9.3 TreeMap

**Real-life example:** A dictionary where the words are always in alphabetical order.

**Important points:**

1. Entries are kept **sorted by key** (natural order, or by a Comparator we give).
2. **No null key** (NullPointerException). Null values are allowed.
3. Fast, but a little slower than HashMap (logarithmic).
4. Extra methods like a TreeSet: `firstKey()`, `lastKey()`, `firstEntry()`, `headMap(k)` (keys smaller than k), `tailMap(k)` (k and bigger keys), `floorKey()`, `ceilingKey()` and `descendingMap()`.
5. Keys must be Comparable, or we must give a Comparator (same rule as TreeSet).

```java
import java.util.TreeMap;

public class TreeMapDemo {
    public static void main(String[] args) {

        TreeMap<String, Integer> marks = new TreeMap<>();     // name -> marks
        marks.put("Ravi", 72);
        marks.put("Asha", 85);
        marks.put("Meena", 91);
        marks.put("Kiran", 60);

        System.out.println("Sorted by key   : " + marks);
        System.out.println("firstKey()      : " + marks.firstKey());
        System.out.println("lastKey()       : " + marks.lastKey());
        System.out.println("firstEntry()    : " + marks.firstEntry());
        System.out.println("headMap(Meena)  : " + marks.headMap("Meena"));    // keys smaller than Meena
        System.out.println("tailMap(Meena)  : " + marks.tailMap("Meena"));    // Meena and bigger keys
        System.out.println("ceilingKey(B)   : " + marks.ceilingKey("B"));     // "B" or the next bigger key
        System.out.println("descendingMap   : " + marks.descendingMap());

        // A null key is NOT allowed, but a null value is
        try {
            marks.put(null, 50);
        } catch (NullPointerException e) {
            System.out.println("null key       -> NullPointerException");
        }
        marks.put("Zoya", null);
        System.out.println("null value is allowed : " + marks);
    }
}
```

**Output:**

```
Sorted by key   : {Asha=85, Kiran=60, Meena=91, Ravi=72}
firstKey()      : Asha
lastKey()       : Ravi
firstEntry()    : Asha=85
headMap(Meena)  : {Asha=85, Kiran=60}
tailMap(Meena)  : {Meena=91, Ravi=72}
ceilingKey(B)   : Kiran
descendingMap   : {Ravi=72, Meena=91, Kiran=60, Asha=85}
null key       -> NullPointerException
null value is allowed : {Asha=85, Kiran=60, Meena=91, Ravi=72, Zoya=null}
```

### 9.4 Hashtable

**Real-life example:** The older cousin of HashMap, with a **lock on the door**.

**Important points:**

1. It is an **old (legacy) class** from Java 1.0. Note the spelling: `Hashtable` (small "t").
2. It is **synchronized** (thread-safe), so it is **slower** than HashMap.
3. **No null key and no null value** are allowed.
4. It has old-style ways to go through it: `keys()` and `elements()` give an `Enumeration`.
5. No guaranteed order. (Look at the output below. The order is different from the HashMap with the same data.)

```java
import java.util.Enumeration;
import java.util.Hashtable;

public class HashtableDemo {
    public static void main(String[] args) {

        Hashtable<Integer, String> table = new Hashtable<>();
        table.put(101, "Asha");
        table.put(102, "Ravi");
        table.put(103, "Meena");
        System.out.println("Hashtable        : " + table);
        System.out.println("get(102)         : " + table.get(102));
        System.out.println("containsKey(103) : " + table.containsKey(103));

        // Old-style way to go through a Hashtable: Enumeration
        System.out.println("Using Enumeration:");
        Enumeration<Integer> keys = table.keys();
        while (keys.hasMoreElements()) {
            Integer k = keys.nextElement();
            System.out.println("  " + k + " -> " + table.get(k));
        }

        // Neither null keys nor null values are allowed
        try {
            table.put(null, "Unknown");
        } catch (NullPointerException e) {
            System.out.println("null key   -> NullPointerException");
        }
        try {
            table.put(104, null);
        } catch (NullPointerException e) {
            System.out.println("null value -> NullPointerException");
        }
    }
}
```

**Output:**

```
Hashtable        : {103=Meena, 102=Ravi, 101=Asha}
get(102)         : Ravi
containsKey(103) : true
Using Enumeration:
  103 -> Meena
  102 -> Ravi
  101 -> Asha
null key   -> NullPointerException
null value -> NullPointerException
```

### 9.5 HashMap vs TreeMap vs Hashtable

| Point                      | HashMap     | TreeMap              | Hashtable                         |
| -------------------------- | ----------- | -------------------- | --------------------------------- |
| Order                      | No order    | Sorted by key        | No order                          |
| Null key                   | One allowed | Not allowed          | Not allowed                       |
| Null values                | Allowed     | Allowed              | Not allowed                       |
| Thread-safe (synchronized) | No          | No                   | **Yes**                           |
| Speed                      | Fastest     | Slower (logarithmic) | Slower (locking)                  |
| Since                      | Java 1.2    | Java 1.2             | Java 1.0 (legacy)                 |
| Use when                   | General use | You need keys sorted | Old code that needs thread safety |

------

## 10. Which collection should I use?

| Your need                                             | Choose         |
| ----------------------------------------------------- | -------------- |
| A list where I mostly read items by position          | **ArrayList**  |
| Many adds and removes at the start or end, or a queue | **LinkedList** |
| A list that must be thread-safe in old code           | **Vector**     |
| A last-in, first-out pile                             | **Stack**      |
| Unique items, fastest, order does not matter          | **HashSet**    |
| Unique items, always sorted                           | **TreeSet**    |
| Look up a value quickly by a key                      | **HashMap**    |
| Look up by key, with keys always sorted               | **TreeMap**    |
| Key-value pairs in old code that needs thread safety  | **Hashtable**  |

A simple way to think:

1. Do I need **key and value pairs**? Then use a **Map**.
2. Do I need **no duplicates**? Then use a **Set**.
3. Otherwise use a **List**.
4. Then ask: do I need it **sorted**? Choose the **Tree** version. Do I need **speed** only? Choose the **Hash** version.

------

## 11. Generics in detail

In Section 2 we used generics. Now let us learn how to **write** our own generic classes and methods.

### 11.1 Why generics? (recap)

1. Type safety: mistakes are caught at **compile time**.
2. No casting.
3. One piece of code works for **many types**. Without generics, we would write one `Box` class for String, another for Integer, another for Double, and so on.

### 11.2 Type parameter names

By tradition, we use single capital letters:

| Letter | Meaning                       |
| ------ | ----------------------------- |
| `T`    | Type (any type)               |
| `E`    | Element (used in collections) |
| `K`    | Key                           |
| `V`    | Value                         |
| `N`    | Number                        |

### 11.3 Generic class

**Real-life example:** A **box that is made once but labelled by the customer**: "Box of books", "Box of shoes". The box design is one, but the content type changes.

```java
class Box<T> {
    private T item;
    void set(T item) { this.item = item; }
    T get() { return item; }
}
```

`T` is a placeholder. When we write `Box<String>`, every `T` becomes `String`. When we write `Box<Integer>`, every `T` becomes `Integer`.

A generic class can have more than one type parameter, for example `Pair<K, V>`.

### 11.4 Generic method

A method can have its own type parameter. We write `<T>` **before the return type**.

```java
static <T> void printArray(T[] arr) { ... }
```

This one method prints an array of Integers, Strings, or any other class.

### 11.5 Bounded types

Sometimes we want to **limit** the types that can be used.

1. `<T extends Number>` means T must be `Number` or one of its children (`Integer`, `Double`, and so on). `NumberBox<String>` is a compile error.
2. `<T extends Comparable<T>>` means T must be able to compare itself with another T. We need this when we want to find the bigger of two items.

Here `extends` is used for both classes and interfaces.

### 11.6 Wildcards (the `?` symbol)

**The problem:** A `List<Integer>` is **not** a `List<Number>`, even though Integer is a Number. (If it were allowed, someone could put a Double into a list of Integers through the `List<Number>` reference.) So a method with a parameter `List<Number>` will not accept a `List<Integer>`.

**The solution:** the wildcard `?`.

| Form                     | Meaning                                                      |
| ------------------------ | ------------------------------------------------------------ |
| `List<?>`                | A list of anything                                           |
| `List<? extends Number>` | A list of `Number` or any child (Integer, Double...). Good for **reading**. |
| `List<? super Integer>`  | A list of `Integer` or any parent (Number, Object). Good for **writing** Integers into it. |

```java
import java.util.ArrayList;
import java.util.List;

// A generic class: T is a placeholder for the real type
class Box<T> {
    private T item;

    void set(T item) {
        this.item = item;
    }

    T get() {
        return item;
    }
}

// A generic class with two placeholders
class Pair<K, V> {
    private K key;
    private V value;

    Pair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    K getKey() {
        return key;
    }

    V getValue() {
        return value;
    }

    @Override
    public String toString() {
        return key + " = " + value;
    }
}

// A bounded type: T must be Number or a child of Number (Integer, Double, ...)
class NumberBox<T extends Number> {
    private T num;

    NumberBox(T num) {
        this.num = num;
    }

    double half() {
        return num.doubleValue() / 2;
    }
}

public class GenericsDetail {

    // A generic method: works for an array of any type
    static <T> void printArray(T[] arr) {
        for (T x : arr) {
            System.out.print(x + " ");
        }
        System.out.println();
    }

    // A generic method with a bound: T must be able to compare itself
    static <T extends Comparable<T>> T bigger(T a, T b) {
        return a.compareTo(b) >= 0 ? a : b;
    }

    // A wildcard: accepts a list of Number or of any child of Number
    static double sum(List<? extends Number> list) {
        double total = 0;
        for (Number n : list) {
            total += n.doubleValue();
        }
        return total;
    }

    public static void main(String[] args) {

        Box<String> b1 = new Box<>();
        b1.set("Hello");
        System.out.println("Box of String  : " + b1.get());

        Box<Integer> b2 = new Box<>();
        b2.set(50);
        int value = b2.get();                       // no cast needed
        System.out.println("Box of Integer : " + value);

        Pair<String, Integer> p = new Pair<>("Asha", 85);
        System.out.println("Pair           : " + p);

        Integer[] nums = {1, 2, 3};
        String[] words = {"java", "is", "fun"};
        System.out.print("printArray      : ");
        printArray(nums);
        System.out.print("printArray      : ");
        printArray(words);

        System.out.println("bigger(10, 25)        : " + bigger(10, 25));
        System.out.println("bigger(apple, mango)  : " + bigger("apple", "mango"));

        NumberBox<Integer> nb = new NumberBox<>(7);
        System.out.println("NumberBox half : " + nb.half());
        // NumberBox<String> bad = new NumberBox<>("x");   // ERROR: String is not a Number

        List<Integer> ints = new ArrayList<>();
        ints.add(10);
        ints.add(20);
        List<Double> decimals = new ArrayList<>();
        decimals.add(1.5);
        decimals.add(2.5);
        System.out.println("sum of ints     : " + sum(ints));
        System.out.println("sum of decimals : " + sum(decimals));
    }
}
```

**Output:**

```
Box of String  : Hello
Box of Integer : 50
Pair           : Asha = 85
printArray      : 1 2 3 
printArray      : java is fun 
bigger(10, 25)        : 25
bigger(apple, mango)  : mango
NumberBox half : 3.5
sum of ints     : 30.0
sum of decimals : 4.0
```

### 11.7 Important points about generics

1. Generics work **only with objects**. Use `Integer`, not `int`.
2. Generics are checked **at compile time**. After compiling, the `<T>` information is removed (this is called **type erasure**), and Java inserts the casts for us. So generics do not make the program slower.
3. The same code can work for many types, which means **less repeated code**.

------

## 12. A mini program that uses everything

This program keeps student records. It uses a **List** to store the students, a **Comparator** to sort them, and a **Map** (with a List inside it) to group the students by department.

```java
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;

class Student {
    String name;
    String dept;
    int marks;

    Student(String name, String dept, int marks) {
        this.name = name;
        this.dept = dept;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return name + "(" + marks + ")";
    }
}

class ByMarksHighFirst implements Comparator<Student> {
    @Override
    public int compare(Student a, Student b) {
        return Integer.compare(b.marks, a.marks);
    }
}

public class StudentRecords {
    public static void main(String[] args) {

        // 1. A List keeps all the students
        ArrayList<Student> all = new ArrayList<>();
        all.add(new Student("Asha", "CSE", 85));
        all.add(new Student("Ravi", "ECE", 72));
        all.add(new Student("Meena", "CSE", 91));
        all.add(new Student("Kiran", "ECE", 88));
        all.add(new Student("Sita", "CSE", 67));

        // 2. Sort the list by marks, highest first
        Collections.sort(all, new ByMarksHighFirst());
        System.out.println("Rank list : " + all);

        // 3. The topper
        Student topper = Collections.max(all, new Comparator<Student>() {
            @Override
            public int compare(Student a, Student b) {
                return Integer.compare(a.marks, b.marks);
            }
        });
        System.out.println("Topper    : " + topper);

        // 4. A Map groups the students by department (department -> list of students)
        TreeMap<String, ArrayList<Student>> byDept = new TreeMap<>();
        for (Student s : all) {
            if (!byDept.containsKey(s.dept)) {
                byDept.put(s.dept, new ArrayList<Student>());
            }
            byDept.get(s.dept).add(s);
        }

        // 5. Print each department with its average marks
        for (Map.Entry<String, ArrayList<Student>> e : byDept.entrySet()) {
            int total = 0;
            for (Student s : e.getValue()) {
                total += s.marks;
            }
            double average = (double) total / e.getValue().size();
            System.out.println(e.getKey() + " : " + e.getValue() + "   average = " + average);
        }
    }
}
```

**Output:**

```
Rank list : [Meena(91), Kiran(88), Asha(85), Ravi(72), Sita(67)]
Topper    : Meena(91)
CSE : [Meena(91), Asha(85), Sita(67)]   average = 81.0
ECE : [Kiran(88), Ravi(72)]   average = 80.0
```

**Walk through the program:**

1. `ArrayList<Student>` stores all the students.
2. `Collections.sort(all, new ByMarksHighFirst())` makes the rank list.
3. `Collections.max(...)` finds the topper. (Here the Comparator is written as an anonymous class.)
4. `TreeMap<String, ArrayList<Student>>` is a map from a **department name** to a **list of students**. For each student, we check if the department is already a key. If not, we add the key with an empty list. Then we add the student to that department's list.
5. We use a TreeMap, so the departments are printed in sorted order.

------

## 13. Revision points

1. A **data structure** is a way to store and organise data. The **Collections Framework** gives us ready-made ones in `java.util`.
2. Collections store **objects only**. Use wrapper classes (`Integer`, not `int`). Autoboxing converts automatically.
3. **Generics** (`<T>`) give type safety at compile time and remove casting.
4. **List:** ordered, has positions, allows duplicates. **Set:** no duplicates. **Map:** key-value pairs, unique keys.
5. **Iterator** (`hasNext`, `next`, `remove`) walks through any collection. Never remove from a collection inside a for-each loop. Use `it.remove()`.
6. **ArrayList:** resizable array, fast `get`, slow insert in the middle. **LinkedList:** nodes with links, fast at the ends, slow `get(index)`, also a queue. **Vector:** like ArrayList but synchronized and legacy, capacity doubles.
7. **Stack** (child of Vector) is last in, first out. **Queue** (LinkedList) is first in, first out.
8. **HashSet** uses `hashCode()` and `equals()`. For our own classes, override **both** together. No order, one null allowed.
9. **TreeSet** is sorted, uses `compareTo()` or `compare()` to find duplicates, no null.
10. **Comparable** (`compareTo`, inside the class, one order). **Comparator** (`compare`, separate class, many orders).
11. **HashMap:** no order, one null key, many null values, not synchronized. **TreeMap:** sorted by key, no null key. **Hashtable:** legacy, synchronized, no null key and no null value.
12. `put()` with an existing key replaces the old value.
13. Generic class: `class Box<T>`. Generic method: `<T> void print(T[] a)`. Bound: `<T extends Number>`. Wildcard: `List<? extends Number>`.

**Master comparison table**

| Class      | Family         | Order           | Duplicates            | Null                             | Thread-safe |
| ---------- | -------------- | --------------- | --------------------- | -------------------------------- | ----------- |
| ArrayList  | List           | Insertion order | Yes                   | Yes                              | No          |
| LinkedList | List and Queue | Insertion order | Yes                   | Yes                              | No          |
| Vector     | List           | Insertion order | Yes                   | Yes                              | Yes         |
| HashSet    | Set            | No order        | No                    | One null                         | No          |
| TreeSet    | Set            | Sorted          | No                    | No                               | No          |
| HashMap    | Map            | No order        | Keys: no. Values: yes | One null key, null values        | No          |
| TreeMap    | Map            | Sorted by key   | Keys: no. Values: yes | No null key, null values allowed | No          |
| Hashtable  | Map            | No order        | Keys: no. Values: yes | No null key, no null values      | Yes         |

**Common mistakes**

1. Writing `ArrayList<int>`. Use `ArrayList<Integer>`.
2. Using `remove(int)` and `remove(Object)` in an `Integer` list without knowing the difference.
3. Removing items inside a for-each loop.
4. Putting our own objects in a HashSet or as HashMap keys without `equals()` and `hashCode()`.
5. Overriding only one of `equals()` and `hashCode()`.
6. Adding a non-Comparable object to a TreeSet or a TreeMap key without a Comparator.
7. A TreeSet comparison that gives 0 for different objects, which silently drops items.
8. Depending on the order of a HashSet or HashMap.
9. Using `get(i)` in a loop on a very big LinkedList (it is slow).

------

## 14. Practice questions

### A. Theory

1. What is the Collections Framework? Why do we need it?
2. Why can an array not be used in every situation? Give two reasons.
3. What is autoboxing? Why do collections need wrapper classes?
4. What are generics? Give two benefits.
5. Differentiate between List, Set and Map.
6. What is the difference between ArrayList and LinkedList? When will you use each?
7. Differentiate between ArrayList and Vector.
8. What is an Iterator? Why should we not remove items inside a for-each loop?
9. How does a HashSet find duplicates? Why do we override `equals()` and `hashCode()` together?
10. Differentiate between HashSet and TreeSet.
11. Differentiate between Comparable and Comparator.
12. Differentiate between HashMap, TreeMap and Hashtable.
13. What happens when you call `put()` with a key that is already in a HashMap?
14. What is a bounded type? What is a wildcard? Give one example each.

### B. Find the output

**B1.**

```java
ArrayList<Integer> list = new ArrayList<>();
list.add(5);
list.add(10);
list.add(15);
list.remove(1);
System.out.println(list);
```

**B2.**

```java
HashSet<String> set = new HashSet<>();
System.out.println(set.add("A"));
System.out.println(set.add("B"));
System.out.println(set.add("A"));
System.out.println(set.size());
```

**B3.**

```java
TreeSet<Integer> set = new TreeSet<>();
set.add(50);
set.add(20);
set.add(40);
set.add(20);
System.out.println(set);
System.out.println(set.first() + " " + set.last());
```

**B4.**

```java
HashMap<String, Integer> map = new HashMap<>();
map.put("A", 1);
map.put("B", 2);
map.put("A", 3);
System.out.println(map.get("A"));
System.out.println(map.size());
```

**B5.**

```java
LinkedList<String> q = new LinkedList<>();
q.add("X");
q.add("Y");
q.addFirst("Z");
System.out.println(q.poll());
System.out.println(q);
```

**B6.**

```java
TreeMap<Integer, String> m = new TreeMap<>();
m.put(30, "C");
m.put(10, "A");
m.put(20, "B");
System.out.println(m.firstKey() + " " + m.get(20));
```

**B7.**

```java
Hashtable<String, String> h = new Hashtable<>();
h.put("a", "apple");
h.put("b", null);
System.out.println(h.size());
```

### C. Find the error

Each of these has one mistake. Find it and fix it.

**C1.** `ArrayList<int> list = new ArrayList<>();`

**C2.**

```java
ArrayList<String> names = new ArrayList<>();
names.add(25);
```

**C3.**

```java
for (String n : names) {
    if (n.startsWith("A")) {
        names.remove(n);
    }
}
```

**C4.** A class `Student` does not implement `Comparable`. We write:

```java
TreeSet<Student> set = new TreeSet<>();
set.add(new Student("Asha", 85));
```

**C5.** A class `Student` has an `equals()` method that compares roll numbers, but no `hashCode()` method. We add two students with the same roll number into a `HashSet<Student>`, and sometimes both are kept.

### D. Lab exercises

1. Make an `ArrayList` of 5 city names. Add one more city, insert one at position 2, remove one, and print the list with a for-each loop. Print the size.
2. Read 10 integers using `Scanner` into an `ArrayList<Integer>`. Print the largest, the smallest, the sum, the list in sorted order and the list in reverse order (use the `Collections` class).
3. Take a list of names that has duplicates. Remove the duplicates using a `HashSet`. Then print the names in alphabetical order using a `TreeSet`.
4. Two lists have the names of students who joined the Python club and the Java club. Print the students who joined **both**, **either**, and **only Java**.
5. Read a word and count how many times each character appears, using a `HashMap<Character, Integer>`.
6. Make a phone book using a `HashMap<String, String>` (name to number). Add options to add, search, delete and display all contacts. Display all contacts in sorted order using a `TreeMap`.
7. Make a `Student` class (name, marks). Store 5 students in an `ArrayList`. Sort them by marks (highest first) using a `Comparator`. Then sort them by name using `Comparable`.
8. Use a `LinkedList` as a queue to simulate a ticket counter. Add 5 people, serve them one by one using `poll()`, and print the line after each step.
9. **Challenge:** Check if the brackets in a string like `{[()]}` are balanced, using a `Stack<Character>`.

### E. Answers (for Sections B and C)

**B1.** `[5, 15]` (`remove(1)` removes the item at position 1, which is 10)

**B2.** `true`, `true`, `false`, `2` (each on a new line)

**B3.** `[20, 40, 50]`, then `20 50`

**B4.** `3`, then `2` (the second `put` with key A replaced the value)

**B5.** `Z`, then `[X, Y]`

**B6.** `10 B`

**B7.** A `NullPointerException` is thrown (a Hashtable does not allow null values)

**C1.** A primitive type cannot be used. Write `ArrayList<Integer>`.

**C2.** An `int` cannot be added to a list of Strings. This is a compile-time error. Write `names.add("25");` or use `ArrayList<Integer>`.

**C3.** Removing inside a for-each loop causes a `ConcurrentModificationException`. Use an `Iterator` and `it.remove()`.

**C4.** `Student` is not `Comparable`, so a `ClassCastException` is thrown. Make `Student` implement `Comparable<Student>`, or give a `Comparator` to the `TreeSet`.

**C5.** `equals()` and `hashCode()` must be overridden **together**. Without `hashCode()`, equal students can land in different buckets, and the set never compares them.

------

## 15. What comes in Part 2

Part 2 covers the last topic of Unit V: **creating and running an executable JAR (Java ARchive) file**. This lets us pack a whole Java program into one file and run it with a single command.