# Collections Quick Comparison: List, Set, Map, Queue, Stack

Helper notes for Unit V. Use these after the main Part 1 notes.

**Short answer:** the methods are NOT all the same as ArrayList. Every Collection shares a few common methods, but each structure has its own methods for adding and removing.

------

## 1. List vs Set vs Map

**List**

- Keeps the order you inserted.
- Allows duplicates.
- Every element has an index (position 0, 1, 2...).
- Example: ArrayList, LinkedList, Vector.

**Set**

- Does not allow duplicates.
- Has no index, so there is no `get(2)`.
- Example: HashSet (no order), TreeSet (sorted).

**Map**

- Stores key-value pairs, like roll number -> name.
- Keys must be unique. Values can repeat.
- If you `put` an existing key again, the old value is replaced.
- A Map is not a Collection, so it has no `add()`. It uses `put()`.
- Example: HashMap (no order), TreeMap (sorted by key).

**One-line memory trick**

- List = "a line of items, I can ask by position"
- Set = "a bag of unique items"
- Map = "a dictionary: look up by key"

------

## 2. Queue and Stack

Both are about the order of removal.

- **Queue** is first in, first out (FIFO), like a ticket line.
- **Stack** is last in, first out (LIFO), like a pile of plates.

------

## 3. Differences between the structures

| Structure          | Order               | Duplicates          | Special point                              |
| ------------------ | ------------------- | ------------------- | ------------------------------------------ |
| ArrayList          | insertion order     | yes                 | access by index                            |
| HashSet            | no fixed order      | no                  | fastest for "is it present?"               |
| TreeSet            | sorted              | no                  | has `first()` and `last()`                 |
| HashMap            | no fixed order      | keys no, values yes | allows one null key                        |
| TreeMap            | sorted by key       | keys no, values yes | has `firstKey()`, `lastKey()`; no null key |
| Queue (LinkedList) | first in, first out | yes                 | works at both ends                         |
| Stack              | last in, first out  | yes                 | only the top is used                       |

------

## 4. Add, remove and traverse

| Structure             | Add                                     | Remove                            | Traverse                                   |
| --------------------- | --------------------------------------- | --------------------------------- | ------------------------------------------ |
| **ArrayList**         | `add(e)`, `add(index, e)`               | `remove(index)`, `remove(object)` | for loop with `get(i)`, for-each, Iterator |
| **HashSet / TreeSet** | `add(e)` (returns `false` if duplicate) | `remove(object)` only             | for-each, Iterator only                    |
| **HashMap / TreeMap** | `put(key, value)`                       | `remove(key)`                     | `keySet()`, `values()`, `entrySet()`       |
| **Queue**             | `add(e)` or `offer(e)`                  | `poll()` or `remove()`            | for-each, Iterator                         |
| **Stack**             | `push(e)`                               | `pop()`                           | for-each, Iterator                         |

For reading without removing:

- ArrayList uses `get(i)`.
- Map uses `get(key)`.
- Queue and Stack use `peek()`.

------

## 5. Is it the same as ArrayList?

Only partly.

- **Same for all Collections** (List, Set, Queue, Stack):
  - `add()`, `remove(object)`, `size()`, `isEmpty()`, `contains()`, `clear()`
  - the for-each loop and the Iterator
- **Only for List (ArrayList):** `get(i)`, `set(i, e)`, `add(index, e)`, `remove(index)`.
  - A Set cannot do these, because it has no positions.
  - So you cannot use a normal `for (i = 0; ...)` loop on a Set.
- **Map is different from all of them.** It has `put` and `get(key)`, and you traverse it in three ways: keys, values or pairs.
- **Queue and Stack** use their own names: `offer/poll/peek` and `push/pop/peek`.

------

## 6. Things that confuse students

These were checked by running the program in Section 7.

1. **`remove(0)` and `remove("Ravi")` on an ArrayList do different things.** The first removes by position and the second removes by value.
2. **`set.add()` returns true or false.** `true` means the element was added. `false` means it was a duplicate and was refused.
3. **Queue has two ways to remove, and they behave differently on an empty queue.**
   - `poll()` and `peek()` return `null`.
   - `remove()` throws `NoSuchElementException`.
   - Use `poll()` and `peek()` when the queue may be empty.
