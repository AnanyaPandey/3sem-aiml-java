# Java File Handling - Extra Notes

These are extra notes for the I/O part of Unit III. They cover every class that is not already in the main notes: File, Buffered streams, PrintWriter, Scanner, byte streams, Data streams, Object streams (serialization), RandomAccessFile, bridge classes, PrintStream, NIO.2 (Path and Files), and some optional classes.

All programs in these notes were compiled and run. The output shown is the real output.

How to read these notes: first the **idea in real life (analogy)**, then **what and why**, then **example**, then **remember points**.

Every program needs this import at the top (except where another import is shown):

```java
import java.io.*;
```

------

# PART 1: Basics You Need First

## 1.1 Why do we need file handling?

**Analogy:** A variable is like writing on a whiteboard. When the class ends and the board is cleaned, everything is gone. A file is like writing in a notebook. The data stays even after the program ends and the computer is switched off.

- Variables live in RAM. They disappear when the program ends.
- Files live on the disk (hard disk / SSD). They stay.
- File handling = reading data from files and writing data to files using Java classes.

## 1.2 What is a stream?

**Analogy:** A stream is a water pipe. Your program is a tank on one side and the file is a tank on the other side. Data flows through the pipe, one piece after another.

- **Output stream** = pipe from program to file (we WRITE).
- **Input stream** = pipe from file to program (we READ).

```
Program  ---- output stream (write) ---->  File
Program  <---- input stream (read) -----   File
```

## 1.3 Two families of streams

|              | Byte streams                             | Character streams          |
| ------------ | ---------------------------------------- | -------------------------- |
| Base classes | `InputStream`, `OutputStream`            | `Reader`, `Writer`         |
| Data unit    | 1 byte (8 bits)                          | 1 character (16 bits)      |
| Use for      | Any file: image, PDF, video, music, text | Text files only            |
| Examples     | `FileInputStream`, `FileOutputStream`    | `FileReader`, `FileWriter` |

**Analogy:** Byte stream is a courier who carries a sealed box without opening it (he does not care what is inside). Character stream is a person who reads the letter and understands the words.

**Simple rule:** Text file -> use Reader/Writer. Anything else -> use InputStream/OutputStream.

## 1.4 Wrapping (very important idea)

Many classes are built by putting one class inside another, like layers of an onion.

```java
BufferedReader br = new BufferedReader(new FileReader("a.txt"));
```

- `FileReader` knows how to connect to the file.
- `BufferedReader` adds extra power (speed + readLine()).

**Analogy:** A mobile phone (FileReader) works alone. Putting it inside a cover with a stand and a battery bank (BufferedReader) gives extra features, but the phone is still inside.

## 1.5 IOException and FileNotFoundException

File work can fail: the file may not exist, the disk may be full, the file may be locked. So Java forces us to handle these errors.

- `IOException` = parent class for all I/O problems.
- `FileNotFoundException` = child of IOException. It happens when the file does not exist (for reading).

Two ways to handle:

1. Write `throws IOException` on `main` (simple, good for teaching).
2. Use `try-catch`.

```java
// File: ExceptionDemo.java
import java.io.*;

public class ExceptionDemo {
    public static void main(String[] args) {
        try {
            FileReader fr = new FileReader("missing.txt");
            fr.close();
        } catch (FileNotFoundException e) {
            System.out.println("Sorry, the file does not exist.");
        } catch (IOException e) {
            System.out.println("Some other I/O problem.");
        }
    }
}
Sorry, the file does not exist.
```

**Remember:** Put the child exception (`FileNotFoundException`) BEFORE the parent (`IOException`) in catch blocks. If the parent comes first, the child catch block can never run and Java gives a compile error.

## 1.6 close() - release the file

**Analogy:** When you finish using a library book, you return it. If you never return it, nobody else can use it and the library keeps a record forever.

- `close()` tells the operating system "I am done with this file".
- It also pushes (flushes) any waiting data into the file.
- Always close every stream after use.

## 1.7 flush() - push data now

**Analogy:** Think of a lift (elevator). It waits until enough people are inside, then goes. `flush()` is the person who presses the button and says "go now, do not wait".

Buffered classes keep data in memory first and send it to the file later in a big batch (this is faster). `flush()` forces the data to go now.

```java
// File: FlushDemo.java
import java.io.*;

public class FlushDemo {
    public static void main(String[] args) throws IOException {
        File f = new File("flush.txt");
        BufferedWriter bw = new BufferedWriter(new FileWriter(f));
        bw.write("Hello");
        System.out.println("Size before flush: " + f.length());
        bw.flush();
        System.out.println("Size after flush : " + f.length());
        bw.close();
        f.delete();
    }
}
Size before flush: 0
Size after flush : 5
```

**Remember:** `close()` always does a `flush()` first, so if you call close(), you do not need to call flush() separately. If you forget both, data can be lost.

## 1.8 try-with-resources (automatic close)

**Analogy:** A hotel room with an automatic door. When you leave, the door closes and locks by itself. You cannot forget.

Old way (we must remember to close):

```java
FileReader fr = null;
try {
    fr = new FileReader("a.txt");
    // use fr
} finally {
    if (fr != null) fr.close();   // long and ugly
}
```

New way (Java 7+): declare the stream inside `try ( ... )`. Java calls `close()` automatically, even if an error happens.

```java
// File: TryWithResourcesDemo.java
import java.io.*;

public class TryWithResourcesDemo {
    public static void main(String[] args) throws IOException {
        try (FileWriter fw = new FileWriter("twr.txt")) {
            fw.write("Closed automatically!");
        }   // fw.close() is called here by Java

        try (FileReader fr = new FileReader("twr.txt")) {
            int ch;
            while ((ch = fr.read()) != -1) {
                System.out.print((char) ch);
            }
            System.out.println();
        }
        new File("twr.txt").delete();
    }
}
Closed automatically!
```

**Remember:**

- The class must implement `AutoCloseable` (all stream classes do).
- You can open more than one resource: `try (A a = ...; B b = ...) { }`. They close in reverse order.
- From now on, most examples in these notes use try-with-resources.

