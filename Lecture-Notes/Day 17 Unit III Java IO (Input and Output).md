# Unit III: Java I/O (Input and Output)

- Syllabus line: *Use of InputStream, OutputStream, Reader and Writer classes for reading from and writing data into disk files.*
- These notes are in simple English. Each idea starts with a real-life example, then the "why", then the "how" with code.
- Before this topic, students should know: String class, Wrapper classes (`parseInt`), and basic exception handling (try, catch).

------

## 1. Why do we need I/O?

Up to now, our programs keep data in **variables**. Variables live in memory (RAM). When the program ends, all data is gone.

**Analogy:** a variable is like a slate. When you leave the room, the slate is wiped. A **file** is like a notebook kept on a shelf. It stays there after you leave, and you can read it again tomorrow.

So we need I/O when:

1. We want to **save** data (student marks, bank records) so it is not lost.
2. We want to **read** data that already exists (a list of names in a file).

**I/O** means **Input and Output**:

- **Input** = data coming **into** the program.
- **Output** = data going **out of** the program.

All the classes for this are in the package `java.io`.

```java
import java.io.*;
```

------

## 2. What is a stream?

A **stream** is a **path through which data flows**, one piece after another.

**Analogy: a water pipe.** Water enters at one end and comes out at the other end. You do not carry the whole tank at once. It flows continuously, bit by bit.

In Java, data flows between your program and some place: a file, the keyboard, the screen, or the network. The pipe is the stream.

You already use streams without knowing:

| Stream       | What it is                     |
| ------------ | ------------------------------ |
| `System.in`  | input stream from the keyboard |
| `System.out` | output stream to the screen    |

------

## 3. Input stream and output stream (direction)

The direction is always seen **from the program's side**.

| Type          | Data flows      | Example                 |
| ------------- | --------------- | ----------------------- |
| Input stream  | file to program | **reading** from a file |
| Output stream | program to file | **writing** into a file |

Easy way to remember:

- Read from file = Input
- Write to file = Output

```
  READING:   [ File ] ------> (input stream) ------> [ Program ]
  WRITING:   [ Program ] ---> (output stream) -----> [ File ]
```

------

## 4. Two kinds of streams: byte streams and character streams

This is the part that confuses students most. Go slowly.

|              | Byte streams                                | Character streams                     |
| ------------ | ------------------------------------------- | ------------------------------------- |
| Handles      | raw data, one **byte** at a time            | **text**, one **character** at a time |
| Works with   | any file: images, videos, PDFs, music, text | text files only (like .txt)           |
| Base classes | `InputStream`, `OutputStream`               | `Reader`, `Writer`                    |

**Analogy:** a courier company can carry anything in a sealed box (clothes, phone, photo). That is the byte stream. A letter-reading service understands only written letters and reads them as words. That is the character stream.

**Why two kinds?** Text may contain many different characters (including Hindi and other languages). One character can take more than one byte. Character streams take care of this for us, so they are easier for text. For images and other non-text files, we must use byte streams.

**Easy memory trick:**

- Name has **Stream** (InputStream, OutputStream) means bytes.
- Name has **Reader or Writer** means characters.

------

## 5. The four main classes

|                       | Reading (input) | Writing (output) |
| --------------------- | --------------- | ---------------- |
| **Byte streams**      | `InputStream`   | `OutputStream`   |
| **Character streams** | `Reader`        | `Writer`         |

These four are **abstract classes**. They only describe the idea. We cannot create an object of them directly. We use their **child classes** that do the real work.

### Child classes for disk files

| Base class     | Child class for files |
| -------------- | --------------------- |
| `InputStream`  | `FileInputStream`     |
| `OutputStream` | `FileOutputStream`    |
| `Reader`       | `FileReader`          |
| `Writer`       | `FileWriter`          |

"File" in the name means: this one connects to a disk file.

### Main methods

| Class                               | Main methods               | Meaning                                    |
| ----------------------------------- | -------------------------- | ------------------------------------------ |
| `InputStream` / `FileInputStream`   | `read()`, `close()`        | reads one byte, gives `-1` at the end      |
| `OutputStream` / `FileOutputStream` | `write(int b)`, `close()`  | writes one byte                            |
| `Reader` / `FileReader`             | `read()`, `close()`        | reads one character, gives `-1` at the end |
| `Writer` / `FileWriter`             | `write(String)`, `close()` | writes text                                |

Note: `read()` returns an `int`. It returns the code of the byte or character, and `-1` when there is no more data. This `-1` is the signal "end of file".

------

## 6. Writing text to a file (FileWriter)

```java
import java.io.FileWriter;
import java.io.IOException;

public class WriteDemo {
    public static void main(String[] args) {
        try {
            FileWriter fw = new FileWriter("marks.txt");
            fw.write("Ravi,78\n");
            fw.write("Sita,85\n");
            fw.close();
            System.out.println("Data saved.");
        } catch (IOException e) {
            System.out.println("Problem: " + e.getMessage());
        }
    }
}
```