4. **Stack has a trap.**
   - The for-each loop prints `A B C`, which is bottom to top.
   - `pop()` gives `C B A`, which is top to bottom.
   - So never use a for-each loop to show the "pop order" of a Stack.
   - `pop()` on an empty stack throws `EmptyStackException`.
5. **Stack is an old class.** It is built on Vector, so it also has list methods like `get(i)`. Real projects use `ArrayDeque` instead. For the syllabus, teach `Stack` with `push`, `pop` and `peek` only.
6. **Putting an existing key in a Map replaces the value.** It does not create a second entry. In the demo, `Ravi=64` became `Ravi=70`.

------

## 7. Demo program: add, remove and traverse on every structure

Save as `MethodsDemo.java`, then run:

```java
javac MethodsDemo.java
java MethodsDemo
import java.util.*;

public class MethodsDemo {
    public static void main(String[] args) {

        System.out.println("===== LIST (ArrayList) =====");
        List<String> list = new ArrayList<>();
        list.add("Asha"); list.add("Ravi"); list.add("Asha");   // duplicate allowed
        list.add(1, "Meena");                                   // add at index 1
        System.out.println(list);
        System.out.println("get(2) = " + list.get(2));
        list.remove(0);                // remove by index
        list.remove("Ravi");           // remove by value
        System.out.println(list);
        for (int i = 0; i < list.size(); i++) System.out.print(list.get(i) + " ");
        System.out.println();

        System.out.println("\n===== SET (HashSet, TreeSet) =====");
        Set<String> hs = new HashSet<>();
        System.out.println("add Ravi  -> " + hs.add("Ravi"));
        System.out.println("add Asha  -> " + hs.add("Asha"));
        System.out.println("add Ravi  -> " + hs.add("Ravi") + "   (duplicate refused)");
        TreeSet<String> ts = new TreeSet<>(Arrays.asList("Ravi", "Asha", "Meena", "Karan"));
        System.out.println("TreeSet = " + ts + "  first=" + ts.first() + "  last=" + ts.last());
        ts.remove("Meena");            // remove by value only, no index
        for (String s : ts) System.out.print(s + " ");
        System.out.println();

        System.out.println("\n===== MAP (HashMap, TreeMap) =====");
        TreeMap<String, Integer> map = new TreeMap<>();
        map.put("Ravi", 64); map.put("Asha", 78); map.put("Meena", 91);
        map.put("Ravi", 70);           // same key: value is REPLACED
        System.out.println(map + "  get(Asha)=" + map.get("Asha"));
        map.remove("Meena");           // remove by key
        for (String k : map.keySet())   System.out.println("key   : " + k);
        for (Integer v : map.values())  System.out.println("value : " + v);
        for (Map.Entry<String,Integer> e : map.entrySet())
            System.out.println("pair  : " + e.getKey() + " = " + e.getValue());
        System.out.println("firstKey=" + map.firstKey() + " lastKey=" + map.lastKey());

        System.out.println("\n===== QUEUE (LinkedList) =====");
        Queue<String> q = new LinkedList<>();
        q.add("T1"); q.add("T2"); q.offer("T3");
        System.out.println(q + "  peek=" + q.peek());
        System.out.println("poll -> " + q.poll() + "   queue now " + q);
        for (String s : q) System.out.print(s + " ");
        System.out.println();
        Queue<String> empty = new LinkedList<>();
        System.out.println("poll on empty -> " + empty.poll() + "  peek on empty -> " + empty.peek());
        try { empty.remove(); } catch (NoSuchElementException e) { System.out.println("remove() on empty -> NoSuchElementException"); }

        System.out.println("\n===== STACK =====");
        Stack<String> st = new Stack<>();
        st.push("A"); st.push("B"); st.push("C");
        System.out.println(st + "  peek=" + st.peek());
        System.out.print("for-each order : ");
        for (String s : st) System.out.print(s + " ");
        System.out.println("  (bottom to top!)");
        System.out.print("pop order      : ");
        while (!st.isEmpty()) System.out.print(st.pop() + " ");
        System.out.println("  (top to bottom)");
        try { st.pop(); } catch (EmptyStackException e) { System.out.println("pop() on empty -> EmptyStackException"); }
    }
}
```

### Output (from a real run)