## 1.9 Append mode

By default `FileWriter` **erases** the old content of the file (overwrite). To **add** at the end, pass `true` as the second argument.

```java
new FileWriter("a.txt");         // overwrite (old data lost)
new FileWriter("a.txt", true);   // append (old data stays, new data added at the end)
```

The same idea works for `FileOutputStream("a.txt", true)`.

------

# PART 2: The Classes

## 2.1 File class

### Analogy

The `File` class is like the **address of a house**. With the address you can find out: Does the house exist? How big is it? What is its name? You can even build a new house or demolish it. But the address alone does not let you go inside and move the furniture. For going inside (reading/writing) we need other classes.

### What and why

- `File` represents the **path** of a file or a folder.
- It does NOT read or write the content.
- Use it to check, create, delete, rename, and list files and folders.
- Package: `java.io`

### Important methods

| Method                       | What it does                                    |
| ---------------------------- | ----------------------------------------------- |
| `exists()`                   | true if the file/folder exists                  |
| `createNewFile()`            | creates an empty file (throws IOException)      |
| `delete()`                   | deletes a file or an EMPTY folder               |
| `length()`                   | size of the file in bytes                       |
| `getName()`                  | only the name, like `notes.txt`                 |
| `getPath()`                  | the path as given                               |
| `getAbsolutePath()`          | full path from the root                         |
| `getParent()`                | the folder that contains it                     |
| `isFile()` / `isDirectory()` | is it a file / is it a folder                   |
| `canRead()` / `canWrite()`   | permission checks                               |
| `mkdir()`                    | creates one folder                              |
| `mkdirs()`                   | creates a folder and all missing parent folders |
| `list()`                     | names of items inside a folder (String array)   |
| `listFiles()`                | items inside a folder (File array)              |
| `renameTo(File)`             | rename or move                                  |

### Example 1: Working with a file

```java
// File: FileClassDemo.java
import java.io.*;

public class FileClassDemo {
    public static void main(String[] args) throws IOException {
        File f = new File("notes.txt");

        System.out.println("Exists before? " + f.exists());
        f.createNewFile();
        System.out.println("Exists after?  " + f.exists());
        System.out.println("Name: " + f.getName());
        System.out.println("Is file? " + f.isFile());
        System.out.println("Is folder? " + f.isDirectory());
        System.out.println("Size: " + f.length() + " bytes");

        f.delete();
        System.out.println("Exists after delete? " + f.exists());
    }
}
Exists before? false
Exists after?  true
Name: notes.txt
Is file? true
Is folder? false
Size: 0 bytes
Exists after delete? false
```

### Example 2: Working with a folder

```java
// File: FolderDemo.java
import java.io.*;
import java.util.Arrays;

public class FolderDemo {
    public static void main(String[] args) throws IOException {
        File folder = new File("myfolder");
        folder.mkdir();

        new File(folder, "a.txt").createNewFile();
        new File(folder, "b.txt").createNewFile();
        new File(folder, "c.java").createNewFile();

        String[] names = folder.list();
        Arrays.sort(names);   // list() gives no fixed order, so we sort
        System.out.println("Items inside " + folder.getName() + ":");
        for (String n : names) {
            System.out.println("  " + n);
        }

        // A folder must be empty before it can be deleted
        for (String n : names) {
            new File(folder, n).delete();
        }
        System.out.println("Folder deleted? " + folder.delete());
    }
}
Items inside myfolder:
  a.txt
  b.txt
  c.java
Folder deleted? true
```

### Remember

- `new File("a.txt")` does NOT create a file on disk. It only makes a Java object. `createNewFile()` creates the real file.
- `delete()` on a folder works only if the folder is empty.
- Windows path: use `"C:\\data\\a.txt"` (double backslash) or `"C:/data/a.txt"`.

------

## 2.2 FileWriter and FileReader (revision with append)

### Analogy

`FileWriter` is a pen that writes text in a notebook. `FileReader` is your eyes reading the notebook one letter at a time.

### Example

```java
// File: WriterReaderDemo.java
import java.io.*;

public class WriterReaderDemo {
    public static void main(String[] args) throws IOException {
        // 1. Write (overwrite)
        try (FileWriter fw = new FileWriter("hello.txt")) {
            fw.write("Hello Java\n");
        }

        // 2. Append (note the second argument true)
        try (FileWriter fw = new FileWriter("hello.txt", true)) {
            fw.write("Welcome to files\n");
        }

        // 3. Read one character at a time
        try (FileReader fr = new FileReader("hello.txt")) {
            int ch;
            while ((ch = fr.read()) != -1) {
                System.out.print((char) ch);
            }
        }
        new File("hello.txt").delete();
    }
}
Hello Java
Welcome to files
```

### Remember

- `read()` returns an `int`. It returns `-1` at the end of the file. That is why we store it in `int` and cast to `char` when printing.
- `FileWriter` writes text only. `write("text")` does NOT add a new line. Add `\n` yourself.

------

## 2.3 BufferedReader and BufferedWriter

### Analogy

Imagine carrying water from a tap to your home. `FileReader` is like carrying one drop at a time. `BufferedReader` is like using a bucket: it fills a bucket (buffer) once and then gives you water from the bucket. Fewer trips, much faster.

### What and why

- They **wrap** FileReader / FileWriter.
- They keep a buffer (a small memory area) so the disk is touched less often.
- `BufferedReader` gives `readLine()` which reads a full line. This is the main reason students use it.
- `BufferedWriter` gives `newLine()` which adds the correct line break for your operating system.

### Example

```java
// File: BufferedDemo.java
import java.io.*;

public class BufferedDemo {
    public static void main(String[] args) throws IOException {
        // Write 3 names, one per line
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("names.txt"))) {
            bw.write("Asha");
            bw.newLine();
            bw.write("Ravi");
            bw.newLine();
            bw.write("Meena");
            bw.newLine();
        }

        // Read line by line
        try (BufferedReader br = new BufferedReader(new FileReader("names.txt"))) {
            String line;
            int count = 0;
            while ((line = br.readLine()) != null) {   // null means end of file
                count++;
                System.out.println("Line " + count + ": " + line);
            }
            System.out.println("Total lines: " + count);
        }
        new File("names.txt").delete();
    }
}
Line 1: Asha
Line 2: Ravi
Line 3: Meena
Total lines: 3
```