What happens, step by step:

1. `new FileWriter("marks.txt")` opens the pipe to the file. If the file does not exist, Java creates it.
2. `write(...)` sends text through the pipe into the file.
3. `\n` means "new line", so each record goes on its own line.
4. `close()` closes the pipe, like closing a tap.

The file is created in the **current working folder** of the program (if we give only a name, with no folder path).

### Overwrite or append?

By default, `FileWriter` **erases the old content** and writes new content.

```java
new FileWriter("marks.txt");          // overwrite (old content is lost)
new FileWriter("marks.txt", true);    // append (new text is added at the end)
```

Warn students: running the program again with the first form will wipe the old data.

------

## 7. Reading text from a file (FileReader)

```java
import java.io.FileReader;
import java.io.IOException;

public class ReadDemo {
    public static void main(String[] args) {
        try {
            FileReader fr = new FileReader("marks.txt");
            int ch;
            while ((ch = fr.read()) != -1) {
                System.out.print((char) ch);
            }
            fr.close();
        } catch (IOException e) {
            System.out.println("Problem: " + e.getMessage());
        }
    }
}
```

What happens:

1. `read()` takes **one character** from the pipe and gives its number code as an `int`.
2. When the file is finished, `read()` gives **-1**.
3. `(char) ch` changes the number code back into a character so that we can print it.

The line `while ((ch = fr.read()) != -1)` does two things in one line: it reads a character into `ch`, and then checks if it is `-1`. Explain this line slowly, because it looks strange to beginners.

Reading one character at a time is slow. See section 10 for the better way.

------

## 8. Why try-catch? (IOException)

Files are outside our program. Many things can go wrong:

1. The file does not exist.
2. The folder name is wrong.
3. The disk is full, or we have no permission.

Java forces us to be ready for such problems. File methods can throw `IOException`. We must either:

- use **try-catch**, or
- declare `throws IOException` in the method.

`FileNotFoundException` is a kind of `IOException`. It comes when we try to read a file that does not exist.

```java
try {
    FileReader fr = new FileReader("nofile.txt");
} catch (FileNotFoundException e) {
    System.out.println("File not found");
}
```

------

## 9. Always close the stream (try-with-resources)

We must always close a stream. If we do not:

- the file may stay locked, and
- written data may not be saved fully.

**Problem with `close()` inside the try block:** if an error comes before it, `close()` is skipped.

**Modern solution: try-with-resources.** Java closes the stream automatically, even if an error comes:

```java
try (FileWriter fw = new FileWriter("marks.txt")) {
    fw.write("Ravi,78\n");
} catch (IOException e) {
    System.out.println("Problem: " + e.getMessage());
}
```

The stream is declared inside the round brackets after `try`. When the block ends (with or without error), Java calls `close()` itself. Students should use this style.

------

## 10. Buffered streams (faster and easier)

**Analogy:** carrying water from a well to your home. One cup at a time is slow. Using a big bucket (a buffer) is faster. A buffered stream collects data in a bucket and moves it in bigger chunks.

A buffered stream does not connect to a file by itself. It is **wrapped around** another stream, like a bucket put around a pipe:

```java
BufferedReader br = new BufferedReader(new FileReader("marks.txt"));
BufferedWriter bw = new BufferedWriter(new FileWriter("marks.txt"));
```

### BufferedReader: read a whole line at once

```java
import java.io.*;

public class ReadLines {
    public static void main(String[] args) {
        try (BufferedReader br = new BufferedReader(new FileReader("marks.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                int marks = Integer.parseInt(parts[1]);
                System.out.println(parts[0] + " scored " + marks);
            }
        } catch (IOException e) {
            System.out.println("Problem: " + e.getMessage());
        }
    }
}
```

- `readLine()` gives one full line as a String, and gives `null` at the end of the file.
- `split(",")` is from the **String class**.
- `Integer.parseInt()` is from the **Wrapper classes**.

This example shows the whole unit working together.

### BufferedWriter: write faster

```java
try (BufferedWriter bw = new BufferedWriter(new FileWriter("marks.txt"))) {
    bw.write("Ravi,78");
    bw.newLine();            // goes to the next line (works on every computer)
    bw.write("Sita,85");
    bw.newLine();
} catch (IOException e) {
    System.out.println("Problem: " + e.getMessage());
}
```

### Quick table: end of file signals

| Method       | Gives at the end of file |
| ------------ | ------------------------ |
| `read()`     | `-1`                     |
| `readLine()` | `null`                   |

------

## 11. Byte streams for non-text files (copy a file)

Same idea, but with bytes. Example: copy any file, even a photo.

