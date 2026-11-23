# Unit III: Multi-threading

Syllabus line: *Multi-threading.*

These notes are in simple English. Each idea starts with a real-life example, then the "why", then the "how" with code.

Before this topic, students should know: classes and objects, inheritance, interfaces, and basic exception handling (try, catch).

Teaching advice: this is the hardest topic of the unit. Do not try to cover everything. For a third-semester class, these are enough: what and why, two ways to create threads, `start()` vs `run()`, the life cycle, `sleep()` and `join()`, and one `synchronized` example. Deadlock and wait/notify can be explained in words only.

---

## 1. The problem: one thing at a time

So far, every program we wrote does **one thing at a time**. Line 1 finishes, then line 2 starts, and so on.

**Analogy: a small tea stall with only one worker.** He takes the order, boils the tea, pours it, takes the money, and only then serves the next customer. If one customer asks for a slow job, everybody else waits.

Now think of a real app. A music player must play the song, show the progress bar, and respond to your button clicks, all at the same time. One worker doing one thing at a time cannot do this without making the user wait.

---

## 2. The idea of multi-threading

**Analogy:** hire more workers in the same stall. Each worker does his own job, and all of them work together.

In Java:

- **Thread** = one worker, one path of execution inside the program.
- **Multi-threading** = one program running many threads at the same time.

---

## 3. Process vs thread

|         | Process                           | Thread                                    |
| ------- | --------------------------------- | ----------------------------------------- |
| Meaning | a running program                 | a small unit of work **inside** a process |
| Example | Chrome browser, your Java program | one tab downloading a file                |
| Memory  | has its own memory                | **shares** the memory of its process      |
| Cost    | heavy to create                   | light to create                           |

**Analogy:** the process is the whole restaurant. Threads are the cooks inside it. All cooks share the same kitchen (the same variables and objects), but each cook does his own task.

Two points to remember:

1. Threads of one program share the same memory. This is an advantage (they can share data easily) and also a danger (see section 12).
2. Creating a thread is lighter and cheaper than starting a new process.

---

## 4. Is it really "at the same time"?

1. If the computer has several CPU cores, threads can truly run in parallel, one on each core.
2. If there are more threads than cores, the CPU **switches** between threads very fast. It looks like everything runs together.

**Analogy:** a teacher checking 30 notebooks by turning pages very fast looks like checking all of them together.

For students, "they run together" is enough. Just tell them that the CPU decides who runs when, and we cannot control it exactly.

---

## 5. Why do we use threads?

1. **Responsive programs:** the screen does not freeze while a heavy job runs in the background.
2. **Better use of the CPU:** while one thread waits (for a file or the network), another thread can work.
3. **Faster work:** a big job can be split among CPU cores.

Real examples:

- Downloading a file while you keep browsing.
- A game running the music and the graphics together.
- A server serving many users at once.

---

## 6. The main thread

Every Java program already has **one thread**, called **main**. It runs your `main()` method.

```java
public class Demo {
    public static void main(String[] args) {
        System.out.println(Thread.currentThread().getName());   // prints: main
    }
}
```

When we create more threads, they work along with the main thread.

`Thread.currentThread()` gives the thread that is running this line right now.

---

## 7. Creating a thread: two ways

### Way 1: extend the Thread class

```java
class Cook extends Thread {
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println(getName() + " step " + i);
        }
    }
}

public class Demo {
    public static void main(String[] args) {
        Cook c1 = new Cook();
        Cook c2 = new Cook();
        c1.start();
        c2.start();
    }
}
```

Point by point:

1. The work of the thread is written inside the `run()` method.
2. We create the thread object, then call `start()`.
3. `start()` creates a **new thread**, and that new thread then calls `run()` for us.
4. Threads get default names: `Thread-0`, `Thread-1`, and so on.

### Way 2: implement the Runnable interface

```java
class Task implements Runnable {
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println(Thread.currentThread().getName() + " step " + i);
        }
    }
}

public class Demo {
    public static void main(String[] args) {
        Thread t1 = new Thread(new Task());
        Thread t2 = new Thread(new Task());
        t1.start();
        t2.start();
    }
}
```

Here the **work** (`Task`) and the **worker** (`Thread`) are separate. We give the work to a Thread.