### Remember

- `readLine()` returns `null` at the end of the file (not -1).
- `readLine()` does not include the line break in the returned String.
- Use `newLine()` instead of `"\n"` to be safe on all computers.

------

## 2.4 PrintWriter

### Analogy

You already know `System.out.println()`. `PrintWriter` is the **same thing, but the paper is a file instead of the screen**. All the methods you know (`print`, `println`, `printf`) work the same way.

### What and why

- Easiest way to write formatted text to a file.
- `printf` lets you align columns.
- It can be created directly from a file name: `new PrintWriter("a.txt")`.
- Its methods do not throw IOException (it hides errors quietly; use `checkError()` to test).

### Example

```java
// File: PrintWriterDemo.java
import java.io.*;

public class PrintWriterDemo {
    public static void main(String[] args) throws IOException {
        try (PrintWriter pw = new PrintWriter("report.txt")) {
            pw.println("Student Report");
            pw.println("--------------");
            pw.printf("%-10s %5d%n", "Asha", 85);
            pw.printf("%-10s %5d%n", "Ravi", 72);
            pw.print("End of report");
        }

        // Read it back to check
        try (BufferedReader br = new BufferedReader(new FileReader("report.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        }
        new File("report.txt").delete();
    }
}
Student Report
--------------
Asha          85
Ravi          72
End of report
```

### Remember

- `%-10s` = text, left aligned, 10 spaces wide. `%5d` = number, 5 spaces wide. `%n` = new line.
- To append: `new PrintWriter(new FileWriter("a.txt", true))`.

------

## 2.5 Scanner (reading from a file)

### Analogy

You already use Scanner to read from the keyboard. Here we just change where the data comes from. It is like watching the same TV with a different cable: before, the cable came from the keyboard, now it comes from a file.

### What and why

- `new Scanner(System.in)` reads from keyboard.
- `new Scanner(new File("a.txt"))` reads from a file.
- Same methods: `next()`, `nextInt()`, `nextDouble()`, `nextLine()`.
- Use `hasNext()` / `hasNextLine()` to know whether more data is left.
- Best when the file contains words and numbers mixed together.

### Example

```java
// File: ScannerFileDemo.java
import java.io.*;
import java.util.Scanner;

public class ScannerFileDemo {
    public static void main(String[] args) throws IOException {
        try (PrintWriter pw = new PrintWriter("marks.txt")) {
            pw.println("Asha 85");
            pw.println("Ravi 72");
            pw.println("Meena 90");
        }

        int total = 0;
        int count = 0;
        try (Scanner sc = new Scanner(new File("marks.txt"))) {
            while (sc.hasNext()) {
                String name = sc.next();
                int marks = sc.nextInt();
                System.out.println(name + " got " + marks);
                total += marks;
                count++;
            }
        }
        System.out.println("Total = " + total);
        System.out.printf("Average = %.2f%n", (double) total / count);
        new File("marks.txt").delete();
    }
}
Asha got 85
Ravi got 72
Meena got 90
Total = 247
Average = 82.33
```

### Remember

- `new Scanner(File)` can throw `FileNotFoundException`.
- Always check `hasNext()` before `next()`, or you get `NoSuchElementException` at the end.
- The usual keyboard problem also appears here: after `nextInt()`, the line break is still waiting, so a following `nextLine()` returns an empty string.

------

## 2.6 FileInputStream and FileOutputStream (byte streams)

### Analogy

Character streams are for letters. Byte streams are for **everything**: photo, song, PDF, a .exe file. They move raw bytes without understanding them, like a courier carrying sealed boxes.

### What and why

- `FileOutputStream` writes bytes. `FileInputStream` reads bytes.
- Use them when the file is not plain text.
- Most common use: **copying a file**.
- `read()` returns a number from 0 to 255 (one byte), or `-1` at the end.
- `read(byte[] buffer)` reads many bytes at once and returns how many it read. This is much faster.

### Example 1: Write and read single bytes

```java
// File: ByteDemo.java
import java.io.*;

public class ByteDemo {
    public static void main(String[] args) throws IOException {
        try (FileOutputStream fos = new FileOutputStream("bytes.dat")) {
            fos.write(65);   // byte value 65 is the letter 'A'
            fos.write(66);   // 'B'
            fos.write(67);   // 'C'
        }

        try (FileInputStream fis = new FileInputStream("bytes.dat")) {
            int b;
            while ((b = fis.read()) != -1) {
                System.out.println(b + " -> " + (char) b);
            }
        }
        new File("bytes.dat").delete();
    }
}
65 -> A
66 -> B
67 -> C
```

### Example 2: Copy any file (works for images and PDFs too)

```java
// File: CopyDemo.java
import java.io.*;

public class CopyDemo {
    public static void main(String[] args) throws IOException {
        // make a small source file first
        try (FileOutputStream fos = new FileOutputStream("source.txt")) {
            fos.write("Copy me, please!".getBytes());   // String -> bytes
        }

        try (FileInputStream in = new FileInputStream("source.txt");
             FileOutputStream out = new FileOutputStream("target.txt")) {

            byte[] buffer = new byte[1024];   // carry 1024 bytes at a time
            int n;
            while ((n = in.read(buffer)) != -1) {
                out.write(buffer, 0, n);      // write only the n bytes we got
            }
        }

        System.out.println("source.txt size: " + new File("source.txt").length());
        System.out.println("target.txt size: " + new File("target.txt").length());
        new File("source.txt").delete();
        new File("target.txt").delete();
    }
}
source.txt size: 16
target.txt size: 16
```

### Remember

- `out.write(buffer, 0, n)` - use `n`, not `buffer.length`. The last read may bring fewer bytes than the buffer size.
- To append: `new FileOutputStream("a.dat", true)`.
- Same code copies a photo or a PDF, because bytes are bytes.

------

## 2.7 DataOutputStream and DataInputStream

### Analogy