```
===== LIST (ArrayList) =====
[Asha, Meena, Ravi, Asha]
get(2) = Ravi
[Meena, Asha]
Meena Asha 

===== SET (HashSet, TreeSet) =====
add Ravi  -> true
add Asha  -> true
add Ravi  -> false   (duplicate refused)
TreeSet = [Asha, Karan, Meena, Ravi]  first=Asha  last=Ravi
Asha Karan Ravi 

===== MAP (HashMap, TreeMap) =====
{Asha=78, Meena=91, Ravi=70}  get(Asha)=78
key   : Asha
key   : Ravi
value : 78
value : 70
pair  : Asha = 78
pair  : Ravi = 70
firstKey=Asha lastKey=Ravi

===== QUEUE (LinkedList) =====
[T1, T2, T3]  peek=T1
poll -> T1   queue now [T2, T3]
T2 T3 
poll on empty -> null  peek on empty -> null
remove() on empty -> NoSuchElementException

===== STACK =====
[A, B, C]  peek=C
for-each order : A B C   (bottom to top!)
pop order      : C B A   (top to bottom)
pop() on empty -> EmptyStackException
```

Read the output next to the code. Each section of the program matches one block of output.

------

## 8. More operations we do in practice

Sections 3 and 4 gave the basic add, remove and traverse. This section covers the other operations that come up often. Every row below was run in the program in Section 9.

### 8.1 Methods that work on every Collection (List, Set, Queue, Stack)

| Method                    | What it does                                                 |
| ------------------------- | ------------------------------------------------------------ |
| `size()`                  | number of elements                                           |
| `isEmpty()`               | true if there are no elements                                |
| `contains(x)`             | true if x is present                                         |
| `clear()`                 | remove everything                                            |
| `addAll(other)`           | add all elements of another collection                       |
| `removeAll(other)`        | remove every element that is also in the other collection    |
| `retainAll(other)`        | keep only the elements that are also in the other collection |
| `containsAll(other)`      | true if all elements of the other collection are present     |
| `toArray(new Integer[0])` | copy into an array                                           |
| `iterator()`              | gives an Iterator; `it.remove()` removes safely while looping |

A Map has its own `size()`, `isEmpty()` and `clear()`, but `contains` is split into `containsKey()` and `containsValue()`.

### 8.2 ArrayList: extra operations

| Job                  | Method                                           | Note                                             |
| -------------------- | ------------------------------------------------ | ------------------------------------------------ |
| Change a value       | `set(index, value)`                              | replaces, does not shift                         |
| Find position        | `indexOf(x)`                                     | returns -1 if not found                          |
| Sort                 | `Collections.sort(list)`                         | smallest first                                   |
| Reverse              | `Collections.reverse(list)`                      |                                                  |
| Biggest / smallest   | `Collections.max(list)`, `Collections.min(list)` |                                                  |
| Part of the list     | `subList(from, to)`                              | `to` is NOT included                             |
| Count a value        | `Collections.frequency(list, x)`                 | how many times x appears                         |
| Remove while looping | `Iterator.remove()`                              | never use `list.remove()` inside a for-each loop |

### 8.3 LinkedList: work at both ends

| Job                     | Method                          |
| ----------------------- | ------------------------------- |
| Add at the start        | `addFirst(e)`                   |
| Add at the end          | `addLast(e)`                    |
| Read the first / last   | `getFirst()`, `getLast()`       |
| Remove the first / last | `removeFirst()`, `removeLast()` |

`Vector` has the same methods as ArrayList. The difference is that Vector is old and synchronized (thread-safe, but slower).

### 8.4 HashMap: the everyday operations

| Job                      | Method                               | Note                                 |
| ------------------------ | ------------------------------------ | ------------------------------------ |
| Add or update            | `put(key, value)`                    | same key replaces the value          |
| Read                     | `get(key)`                           | returns `null` if the key is missing |
| Read with a safe default | `getOrDefault(key, 0)`               | no null problem                      |
| Is the key present?      | `containsKey(key)`                   |                                      |
| Is the value present?    | `containsValue(value)`               | slower, looks at every value         |
| Add only if missing      | `putIfAbsent(key, value)`            | does not change an existing key      |
| Remove                   | `remove(key)`                        |                                      |
| Number of pairs          | `size()`                             |                                      |
| Traverse                 | `entrySet()`, `keySet()`, `values()` |                                      |