### Short form with a lambda (optional, only if students know lambdas)

```java
Thread t = new Thread(() -> System.out.println("Hello from " + Thread.currentThread().getName()));
t.start();
```

### Which way is better?

|                                         | Extend `Thread`                        | Implement `Runnable`                      |
| --------------------------------------- | -------------------------------------- | ----------------------------------------- |
| Can the class extend another class too? | No (Java allows only one parent class) | Yes                                       |
| Idea                                    | the class **is** a thread              | the class is a **task**, a thread runs it |
| Usually preferred?                      | for simple demos                       | **yes**                                   |

---

## 8. The biggest trap: start() vs run()

```java
c1.start();   // creates a NEW thread, and run() executes in that new thread
c1.run();     // just a normal method call, NO new thread is created
```

If we call `run()` directly, everything runs in the **main** thread, one after another. There is no multi-threading at all. This is the most common mistake of beginners.

Also, calling `start()` twice on the same thread object gives an error: `IllegalThreadStateException`.

---

## 9. The output order is not fixed

Run the `Cook` example several times. Sometimes you will get:

```
Thread-0 step 1
Thread-0 step 2
Thread-0 step 3
Thread-1 step 1
Thread-1 step 2
Thread-1 step 3
```

and another time the lines will mix:

```
Thread-0 step 1
Thread-1 step 1
Thread-1 step 2
Thread-0 step 2
...
```

The CPU decides who runs when. This is normal and is **not a bug**.

Tell students: never expect a fixed order between threads. Run the program 3 or 4 times in class to show this.

---

## 10. Thread life cycle (states of a thread)

**Analogy: a cook's day.**

| State                 | Cook's situation                                                          | In Java                                         |
| --------------------- | ------------------------------------------------------------------------- | ----------------------------------------------- |
| **New**               | cook is hired, but has not started work                                   | thread object created, `start()` not yet called |
| **Runnable**          | cook is ready and waiting for his turn at the stove                       | after `start()`, waiting for the CPU            |
| **Running**           | cook is actually cooking                                                  | the CPU is running `run()`                      |
| **Waiting / Blocked** | cook is waiting (for a tool, or for another cook, or taking a short rest) | `sleep()`, `join()`, waiting for a lock         |
| **Terminated**        | cook has finished his work                                                | `run()` is over                                 |

```
 New --start()--> Runnable <------> Running --run() ends--> Terminated
                      ^                |
                      |                | sleep(), join(), waiting for a lock
                      +---- Waiting / Blocked <--+
```

Notes:

- A **terminated** thread cannot be started again.
- Java's own list of states (the `Thread.State` enum) is: `NEW`, `RUNNABLE`, `BLOCKED`, `WAITING`, `TIMED_WAITING`, `TERMINATED`. In this list, "Running" is not a separate state. It is part of `RUNNABLE`. For students, the five-state picture above is easier.
- We can see the state with `t.getState()`.

```java
Thread t = new Thread(new Task());
System.out.println(t.getState());   // NEW
t.start();
System.out.println(t.getState());   // RUNNABLE (most likely)
```

---

## 11. Useful methods

| Method                    | Meaning                                                                |
| ------------------------- | ---------------------------------------------------------------------- |
| `start()`                 | starts the thread                                                      |
| `run()`                   | the work of the thread (we write this)                                 |
| `Thread.sleep(ms)`        | pauses the **current** thread for some milliseconds                    |
| `join()`                  | waits here until that thread finishes                                  |
| `getName()` / `setName()` | get or set the name of the thread                                      |
| `isAlive()`               | is the thread still running?                                           |
| `setPriority(n)`          | priority from 1 to 10 (default is 5). It is only a **hint** to the CPU |
| `Thread.currentThread()`  | the thread that is running this line now                               |

### sleep() example: pause 1 second between steps

```java
for (int i = 1; i <= 3; i++) {
    System.out.println("Step " + i);
    try {
        Thread.sleep(1000);
    } catch (InterruptedException e) {
        System.out.println("Interrupted");
    }
}
```

`sleep()` and `join()` can throw `InterruptedException`, so they need try-catch. This is a link back to exception handling.