```java
import java.io.*;

public class CopyFile {
    public static void main(String[] args) {
        try (FileInputStream in = new FileInputStream("photo.jpg");
             FileOutputStream out = new FileOutputStream("copy.jpg")) {
            int b;
            while ((b = in.read()) != -1) {
                out.write(b);
            }
            System.out.println("File copied.");
        } catch (IOException e) {
            System.out.println("Problem: " + e.getMessage());
        }
    }
}
```

- `in.read()` gives one **byte** (a value from 0 to 255), or -1 at the end.
- `out.write(b)` writes one byte.
- Two streams are declared in the try brackets, separated by a semicolon. Both are closed automatically.

### Faster way: copy using a byte array (a bucket)

```java
byte[] buffer = new byte[1024];
int count;
while ((count = in.read(buffer)) != -1) {
    out.write(buffer, 0, count);
}
```

- `in.read(buffer)` reads up to 1024 bytes at once, and returns how many bytes it really read (`count`).
- `out.write(buffer, 0, count)` writes exactly those `count` bytes.

------

## 12. Byte stream or character stream? (how to choose)

| File type                                | Use                                        |
| ---------------------------------------- | ------------------------------------------ |
| Text file (.txt, .csv)                   | `FileReader`, `FileWriter` (with Buffered) |
| Image, video, PDF, music, any other file | `FileInputStream`, `FileOutputStream`      |

Do not read an image with FileReader. It will damage the data.

------

## 13. Summary

1. A variable disappears when the program ends. A file stays. I/O lets us save and read data.
2. A stream is a pipe through which data flows.
3. Input stream: data into the program (reading). Output stream: data out of the program (writing).
4. Byte streams (`InputStream`, `OutputStream`) work for any file. Character streams (`Reader`, `Writer`) are for text files.
5. These four are abstract. For files we use `FileInputStream`, `FileOutputStream`, `FileReader`, `FileWriter`.
6. `read()` gives -1 at the end of file. `readLine()` gives null at the end of file.
7. I/O can fail, so we use try-catch with `IOException`, and try-with-resources to close the stream automatically.
8. `BufferedReader` and `BufferedWriter` make text I/O faster, and `BufferedReader` can read whole lines.

------

## 14. Find the output / spot the mistake

**Q1.** A program runs this code two times. What is in `a.txt` after the second run?

```java
FileWriter fw = new FileWriter("a.txt");
fw.write("Hello\n");
fw.close();
```

Answer: only one `Hello`. The default mode overwrites, so the old content is erased each time.

**Q2.** Same code, but with `new FileWriter("a.txt", true)`. What is in `a.txt` after two runs?

Answer: `Hello` on two lines. The `true` means append.

**Q3.** What is the problem here?

```java
FileReader fr = new FileReader("data.txt");
```

Answer: the code is not inside try-catch and has no `throws`. It will not compile, because `FileNotFoundException` (a kind of `IOException`) must be handled.

**Q4.** The file `data.txt` does not exist. What happens when we run `new FileReader("data.txt")`?

Answer: `FileNotFoundException` is thrown.

**Q5.** What does `read()` return when the file has ended?

Answer: `-1`.

**Q6.** What does `readLine()` return when the file has ended?

Answer: `null`.

**Q7.** The file `marks.txt` has this content:

```
Ravi,78
Sita,85
```

What does this print?

```java
try (BufferedReader br = new BufferedReader(new FileReader("marks.txt"))) {
    String line;
    int total = 0;
    while ((line = br.readLine()) != null) {
        total += Integer.parseInt(line.split(",")[1]);
    }
    System.out.println(total);
} catch (IOException e) {
    System.out.println("Error");
}
```

Answer: `163` (78 + 85).

------

## 15. Practice questions

### Theory

1. What is a stream? Explain with an example.
2. Difference between input stream and output stream.
3. Difference between byte streams and character streams.
4. Name the four base classes of Java I/O. Why can we not create their objects directly?
5. Why do we need try-catch with file handling?
6. What is try-with-resources? What is its benefit?
7. What is the use of `BufferedReader`?
8. How does `FileWriter` behave if the file already exists? How do we append?

### Programs

1. Write a program that writes your name and city into a file using `FileWriter`.
2. Write a program that reads a text file and prints it on the screen.
3. Write a program that reads a text file and counts the number of lines.
4. Write a program that copies one text file into another using `FileReader` and `FileWriter`.
5. Write a program that copies an image file using `FileInputStream` and `FileOutputStream`.
6. A file has lines like `Ravi,78`. Read it with `BufferedReader`, and print the average marks.

### Harder applied question

Write a program that first saves the names and marks of 3 students into `marks.txt` (using `BufferedWriter`). Then it reads the file back, finds the student with the highest marks, and writes the result into a second file `topper.txt`. Handle exceptions properly, and skip any line with wrong marks without stopping the program.