**The most common pattern is counting:**

```java
count.put(w, count.getOrDefault(w, 0) + 1);
```

Read it as: "take the old count (or 0 if new), add 1, and put it back."

### 8.5 HashMap vs TreeMap vs Hashtable

|               | HashMap        | TreeMap                              | Hashtable                          |
| ------------- | -------------- | ------------------------------------ | ---------------------------------- |
| Order of keys | no fixed order | sorted                               | no fixed order                     |
| Null key      | one allowed    | not allowed                          | not allowed (NullPointerException) |
| Null value    | allowed        | allowed                              | not allowed                        |
| Thread-safe   | no             | no                                   | yes (old, slower)                  |
| Use when      | normal lookup  | you need sorted keys or range search | only in old code                   |

### 8.6 Set operations (like school Venn diagrams)

| Operation              | Code                        | Result in the demo  |
| ---------------------- | --------------------------- | ------------------- |
| Union (A or B)         | copy A, then `addAll(B)`    | all names from both |
| Intersection (A and B) | copy A, then `retainAll(B)` | only common names   |
| Difference (A minus B) | copy A, then `removeAll(B)` | names only in A     |
| Is B inside A?         | `a.containsAll(b)`          | true or false       |

Always make a **copy** of A first (`new TreeSet<>(a)`). These methods change the set they are called on.

**Remove duplicates from a list:** put the list into a Set, then back into a list. `LinkedHashSet` keeps the first-seen order.

### 8.7 TreeSet and TreeMap: search near a value

Only the sorted structures can do this.

| Method                     | Meaning (example set 10, 20, 30, 40, 50, value 25) |
| -------------------------- | -------------------------------------------------- |
| `floor(25)`                | biggest value that is 25 or less, gives 20         |
| `ceiling(25)`              | smallest value that is 25 or more, gives 30        |
| `lower(20)` / `higher(20)` | strictly smaller / strictly bigger, gives 10 / 30  |
| `headSet(30)`              | all values smaller than 30                         |
| `tailSet(30)`              | 30 and all bigger values                           |
| `pollFirst()`              | remove and return the smallest                     |

TreeMap has the same idea for keys: `floorKey`, `ceilingKey`, `floorEntry`, `firstEntry`, `lastEntry`, `headMap`, `tailMap`, `descendingMap`.

**A real use:** a grade table `40=D, 60=C, 75=B, 90=A`. For marks 82, `floorEntry(82)` gives `75=B`. No long if-else chain is needed.

### 8.8 PriorityQueue and ArrayDeque

- **PriorityQueue:** a queue where the **smallest** value always comes out first, whatever order you added them in. Printing the queue directly does not show sorted order, so use `poll()` to take elements out one by one.
- **ArrayDeque:** can work as a Stack (`push`, `pop`, `peek`) or as a Queue (`offer`, `poll`). It is the modern replacement for `Stack`.

### 8.9 Summary: which operation for which job

| I want to...                           | Use                      |
| -------------------------------------- | ------------------------ |
| Change one value in a list             | `list.set(i, v)`         |
| Find where something is                | `list.indexOf(x)`        |
| Sort a list                            | `Collections.sort(list)` |
| Remove items while looping             | `Iterator.remove()`      |
| Count how many times each thing comes  | HashMap + `getOrDefault` |
| Check if a key exists                  | `containsKey`            |
| Common items of two groups             | `retainAll`              |
| Items only in one group                | `removeAll`              |
| Remove duplicates                      | put the list in a Set    |
| Find the nearest value (grades, slabs) | TreeMap `floorEntry`     |
| Always take the smallest first         | PriorityQueue            |
| Add / remove at both ends              | LinkedList or ArrayDeque |

------

## 9. Demo program 2: the extra operations

Save as `MoreOps.java`, then run:

```Java
javac MoreOps.java
java MoreOps
import java.util.*;

public class MoreOps {
    public static void main(String[] args) {

        // ---------------------------------------------------------
        System.out.println("===== 1. ARRAYLIST: update, search, sort, remove safely =====");
        List<Integer> marks = new ArrayList<>(Arrays.asList(78, 64, 91, 55, 88, 64));
        System.out.println("start         : " + marks);
        marks.set(1, 66);                                   // update by index
        System.out.println("set(1, 66)    : " + marks);
        System.out.println("indexOf(91)   : " + marks.indexOf(91));
        System.out.println("indexOf(100)  : " + marks.indexOf(100) + "   (-1 means not found)");
        System.out.println("contains(55)  : " + marks.contains(55));
        Collections.sort(marks);
        System.out.println("sorted        : " + marks);
        Collections.reverse(marks);
        System.out.println("reversed      : " + marks);
        System.out.println("max / min     : " + Collections.max(marks) + " / " + Collections.min(marks));
        System.out.println("subList(1, 4) : " + marks.subList(1, 4) + "   (index 1 to 3)");
        // remove while looping: use Iterator.remove(), never list.remove() inside for-each
        Iterator<Integer> it = marks.iterator();
        while (it.hasNext()) {
            if (it.next() < 60) {
                it.remove();
            }
        }
        System.out.println("remove <60    : " + marks);
        System.out.println("size / empty  : " + marks.size() + " / " + marks.isEmpty());
        Integer[] arr = marks.toArray(new Integer[0]);      // list -> array
        System.out.println("toArray length: " + arr.length);
        marks.clear();
        System.out.println("after clear   : " + marks + "  isEmpty=" + marks.isEmpty());
        System.out.println("frequency     : " + Collections.frequency(
                Arrays.asList("a", "b", "a", "c", "a"), "a") + "   (how many times 'a' came)");

        // ---------------------------------------------------------
        System.out.println();
        System.out.println("===== 2. LINKEDLIST: work at both ends =====");
        LinkedList<String> ll = new LinkedList<>();
        ll.add("B"); ll.add("C");
        ll.addFirst("A");                                   // add at the start
        ll.addLast("D");                                    // add at the end
        System.out.println("list          : " + ll);
        System.out.println("getFirst/Last : " + ll.getFirst() + " / " + ll.getLast());
        System.out.println("removeFirst   : " + ll.removeFirst());
        System.out.println("removeLast    : " + ll.removeLast());
        System.out.println("list now      : " + ll);

        // ---------------------------------------------------------
        System.out.println();
        System.out.println("===== 3. HASHMAP: the everyday operations =====");
        Map<String, Integer> stock = new HashMap<>();
        stock.put("pen", 10);
        stock.put("book", 5);
        stock.put("bag", 2);
        System.out.println("map                 : " + stock + "   (order not guaranteed)");
        System.out.println("get(\"pen\")          : " + stock.get("pen"));
        System.out.println("get(\"pencil\")       : " + stock.get("pencil") + "   (missing key gives null)");
        System.out.println("getOrDefault        : " + stock.getOrDefault("pencil", 0));
        System.out.println("containsKey(book)   : " + stock.containsKey("book"));
        System.out.println("containsValue(2)    : " + stock.containsValue(2));
        stock.put("pen", 25);                               // update: same key replaces value
        System.out.println("put(pen, 25)        : " + stock.get("pen"));
        stock.putIfAbsent("pen", 99);                       // pen exists, so nothing changes
        stock.putIfAbsent("ruler", 7);                      // ruler is new, so it is added
        System.out.println("after putIfAbsent   : pen=" + stock.get("pen") + ", ruler=" + stock.get("ruler"));
        stock.remove("bag");
        System.out.println("after remove(bag)   : " + stock + "  size=" + stock.size());

        // counting with a map (the most common HashMap job)
        String[] words = {"java", "is", "java", "fun", "java", "is"};
        Map<String, Integer> count = new HashMap<>();
        for (String w : words) {
            count.put(w, count.getOrDefault(w, 0) + 1);
        }
        System.out.println("word count          : " + count);

        System.out.println("-- traverse with entrySet --");
        for (Map.Entry<String, Integer> e : count.entrySet()) {
            System.out.println(e.getKey() + " = " + e.getValue());
        }

        // ---------------------------------------------------------
        System.out.println();
        System.out.println("===== 4. HASHMAP vs HASHTABLE: null handling =====");
        Map<String, Integer> hm = new HashMap<>();
        hm.put(null, 1);                                    // allowed: one null key
        hm.put("x", null);                                  // allowed: null value
        System.out.println("HashMap with nulls  : " + hm);
        Map<String, Integer> ht = new Hashtable<>();
        try {
            ht.put(null, 1);
        } catch (NullPointerException e) {
            System.out.println("Hashtable put(null,1): NullPointerException");
        }

        // ---------------------------------------------------------
        System.out.println();
        System.out.println("===== 5. SET OPERATIONS (union, intersection, difference) =====");
        Set<String> a = new TreeSet<>(Arrays.asList("Asha", "Ravi", "Meena", "Karan"));
        Set<String> b = new TreeSet<>(Arrays.asList("Ravi", "Divya", "Karan", "Imran"));
        System.out.println("A                   : " + a);
        System.out.println("B                   : " + b);
        Set<String> union = new TreeSet<>(a);
        union.addAll(b);
        System.out.println("A union B           : " + union);
        Set<String> common = new TreeSet<>(a);
        common.retainAll(b);
        System.out.println("A intersection B    : " + common);
        Set<String> onlyA = new TreeSet<>(a);
        onlyA.removeAll(b);
        System.out.println("A minus B           : " + onlyA);
        System.out.println("A containsAll [Asha, Ravi]: " + a.containsAll(Arrays.asList("Asha", "Ravi")));

        // remove duplicates from a list by passing it into a Set
        List<String> withDup = Arrays.asList("x", "y", "x", "z", "y");
        Set<String> unique = new LinkedHashSet<>(withDup);  // LinkedHashSet keeps first-seen order
        System.out.println("list with duplicates: " + withDup);
        System.out.println("duplicates removed  : " + new ArrayList<>(unique));

        // ---------------------------------------------------------
        System.out.println();
        System.out.println("===== 6. TREESET: search near a value =====");
        TreeSet<Integer> ts = new TreeSet<>(Arrays.asList(10, 20, 30, 40, 50));
        System.out.println("set                 : " + ts);
        System.out.println("floor(25)           : " + ts.floor(25) + "   (biggest value <= 25)");
        System.out.println("ceiling(25)         : " + ts.ceiling(25) + "   (smallest value >= 25)");
        System.out.println("lower(20)/higher(20): " + ts.lower(20) + " / " + ts.higher(20));
        System.out.println("headSet(30)         : " + ts.headSet(30) + "   (smaller than 30)");
        System.out.println("tailSet(30)         : " + ts.tailSet(30) + "   (30 and bigger)");
        System.out.println("pollFirst()         : " + ts.pollFirst() + "   set now " + ts);

        // ---------------------------------------------------------
        System.out.println();
        System.out.println("===== 7. TREEMAP: a real use, marks -> grade =====");
        TreeMap<Integer, String> grades = new TreeMap<>();
        grades.put(40, "D");
        grades.put(60, "C");
        grades.put(75, "B");
        grades.put(90, "A");
        int myMarks = 82;
        System.out.println("grade for " + myMarks + "       : " + grades.floorEntry(myMarks).getValue()
                + "   (floorEntry finds band starting at " + grades.floorKey(myMarks) + ")");
        System.out.println("next band up        : " + grades.ceilingKey(myMarks));
        System.out.println("firstEntry/lastEntry: " + grades.firstEntry() + " / " + grades.lastEntry());
        System.out.println("headMap(75)         : " + grades.headMap(75) + "   (keys below 75)");
        System.out.println("tailMap(75)         : " + grades.tailMap(75) + "   (75 and above)");
        System.out.println("descendingMap       : " + grades.descendingMap());

        // ---------------------------------------------------------
        System.out.println();
        System.out.println("===== 8. PRIORITYQUEUE and ARRAYDEQUE =====");
        Queue<Integer> pq = new PriorityQueue<>();          // smallest comes out first
        pq.add(40); pq.add(10); pq.add(30); pq.add(20);
        System.out.print("PriorityQueue poll order: ");
        while (!pq.isEmpty()) {
            System.out.print(pq.poll() + " ");
        }
        System.out.println();
        Deque<String> dq = new ArrayDeque<>();              // modern replacement for Stack
        dq.push("A"); dq.push("B"); dq.push("C");
        System.out.println("ArrayDeque as stack : peek=" + dq.peek() + ", pop=" + dq.pop() + ", left " + dq);
        Deque<String> line = new ArrayDeque<>();            // the same class can be a queue
        line.offer("T1"); line.offer("T2");
        System.out.println("ArrayDeque as queue : poll=" + line.poll() + ", left " + line);
    }
}
```