A plain byte stream only knows bytes. If you want to save the number `101` or the decimal `85.5` you must convert them yourself. `DataOutputStream` is like a **form with labelled boxes**: "int box", "double box", "text box". You fill them in a fixed order and the file stores them in compact binary form. Later, `DataInputStream` reads the boxes back **in the same order**.

### What and why

- Write and read Java primitive types (int, double, boolean, char, long...) and Strings in binary form.
- Output file is small and fast, but not readable in Notepad.
- Good for simple record files.

| Write                   | Read            |
| ----------------------- | --------------- |
| `writeInt(int)`         | `readInt()`     |
| `writeDouble(double)`   | `readDouble()`  |
| `writeBoolean(boolean)` | `readBoolean()` |
| `writeChar(char)`       | `readChar()`    |
| `writeLong(long)`       | `readLong()`    |
| `writeUTF(String)`      | `readUTF()`     |

### Example

```java
// File: DataStreamDemo.java
import java.io.*;

public class DataStreamDemo {
    public static void main(String[] args) throws IOException {
        try (DataOutputStream out =
                 new DataOutputStream(new FileOutputStream("student.dat"))) {
            out.writeInt(101);
            out.writeUTF("Asha");
            out.writeDouble(85.5);
            out.writeBoolean(true);
        }

        System.out.println("File size: " + new File("student.dat").length() + " bytes");

        // Read in the SAME order
        try (DataInputStream in =
                 new DataInputStream(new FileInputStream("student.dat"))) {
            int roll = in.readInt();
            String name = in.readUTF();
            double marks = in.readDouble();
            boolean passed = in.readBoolean();

            System.out.println("Roll: " + roll);
            System.out.println("Name: " + name);
            System.out.println("Marks: " + marks);
            System.out.println("Passed: " + passed);
        }
        new File("student.dat").delete();
    }
}
File size: 19 bytes
Roll: 101
Name: Asha
Marks: 85.5
Passed: true
```

### Remember

- **Read in the same order you wrote.** If you read in a different order you get garbage values or an `EOFException`.
- File size: int = 4 bytes, double = 8 bytes, boolean = 1 byte, writeUTF = 2 bytes for length + the text bytes. Here: 4 + (2+4) + 8 + 1 = 19.

------

## 2.8 ObjectOutputStream and ObjectInputStream (Serialization)

### Analogy

You want to move a **fully built toy** to another house. You can break it into parts, pack each part, and rebuild it later (that is what Data streams do, field by field). Or you can put the whole toy in a box and carry it as one piece. `ObjectOutputStream` puts the **whole object** in the box (file). `ObjectInputStream` takes it out and gives you the object back.

### What and why

- **Serialization** = converting an object into bytes and saving it.
- **Deserialization** = reading the bytes and rebuilding the object.
- Saves all fields of the object in one call: `writeObject(obj)`.
- Used for saving game state, saving user data, sending objects over a network.

### Rules

1. The class must implement the `Serializable` interface. It is a **marker interface**: it has no methods. It is just a label that says "this object is allowed to be saved".
2. All fields inside the object must also be serializable (String, int, arrays are fine).
3. `static` variables are NOT saved (they belong to the class, not to the object).
4. A field marked `transient` is NOT saved. Java stores the default value (null, 0, false) for it. Use it for passwords and temporary data.
5. `readObject()` returns `Object`, so we cast it. It can throw `ClassNotFoundException`.

### Example

```java
// File: SerializeDemo.java
import java.io.*;

class Student implements Serializable {
    private static final long serialVersionUID = 1L;   // version number of the class

    int roll;
    String name;
    double marks;
    transient String password;   // will NOT be saved

    Student(int roll, String name, double marks, String password) {
        this.roll = roll;
        this.name = name;
        this.marks = marks;
        this.password = password;
    }

    void show() {
        System.out.println(roll + " " + name + " " + marks + " password=" + password);
    }
}

public class SerializeDemo {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        Student[] list = {
            new Student(1, "Asha", 85.5, "abc123"),
            new Student(2, "Ravi", 72.0, "xyz789")
        };

        // Save the whole array in one call
        try (ObjectOutputStream out =
                 new ObjectOutputStream(new FileOutputStream("students.dat"))) {
            out.writeObject(list);
        }

        // Load it back
        try (ObjectInputStream in =
                 new ObjectInputStream(new FileInputStream("students.dat"))) {
            Student[] back = (Student[]) in.readObject();
            for (Student s : back) {
                s.show();
            }
        }
        new File("students.dat").delete();
    }
}
1 Asha 85.5 password=null
2 Ravi 72.0 password=null
```

### Remember

- Look at the output: `password=null`. The password was `transient`, so it was not saved.
- If a class is not `Serializable`, Java throws `NotSerializableException`.
- `serialVersionUID` is a version number. If you change the class later and the number is different, old files cannot be loaded (`InvalidClassException`). For class teaching it is enough to say: "write this line, it avoids problems".
- Objects are read back in the same order they were written.

------

## 2.9 RandomAccessFile

### Analogy

- A **cassette tape** is sequential: to reach song 5 you must play (or wind) through songs 1 to 4.
- A **CD** is random access: press "5" and it jumps straight to song 5.

All streams so far are like a cassette tape. `RandomAccessFile` is like a CD. It has a **file pointer** (like a bookmark) and you can move it anywhere using `seek()`. And you can both read and write in the same file.

### What and why

- Update one record in a big file without rewriting the whole file.
- Modes: `"r"` = read only, `"rw"` = read and write (creates the file if missing).
- It has the same read/write methods as Data streams (`readInt`, `writeInt`, `readDouble`, ...).

### Important methods

| Method                        | What it does                                              |
| ----------------------------- | --------------------------------------------------------- |
| `seek(long pos)`              | move the pointer to byte position `pos` (first byte is 0) |
| `getFilePointer()`            | where is the pointer now                                  |
| `length()`                    | file size in bytes                                        |
| `readInt()`, `writeInt()` ... | read / write at the pointer, then the pointer moves ahead |

### Example: change the 3rd number without touching the others

An `int` takes 4 bytes. So the 3rd number starts at byte `2 * 4 = 8`.