### join() example: main waits for the thread

```java
Thread t = new Thread(new Task());
t.start();
try {
    t.join();
} catch (InterruptedException e) {
    System.out.println("Interrupted");
}
System.out.println("Main continues after t has finished");
```

Without `join()`, main may print its last line before the thread has finished.

### Two threads working with sleep

```java
class Printer implements Runnable {
    private String word;
    Printer(String word) {
        this.word = word;
    }
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println(word + " " + i);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) { }
        }
    }
}

public class Demo {
    public static void main(String[] args) {
        new Thread(new Printer("Tea")).start();
        new Thread(new Printer("Coffee")).start();
    }
}
```

Output (the pairs usually alternate, but the order inside a pair can change from run to run):

```
Tea 1
Coffee 1
Tea 2
Coffee 2
Tea 3
Coffee 3
```

---

## 12. The danger of shared data: synchronization

Remember: threads share the same memory. Now see the problem.

**Analogy: a joint bank account with Rs 1000.** Husband and wife stand at two different ATMs and both withdraw Rs 800 at the same moment. Both ATMs check "balance is 1000, OK" before either one has updated the balance. Both give the money. Now the bank has lost money.

This problem is called a **race condition**: the result depends on which thread wins the race.

### Race condition in code

Even `count++` is not one step. It is three steps: **read** the value, **add 1**, **write** it back. Two threads can mix these steps.

```java
class Counter {
    private int count = 0;

    public void increment() {
        count++;
    }

    public int getCount() {
        return count;
    }
}
```

If two threads each call `increment()` 1000 times, the final count should be 2000. Without protection, it may come out less (like 1873), and the answer changes from run to run.

### The solution: the `synchronized` keyword

**Analogy: a washroom with one key.** Only the person holding the key can go in. Others wait outside. When he comes out and returns the key, the next person enters.

```java
class Counter {
    private int count = 0;

    public synchronized void increment() {
        count++;
    }

    public int getCount() {
        return count;
    }
}
```

Now only **one thread at a time** can run `increment()` on this object. The others wait. The result is always 2000.

### Full test program

```java
class Worker extends Thread {
    private Counter c;

    Worker(Counter c) {
        this.c = c;
    }

    public void run() {
        for (int i = 0; i < 100000; i++) {
            c.increment();
        }
    }
}

public class Demo {
    public static void main(String[] args) throws InterruptedException {
        Counter c = new Counter();
        Worker w1 = new Worker(c);
        Worker w2 = new Worker(c);
        w1.start();
        w2.start();
        w1.join();
        w2.join();
        System.out.println(c.getCount());   // 200000 with synchronized
    }
}
```

Points to explain:

1. Both workers share the **same** `Counter` object. That is why they clash.
2. `join()` makes main wait, so it prints the count only after both workers are done.
3. `throws InterruptedException` on `main` is used here instead of try-catch, to keep the code short.

**Classroom demonstration:** first run it **without** `synchronized`, several times. You will see wrong answers that change each time (less than 200000). Then add `synchronized` and run again. The answer becomes correct every time. (On some computers the error does not show with small loops, which is why the loop count is 100000.)

### Another example: bank account

```java
class Account {
    private int balance = 1000;

    public synchronized void withdraw(int amount) {
        if (balance >= amount) {
            balance = balance - amount;
            System.out.println(Thread.currentThread().getName() + " withdrew " + amount);
        } else {
            System.out.println(Thread.currentThread().getName() + ": not enough balance");
        }
    }
}
```

If two threads call `withdraw(800)` on the same account, only one of them succeeds. The other sees the updated balance and gets "not enough balance". Without `synchronized`, both could succeed.

### What is locked?

Every object has one **lock** (like the washroom key). A `synchronized` method takes the lock of the object when it starts and gives it back when it ends. Another thread that wants a synchronized method of the **same object** must wait for the key.

### Synchronized block (just to mention)

We can lock only a small part of a method:

```java
public void increment() {
    synchronized (this) {
        count++;
    }
}
```

### The cost of synchronized

Threads wait for each other, so the program becomes a little slower. So we use `synchronized` only where shared data is **changed**.

---

## 13. Two more ideas (explain in words only)

