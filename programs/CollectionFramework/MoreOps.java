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