```java
// File: RandomAccessDemo.java
import java.io.*;

public class RandomAccessDemo {
    public static void main(String[] args) throws IOException {
        try (RandomAccessFile raf = new RandomAccessFile("nums.dat", "rw")) {

            // write 10, 20, 30, 40, 50
            for (int i = 1; i <= 5; i++) {
                raf.writeInt(i * 10);
            }

            raf.seek(2 * 4);                      // jump to 3rd number
            System.out.println("Third number: " + raf.readInt());

            raf.seek(2 * 4);                      // jump back
            raf.writeInt(99);                     // overwrite only this number

            raf.seek(0);                          // go to the start
            System.out.print("All numbers:");
            while (raf.getFilePointer() < raf.length()) {
                System.out.print(" " + raf.readInt());
            }
            System.out.println();
        }
        new File("nums.dat").delete();
    }
}
Third number: 30
All numbers: 10 20 99 40 50
```

### Remember

- After every read or write the pointer moves forward by the number of bytes used. Use `seek()` to go back.
- Records must have a fixed size (for example, each record = 4 + 20 + 8 bytes) so you can calculate the position: `position = recordNumber * recordSize`.

------

## 2.10 InputStreamReader and OutputStreamWriter (bridge classes)

### Analogy

A **translator** sitting between two people. One speaks "bytes" and the other understands "characters". `InputStreamReader` converts bytes into characters. `OutputStreamWriter` converts characters into bytes. The translator also knows which language (encoding, like UTF-8) to use.

### What and why

- Some sources only give bytes (keyboard `System.in`, network, `FileInputStream`). A bridge lets you treat them as text.
- Used with `BufferedReader` to read a full line from the keyboard.
- Lets you choose the encoding (UTF-8, ISO-8859-1, ...). Plain `FileReader` / `FileWriter` use the computer's default encoding.

### Example 1: Read a line from the keyboard

`System.in` is a byte stream. We convert it to characters, then add a buffer for `readLine()`.

<!-- INPUT: Asha -->

```java
// File: KeyboardDemo.java
import java.io.*;

public class KeyboardDemo {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print("Enter your name: ");
        String name = br.readLine();
        System.out.println("Hello, " + name);
    }
}
```

Output (when the user types Asha):

```output
Enter your name: Asha
Hello, Asha
```

### Example 2: Why encoding matters

The letter `e` with an accent (written `\u00e9`) takes **2 bytes** in UTF-8 but **1 byte** in ISO-8859-1.

```java
// File: EncodingDemo.java
import java.io.*;

public class EncodingDemo {
    public static void main(String[] args) throws IOException {
        String text = "Caf\u00e9";   // 4 characters

        try (OutputStreamWriter w =
                 new OutputStreamWriter(new FileOutputStream("utf.txt"), "UTF-8")) {
            w.write(text);
        }
        try (OutputStreamWriter w =
                 new OutputStreamWriter(new FileOutputStream("latin.txt"), "ISO-8859-1")) {
            w.write(text);
        }
        System.out.println("UTF-8 file size      : " + new File("utf.txt").length());
        System.out.println("ISO-8859-1 file size : " + new File("latin.txt").length());

        // read back with the matching encoding
        try (InputStreamReader r =
                 new InputStreamReader(new FileInputStream("utf.txt"), "UTF-8")) {
            int count = 0;
            while (r.read() != -1) {
                count++;
            }
            System.out.println("Characters read back : " + count);
        }
        new File("utf.txt").delete();
        new File("latin.txt").delete();
    }
}
UTF-8 file size      : 5
ISO-8859-1 file size : 4
Characters read back : 4
```

### Remember

- Always read a file with the same encoding that was used to write it, or you see strange symbols.
- Typical chain for keyboard: `System.in` -> `InputStreamReader` -> `BufferedReader`.

------

## 2.11 PrintStream

### Analogy

`System.out` is a **speaker connected to the screen**. `PrintStream` is the class of speakers. `System.out` is just one speaker (one object) of that class. You can connect another speaker to a file.

### What and why

- `System.out` and `System.err` are objects of `PrintStream`. This explains why `System.out.println()` works: `println` is a method of `PrintStream`.
- A `PrintStream` can also write to a file: `new PrintStream("log.txt")`.
- `System.setOut(ps)` redirects all `System.out.println` to the file. Useful to make a log file without changing the old code.

### Example

```java
// File: PrintStreamDemo.java
import java.io.*;

public class PrintStreamDemo {
    public static void main(String[] args) throws IOException {
        PrintStream console = System.out;          // keep the original screen stream

        PrintStream filePs = new PrintStream("log.txt");
        System.setOut(filePs);                     // now System.out goes to the file
        System.out.println("This line goes into log.txt");
        System.out.println("So does this one");
        filePs.close();

        System.setOut(console);                    // go back to the screen
        System.out.println("Back on the screen. Contents of log.txt:");

        try (BufferedReader br = new BufferedReader(new FileReader("log.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println("  " + line);
            }
        }
        new File("log.txt").delete();
    }
}
Back on the screen. Contents of log.txt:
  This line goes into log.txt
  So does this one
```

### Remember

- `PrintStream` is a byte stream class, `PrintWriter` is a character stream class. Both have `print`, `println`, `printf`.
- Save `System.out` in a variable before changing it, so you can restore it.

------

## 2.12 NIO.2: Path, Paths and Files (the modern way)

### Analogy

`File` + `FileReader` + `BufferedReader` + `close()` is like **cooking with a gas stove, lighter, matchbox and pan, one by one**. The `Files` class is a **microwave**: press one button and the job is done.

### What and why

- Added in Java 7 (package `java.nio.file`). New projects prefer it over the old `File` class.
- `Path` = modern replacement of `File` (a location).
- `Paths.get("a.txt")` (or `Path.of("a.txt")` in Java 11+) creates a Path.
- `Files` = a class full of static methods that do a whole job in one line. No need to open or close anything.
- `Files.readString()` and `Files.writeString()` need Java 11 or higher.

### Common methods of Files