1. **Deadlock:** two threads each hold something the other needs, and both wait forever. **Analogy:** two people meet in a narrow corridor, and each waits for the other to step back. Nobody moves.
2. **Inter-thread communication (`wait()`, `notify()`):** threads telling each other "I am done, you can go ahead". This is a more advanced topic. The syllabus says only "Multi-threading", so mention it only.

---

## 14. Summary

1. A thread is one path of work inside a program. Multi-threading means many threads working together.
2. A process is the whole running program. Threads inside it share its memory.
3. Every program has the **main** thread.
4. We create threads by extending `Thread` or by implementing `Runnable`. Runnable is usually better.
5. Write the work in `run()`, but start the thread with `start()`. Calling `run()` directly creates **no** new thread.
6. The output order of threads is not fixed.
7. Life cycle: New, Runnable, Running, Waiting/Blocked, Terminated.
8. `sleep()` pauses a thread. `join()` waits for a thread to finish. Both need try-catch for `InterruptedException`.
9. Threads that share data can cause a race condition. `synchronized` lets only one thread at a time into the code.

---

## 15. Find the output / spot the mistake

**Q1.** What does this print?

```java
class Task implements Runnable {
    public void run() {
        System.out.println(Thread.currentThread().getName());
    }
}

public class Demo {
    public static void main(String[] args) {
        Thread t = new Thread(new Task());
        t.run();
    }
}
```

Answer: `main`. We called `run()` directly, so no new thread was created. The code ran in the main thread.

**Q2.** Same program, but we write `t.start();`. What does it print?

Answer: `Thread-0`. A new thread ran `run()`.

**Q3.** What is wrong here?

```java
Thread t = new Thread(new Task());
t.start();
t.start();
```

Answer: starting the same thread twice gives `IllegalThreadStateException`.

**Q4.** Why does this code not compile?

```java
public static void main(String[] args) {
    Thread.sleep(1000);
}
```

Answer: `sleep()` can throw `InterruptedException`, which is a checked exception. We must use try-catch or write `throws InterruptedException`.

**Q5.** What does this print? Is the order of the first two lines fixed?

```java
Thread t = new Thread(new Task());
t.start();
System.out.println("End of main");
```

Answer: it prints `Thread-0` and `End of main`, but the order is **not fixed**. Usually `End of main` comes first, because starting a thread takes a little time, but we cannot be sure.

**Q6.** How do we make sure `End of main` is printed only after the thread has finished?

Answer: call `t.join()` (inside try-catch) before the print statement.

**Q7.** Two threads each call `increment()` 1000 times on the same `Counter` object. If the method is `synchronized`, what is the final count? What if it is not `synchronized`?

Answer: with `synchronized` the count is always `2000`. Without it, the count may be less than 2000 and can change from run to run (race condition).

**Q8.** What is the default priority of a thread? What is the allowed range?

Answer: default is 5. The range is 1 to 10. It is only a hint to the CPU.

---

## 16. Practice questions

### Theory

1. What is a thread? What is multi-threading? Give a real-life example.
2. Difference between a process and a thread.
3. Why do we use multi-threading? Give three reasons.
4. What are the two ways to create a thread? Which one is preferred and why?
5. Difference between `start()` and `run()`.
6. Explain the life cycle of a thread with a diagram.
7. What is the use of `sleep()` and `join()`?
8. What is a race condition? How does `synchronized` solve it?
9. What is a deadlock? (explain in words)

### Programs

1. Create a thread that prints numbers 1 to 5 using the `Thread` class.
2. Create a thread that prints your name 5 times using `Runnable`. Use `sleep()` to pause 1 second between prints.
3. Create two threads: one prints numbers 1 to 5 and the other prints letters A to E. Run it several times and see the output.
4. Show that `join()` works: start a thread, and print "Done" from main only after the thread has finished.
5. Create a `Counter` with and without `synchronized`, and show the difference with two threads.

### Harder applied question

Create a `TicketCounter` class with 5 tickets and a `synchronized` method `book(String name)`. Start 8 threads (8 customers) that all try to book one ticket from the **same** `TicketCounter` object. Print which customers got a ticket and which did not. Explain what would go wrong if the method was not `synchronized`.