### Output (from a real run)

```
===== 1. ARRAYLIST: update, search, sort, remove safely =====
start         : [78, 64, 91, 55, 88, 64]
set(1, 66)    : [78, 66, 91, 55, 88, 64]
indexOf(91)   : 2
indexOf(100)  : -1   (-1 means not found)
contains(55)  : true
sorted        : [55, 64, 66, 78, 88, 91]
reversed      : [91, 88, 78, 66, 64, 55]
max / min     : 91 / 55
subList(1, 4) : [88, 78, 66]   (index 1 to 3)
remove <60    : [91, 88, 78, 66, 64]
size / empty  : 5 / false
toArray length: 5
after clear   : []  isEmpty=true
frequency     : 3   (how many times 'a' came)

===== 2. LINKEDLIST: work at both ends =====
list          : [A, B, C, D]
getFirst/Last : A / D
removeFirst   : A
removeLast    : D
list now      : [B, C]

===== 3. HASHMAP: the everyday operations =====
map                 : {book=5, pen=10, bag=2}   (order not guaranteed)
get("pen")          : 10
get("pencil")       : null   (missing key gives null)
getOrDefault        : 0
containsKey(book)   : true
containsValue(2)    : true
put(pen, 25)        : 25
after putIfAbsent   : pen=25, ruler=7
after remove(bag)   : {book=5, pen=25, ruler=7}  size=3
word count          : {java=3, is=2, fun=1}
-- traverse with entrySet --
java = 3
is = 2
fun = 1

===== 4. HASHMAP vs HASHTABLE: null handling =====
HashMap with nulls  : {null=1, x=null}
Hashtable put(null,1): NullPointerException

===== 5. SET OPERATIONS (union, intersection, difference) =====
A                   : [Asha, Karan, Meena, Ravi]
B                   : [Divya, Imran, Karan, Ravi]
A union B           : [Asha, Divya, Imran, Karan, Meena, Ravi]
A intersection B    : [Karan, Ravi]
A minus B           : [Asha, Meena]
A containsAll [Asha, Ravi]: true
list with duplicates: [x, y, x, z, y]
duplicates removed  : [x, y, z]

===== 6. TREESET: search near a value =====
set                 : [10, 20, 30, 40, 50]
floor(25)           : 20   (biggest value <= 25)
ceiling(25)         : 30   (smallest value >= 25)
lower(20)/higher(20): 10 / 30
headSet(30)         : [10, 20]   (smaller than 30)
tailSet(30)         : [30, 40, 50]   (30 and bigger)
pollFirst()         : 10   set now [20, 30, 40, 50]

===== 7. TREEMAP: a real use, marks -> grade =====
grade for 82       : B   (floorEntry finds band starting at 75)
next band up        : 90
firstEntry/lastEntry: 40=D / 90=A
headMap(75)         : {40=D, 60=C}   (keys below 75)
tailMap(75)         : {75=B, 90=A}   (75 and above)
descendingMap       : {90=A, 75=B, 60=C, 40=D}

===== 8. PRIORITYQUEUE and ARRAYDEQUE =====
PriorityQueue poll order: 10 20 30 40 
ArrayDeque as stack : peek=C, pop=C, left [B, A]
ArrayDeque as queue : poll=T1, left [T2]
```

Note the HashMap line `{book=5, pen=10, bag=2}`. It is not in the order we inserted (pen, book, bag). This is why HashMap order cannot be trusted.

------

## 10. Revision checklist

- [ ] I can say the difference between List, Set and Map in one line each.
- [ ] I know which structures allow duplicates and which do not.
- [ ] I know which structures keep insertion order, which are sorted, and which have no order.
- [ ] I can write the add, remove and traverse methods for each structure.
- [ ] I know why a Set has no `get(i)`.
- [ ] I know the difference between `poll()` and `remove()` on an empty Queue.
- [ ] I know that for-each on a Stack goes bottom to top, but `pop()` goes top to bottom.
- [ ] I can write the counting pattern with `getOrDefault`.
- [ ] I know how to do union, intersection and difference with sets.
- [ ] I know the difference between HashMap, TreeMap and Hashtable (order and null).
- [ ] I know why we use `Iterator.remove()` to remove while looping.
- [ ] I know what `floor` and `ceiling` do on a TreeSet or TreeMap.