| Method                          | What it does                                                 |
| ------------------------------- | ------------------------------------------------------------ |
| `Files.writeString(path, text)` | write text (overwrites)                                      |
| `Files.readString(path)`        | read the whole file as one String                            |
| `Files.readAllLines(path)`      | read all lines (returns a List of Strings)                   |
| `Files.write(path, bytes)`      | write bytes                                                  |
| `Files.readAllBytes(path)`      | read all bytes                                               |
| `Files.copy(from, to)`          | copy a file                                                  |
| `Files.move(from, to)`          | move or rename                                               |
| `Files.delete(path)`            | delete (error if not found)                                  |
| `Files.deleteIfExists(path)`    | delete, no error if not found                                |
| `Files.exists(path)`            | does it exist                                                |
| `Files.size(path)`              | size in bytes                                                |
| `Files.createDirectory(path)`   | create a folder                                              |
| `Files.walk(path)`              | go through a folder and all its sub-folders (returns a Stream; useful for big projects) |

### Example

```java
// File: NioDemo.java
import java.io.IOException;
import java.nio.file.*;
import java.util.List;

public class NioDemo {
    public static void main(String[] args) throws IOException {
        Path p = Paths.get("nio.txt");

        Files.writeString(p, "Line A\nLine B\n");
        Files.writeString(p, "Line C\n", StandardOpenOption.APPEND);   // add at the end

        System.out.println("Exists? " + Files.exists(p));
        System.out.println("Size: " + Files.size(p) + " bytes");

        // Read the whole file at once
        String all = Files.readString(p);
        System.out.println("--- whole file ---");
        System.out.print(all);

        // Read line by line.
        // List is like an array that can grow. You will study it in Unit V.
        List<String> lines = Files.readAllLines(p);
        System.out.println("--- line by line ---");
        for (String line : lines) {
            System.out.println(line);
        }

        // Copy, then delete both
        Path copy = Paths.get("nio_copy.txt");
        Files.copy(p, copy, StandardCopyOption.REPLACE_EXISTING);
        System.out.println("Copy exists? " + Files.exists(copy));

        Files.delete(p);
        Files.deleteIfExists(copy);
        System.out.println("After delete: " + Files.exists(p));
    }
}
Exists? true
Size: 21 bytes
--- whole file ---
Line A
Line B
Line C
--- line by line ---
Line A
Line B
Line C
Copy exists? true
After delete: false
```

### Remember

- `Files.readAllLines` and `Files.readString` load the **whole file into memory**. Do not use them for a huge file (many GB).
- By default `Files.copy` fails if the target exists. Add `StandardCopyOption.REPLACE_EXISTING` to overwrite.
- Old classes are still used everywhere in real code, so students must know both ways.

------

# PART 3: Optional Classes (mention briefly, show the small example)

## 3.1 ByteArrayOutputStream and ByteArrayInputStream

**Analogy:** A **notebook in your bag** instead of a notebook on the shelf. It works like a file, but the data is kept in memory (RAM), so nothing is written to the disk.

```java
// File: ByteArrayDemo.java
import java.io.*;

public class ByteArrayDemo {
    public static void main(String[] args) throws IOException {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        out.write("Hello".getBytes());
        out.write(' ');
        out.write("memory".getBytes());

        byte[] data = out.toByteArray();
        System.out.println("Bytes stored: " + data.length);
        System.out.println("As text: " + out.toString());

        ByteArrayInputStream in = new ByteArrayInputStream(data);
        int b;
        System.out.print("Read back: ");
        while ((b = in.read()) != -1) {
            System.out.print((char) b);
        }
        System.out.println();
    }
}
Bytes stored: 12
As text: Hello memory
Read back: Hello memory
```

**Use:** testing code without real files, building data before sending it over a network.

## 3.2 StringReader and StringWriter

**Analogy:** A **text message pretending to be a file**. A String can be read like a file, and text can be collected into a String like writing to a file.

```java
// File: StringReaderWriterDemo.java
import java.io.*;

public class StringReaderWriterDemo {
    public static void main(String[] args) throws IOException {
        // StringReader: treat a String as a source of characters
        String text = "Asha\nRavi\nMeena";
        try (BufferedReader br = new BufferedReader(new StringReader(text))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println("Read: " + line);
            }
        }

        // StringWriter: collect output in a String
        StringWriter sw = new StringWriter();
        PrintWriter pw = new PrintWriter(sw);
        pw.println("Hello");
        pw.println("World");
        pw.flush();
        System.out.println("Collected text:");
        System.out.print(sw.toString());
    }
}
Read: Asha
Read: Ravi
Read: Meena
Collected text:
Hello
World
```

## 3.3 LineNumberReader

**Analogy:** A reader who also **counts the page lines for you** while reading.

It is a `BufferedReader` with an extra method `getLineNumber()`.

```java
// File: LineNumberDemo.java
import java.io.*;

public class LineNumberDemo {
    public static void main(String[] args) throws IOException {
        try (PrintWriter pw = new PrintWriter("poem.txt")) {
            pw.println("Roses are red");
            pw.println("Violets are blue");
            pw.println("Java is fun");
        }

        try (LineNumberReader lnr = new LineNumberReader(new FileReader("poem.txt"))) {
            String line;
            while ((line = lnr.readLine()) != null) {
                System.out.println(lnr.getLineNumber() + ": " + line);
            }
        }
        new File("poem.txt").delete();
    }
}
1: Roses are red
2: Violets are blue
3: Java is fun
```

## 3.4 SequenceInputStream

**Analogy:** **Joining two train coaches**. You walk through the first coach and then continue into the second without stopping. It reads two (or more) input streams one after another as if they were one.

```java
// File: SequenceDemo.java
import java.io.*;

public class SequenceDemo {
    public static void main(String[] args) throws IOException {
        try (FileWriter w = new FileWriter("part1.txt")) {
            w.write("Hello ");
        }
        try (FileWriter w = new FileWriter("part2.txt")) {
            w.write("World");
        }

        try (SequenceInputStream sis = new SequenceInputStream(
                 new FileInputStream("part1.txt"),
                 new FileInputStream("part2.txt"))) {
            int b;
            while ((b = sis.read()) != -1) {
                System.out.print((char) b);
            }
            System.out.println();
        }
        new File("part1.txt").delete();
        new File("part2.txt").delete();
    }
}
Hello World
```

**Use:** joining (merging) files.

## 3.5 FilenameFilter

**Analogy:** A **sieve**. You pour all files through it and only the files that pass your rule come out (for example, only `.txt` files).

`FilenameFilter` is an interface with one method: `accept(File dir, String name)`. Return `true` to keep the file. We pass it to `list()`. Here we write it as an anonymous inner class (you already know inner classes).

```java
// File: FilterDemo.java
import java.io.*;
import java.util.Arrays;

public class FilterDemo {
    public static void main(String[] args) throws IOException {
        File folder = new File("filterdemo");
        folder.mkdir();
        new File(folder, "a.txt").createNewFile();
        new File(folder, "b.txt").createNewFile();
        new File(folder, "c.java").createNewFile();
        new File(folder, "d.txt").createNewFile();

        String[] txtFiles = folder.list(new FilenameFilter() {
            public boolean accept(File dir, String name) {
                return name.endsWith(".txt");
            }
        });

        Arrays.sort(txtFiles);
        System.out.println("Only .txt files:");
        for (String n : txtFiles) {
            System.out.println("  " + n);
        }

        // clean up
        for (String n : folder.list()) {
            new File(folder, n).delete();
        }
        folder.delete();
    }
}
Only .txt files:
  a.txt
  b.txt
  d.txt
```

## 3.6 Properties

**Analogy:** The **settings page of a mobile app**: a list of "name = value" pairs like `theme = dark`, `language = English`. `Properties` stores such settings in a file and loads them back.

- Package: `java.util`.
- File format is `key=value`, one per line. Usually saved with the `.properties` extension.
- `getProperty(key, defaultValue)` gives a default when the key is missing.

```java
// File: PropertiesDemo.java
import java.io.*;
import java.util.Properties;

public class PropertiesDemo {
    public static void main(String[] args) throws IOException {
        Properties p = new Properties();
        p.setProperty("user", "admin");
        p.setProperty("theme", "dark");

        try (FileWriter w = new FileWriter("config.properties")) {
            p.store(w, "My settings");
        }

        Properties q = new Properties();
        try (FileReader r = new FileReader("config.properties")) {
            q.load(r);
        }

        System.out.println("user     = " + q.getProperty("user"));
        System.out.println("theme    = " + q.getProperty("theme"));
        System.out.println("language = " + q.getProperty("language", "English"));  // default
        new File("config.properties").delete();
    }
}
user     = admin
theme    = dark
language = English
```

**Use:** database user name and password, port numbers, app settings. Programs read them so the settings can change without changing the code.

## 3.7 GZIPOutputStream, GZIPInputStream, ZipOutputStream, ZipInputStream

**Analogy:** A **vacuum bag** for clothes. The same clothes take less space. Unzip the bag and you get the same clothes back.

- GZIP compresses **one** stream (.gz).
- ZIP can hold **many files** inside one archive (.zip). Each file inside is a `ZipEntry`.
- Package: `java.util.zip`.

### Example 1: GZIP

```java
// File: GzipDemo.java
import java.io.*;
import java.util.zip.*;

public class GzipDemo {
    public static void main(String[] args) throws IOException {
        // Create a file with repeated text (repeated text compresses well)
        try (PrintWriter pw = new PrintWriter("big.txt")) {
            for (int i = 0; i < 200; i++) {
                pw.println("Java file handling is easy");
            }
        }

        // Compress big.txt into big.txt.gz
        try (FileInputStream in = new FileInputStream("big.txt");
             GZIPOutputStream out = new GZIPOutputStream(new FileOutputStream("big.txt.gz"))) {
            byte[] buf = new byte[1024];
            int n;
            while ((n = in.read(buf)) != -1) {
                out.write(buf, 0, n);
            }
        }
        System.out.println("Compressed file is smaller? "
                + (new File("big.txt.gz").length() < new File("big.txt").length()));

        // Uncompress and show the first line
        try (BufferedReader br = new BufferedReader(new InputStreamReader(
                 new GZIPInputStream(new FileInputStream("big.txt.gz"))))) {
            System.out.println("First line after uncompress: " + br.readLine());
        }
        new File("big.txt").delete();
        new File("big.txt.gz").delete();
    }
}
Compressed file is smaller? true
First line after uncompress: Java file handling is easy
```

### Example 2: ZIP with two files inside

```java
// File: ZipDemo.java
import java.io.*;
import java.util.zip.*;

public class ZipDemo {
    public static void main(String[] args) throws IOException {
        try (ZipOutputStream zos = new ZipOutputStream(new FileOutputStream("my.zip"))) {
            zos.putNextEntry(new ZipEntry("hello.txt"));
            zos.write("Hello from the zip".getBytes());
            zos.closeEntry();

            zos.putNextEntry(new ZipEntry("data.txt"));
            zos.write("12345".getBytes());
            zos.closeEntry();
        }

        try (ZipInputStream zis = new ZipInputStream(new FileInputStream("my.zip"))) {
            ZipEntry entry;
            while ((entry = zis.getNextEntry()) != null) {
                System.out.println("Entry: " + entry.getName());
            }
        }
        new File("my.zip").delete();
    }
}
Entry: hello.txt
Entry: data.txt
```

------

# PART 4: Class Activity - Student Record System

This one small project uses many classes together:

- `Student` + `Serializable` + `transient` (serialization)
- `ObjectOutputStream` / `ObjectInputStream` (save and load objects)
- `PrintWriter` (export a report)
- `BufferedReader` (display the report)
- `File` (check the file exists, delete at the end)

```java
// File: StudentRecordSystem.java
import java.io.*;

class Student implements Serializable {
    private static final long serialVersionUID = 1L;

    int roll;
    String name;
    double marks;

    Student(int roll, String name, double marks) {
        this.roll = roll;
        this.name = name;
        this.marks = marks;
    }
}

public class StudentRecordSystem {

    static void saveStudents(Student[] list, String fileName) throws IOException {
        try (ObjectOutputStream out =
                 new ObjectOutputStream(new FileOutputStream(fileName))) {
            out.writeObject(list);
        }
    }

    static Student[] loadStudents(String fileName) throws IOException, ClassNotFoundException {
        try (ObjectInputStream in =
                 new ObjectInputStream(new FileInputStream(fileName))) {
            return (Student[]) in.readObject();
        }
    }

    static void exportReport(Student[] list, String reportName) throws IOException {
        try (PrintWriter pw = new PrintWriter(reportName)) {
            pw.println("ROLL  NAME        MARKS");
            pw.println("----------------------");
            double total = 0;
            for (Student s : list) {
                pw.printf("%-5d %-10s %6.1f%n", s.roll, s.name, s.marks);
                total += s.marks;
            }
            pw.println("----------------------");
            pw.printf("Average marks: %.2f%n", total / list.length);
        }
    }

    public static void main(String[] args) throws IOException, ClassNotFoundException {
        Student[] list = {
            new Student(1, "Asha", 85.5),
            new Student(2, "Ravi", 72.0),
            new Student(3, "Meena", 90.0)
        };

        // 1. Save objects
        saveStudents(list, "students.dat");
        System.out.println("Saved. File exists? " + new File("students.dat").exists());

        // 2. Load objects (as if the program was started again)
        Student[] loaded = loadStudents("students.dat");
        System.out.println("Loaded " + loaded.length + " students.");

        // 3. Export a text report
        exportReport(loaded, "report.txt");

        // 4. Show the report
        System.out.println();
        try (BufferedReader br = new BufferedReader(new FileReader("report.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        }

        new File("students.dat").delete();
        new File("report.txt").delete();
    }
}
Saved. File exists? true
Loaded 3 students.

ROLL  NAME        MARKS
----------------------
1     Asha         85.5
2     Ravi         72.0
3     Meena        90.0
----------------------
Average marks: 82.50
```

**Ideas for students to extend:**

1. Add a menu (add student / show all / search by roll / exit).
2. Keep the data file between runs, so students added today are still there tomorrow.
3. Make the password field `transient`.
4. Add a `Files.copy()` backup of `students.dat`.

------

# PART 5: Quick Revision

## 5.1 Which class should I use?

| I want to...                                                 | Use                                        |
| ------------------------------------------------------------ | ------------------------------------------ |
| check if a file exists, create/delete a file or folder, list a folder | `File`                                     |
| write plain text                                             | `FileWriter` (or `PrintWriter`)            |
| read plain text, one character at a time                     | `FileReader`                               |
| read plain text, line by line                                | `BufferedReader`                           |
| write text fast, with new lines                              | `BufferedWriter`                           |
| write formatted text like `System.out`                       | `PrintWriter`                              |
| read words and numbers from a file                           | `Scanner`                                  |
| copy a photo / PDF / any file                                | `FileInputStream` + `FileOutputStream`     |
| save int, double, String in compact form                     | `DataOutputStream` / `DataInputStream`     |
| save a whole object                                          | `ObjectOutputStream` / `ObjectInputStream` |
| jump to the middle of a file and update it                   | `RandomAccessFile`                         |
| read the keyboard line by line (old style)                   | `InputStreamReader` + `BufferedReader`     |
| choose UTF-8 / other encoding                                | `InputStreamReader` / `OutputStreamWriter` |
| redirect `System.out` to a file                              | `PrintStream`                              |
| do a job in one line (modern way)                            | `Files` and `Path`                         |
| keep settings in `key=value` form                            | `Properties`                               |
| compress / zip                                               | `GZIP...` / `Zip...` streams               |

## 5.2 Family tree (short)

```
Byte streams                        Character streams
-------------------------------     -------------------------------
InputStream                         Reader
  FileInputStream                     FileReader
  BufferedInputStream                 BufferedReader
  DataInputStream                       LineNumberReader
  ObjectInputStream                   InputStreamReader  (bridge)
  ByteArrayInputStream                StringReader
  SequenceInputStream
  GZIPInputStream, ZipInputStream

OutputStream                        Writer
  FileOutputStream                    FileWriter
  BufferedOutputStream                BufferedWriter
  DataOutputStream                    OutputStreamWriter (bridge)
  ObjectOutputStream                  PrintWriter
  ByteArrayOutputStream               StringWriter
  PrintStream
  GZIPOutputStream, ZipOutputStream

Separate classes (not streams): File, RandomAccessFile, Scanner, Properties, Path, Files
```

## 5.3 Common mistakes

1. Forgetting `close()` -> data is lost or the file stays locked. Use try-with-resources.
2. Thinking `new File("a.txt")` creates the file. It does not. Use `createNewFile()`.
3. Using `FileWriter("a.txt")` when you wanted to add at the end. Use `FileWriter("a.txt", true)`.
4. Using a character stream (`FileReader`) to copy an image. Use byte streams.
5. Reading Data streams in a different order than they were written.
6. Forgetting `implements Serializable` -> `NotSerializableException`.
7. Using `out.write(buffer)` instead of `out.write(buffer, 0, n)` while copying. The last block will have extra junk bytes.
8. Putting `catch (IOException e)` before `catch (FileNotFoundException e)`. Child first, then parent.
9. Wrong file path. The relative path `"a.txt"` means "in the folder where the program is run".

## 5.4 Practice questions

Theory:

1. What is a stream? Explain byte stream and character stream with an example of each.
2. Does the `File` class read or write file content? Explain what it does.
3. What is serialization? What is the use of the `transient` keyword?
4. Difference between `FileReader` and `BufferedReader`.
5. Why do we use `flush()` and `close()`?
6. Write the difference between `PrintWriter` and `PrintStream`.
7. What is the benefit of try-with-resources?

Programs:

1. Write a program that counts the number of lines and words in a text file.
2. Write a program to copy a file using `FileInputStream` and `FileOutputStream`.
3. Write a program to store 5 student objects in a file and read them back.
4. Using `RandomAccessFile`, write 5 numbers and then change the 4th number.
5. Write a program to list only `.java` files of a folder.