# Unit V (Part 2): Creating and Running an Executable JAR File

**Part 2 covers:** what a JAR file is, how to create one with the `jar` tool, the manifest file, how to make a JAR that runs with one command, how to put other files and other JAR files to use, and the common errors.

**How to use these notes:** Read the sections in order. Each new idea starts with a real-life example, then the explanation, then a demo. Every command in these notes was run for real, and the output shown is the real output. (Small things like the `Created-By` line may be different on your computer.)

------

## 0. The learning path

1. The basics you need first (how a program runs, packages, classpath, and the problem of many files)
2. What is a JAR file?
3. The `jar` tool
4. The manifest file
5. Demo 1: our first executable JAR
6. Demo 2: packages and files inside the JAR
7. Demo 3: a JAR that uses another JAR
8. Other ways to run a JAR
9. Common errors and how to fix them
10. Revision points
11. Practice questions

------

## 1. The basics you need first

### 1.1 How a Java program normally runs

| Step | What we do                    | What we get                  |
| ---- | ----------------------------- | ---------------------------- |
| 1    | Write the program             | `Main.java` (source file)    |
| 2    | Compile it: `javac Main.java` | `Main.class` (bytecode file) |
| 3    | Run it: `java Main`           | The output                   |

The JVM runs `.class` files, not `.java` files.

### 1.2 Packages and folders

A **package** is a folder name that groups related classes. A class called `Main` in the package `com.college.app` is stored in the folder `com/college/app/` as `Main.class`.

Its **full name** (fully qualified name) is `com.college.app.Main`.

Real-life example: two students may both be called "Asha". We tell them apart by their full name (first name and surname). In the same way, a package name helps to tell two classes with the same name apart.

### 1.3 The classpath

**Real-life example:** A librarian has a card that lists the shelves to search. The librarian looks only on those shelves.

The **classpath** is the list of places (folders or JAR files) where Java looks for `.class` files.

1. By default, Java looks in the **current folder**.
2. We can set our own list with `-cp`. For example: `java -cp lib/mathutil.jar;. Main`
3. The separator between places is a semicolon `;` on Windows, and a colon `:` on Linux and Mac.

### 1.4 The problem: sharing a program

A real program is not one file. It can have 20 or more `.class` files in different package folders, plus pictures, text files and library files.

**Real-life example:** You must submit a school project.

1. You can hand over 20 loose pages. Some pages will get lost, and the teacher must put them in the right order.
2. Or you can put everything in **one sealed envelope** with a label "Start from page 1". This is much easier.

Loose files have these problems:

1. It is easy to lose one file.
2. The folder structure must be exactly right.
3. It is hard to send or download.
4. The user must know **which class to run** and **how**.

A JAR file solves all of these.

### 1.5 Check yourself before moving on

1. What is the full name of a class `Helper` in the package `com.college.util`? In which folder is its `.class` file stored?
2. What is the classpath?
3. Why is it difficult to share a program as many loose files?

------

## 2. What is a JAR file?

A **JAR** file (Java ARchive) is **one file that holds many files together**: your `.class` files, and any other files your program needs.

**Real-life example:** A sealed suitcase for a trip. Everything is packed inside in order, and there is a label on it.

**Important points:**

1. The extension is `.jar`.
2. It is based on the **ZIP format**. If you rename `app.jar` to `app.zip`, any ZIP tool can open it and show what is inside.
3. The files inside are **compressed**, so the file is smaller.
4. It keeps the **folder structure** (the package folders).
5. Inside it, there is a special folder **`META-INF`**. It has a file named **`MANIFEST.MF`**, which holds information about the JAR.

**Why we use JAR files:**

1. **One file** instead of many. Easy to share, copy and download.
2. **Smaller**, because of compression.
3. **Easy to run**: one command.
4. It is the **standard way to share libraries**.
5. It can carry version information and can be digitally signed.

### Two kinds of JAR files

**Real-life example:** A **toolbox** versus a **ready-made machine**.

| Kind               | What it is                                                   | How we use it                             |
| ------------------ | ------------------------------------------------------------ | ----------------------------------------- |
| **Library JAR**    | A toolbox of classes for other programs to use. It has no starting point. | We add it to the classpath of our program |
| **Executable JAR** | A complete program. Its manifest says which class to start with (`Main-Class`). | `java -jar name.jar`                      |

The MySQL Connector/J file from our JDBC notes is a **library JAR**. Our own program that we pack to run with one command is an **executable JAR**. In this part, we learn to make the second kind.

------

## 3. The `jar` tool

The `jar` tool comes with the JDK (it is in the same folder as `javac`). The basic format is:

```
jar options jarfile [manifestfile] [-C folder] files
```

### 3.1 Options (letters)

| Option      | Meaning                                                      | Remember as       |
| ----------- | ------------------------------------------------------------ | ----------------- |
| `c`         | **Create** a new JAR file                                    | **c**reate        |
| `f`         | The **file** name of the JAR comes next                      | **f**ile          |
| `v`         | Show details while working (verbose)                         | **v**erbose       |
| `t`         | Show the **table of contents** (list what is inside)         | **t**able         |
| `x`         | **Extract** (unpack) the files                               | e**x**tract       |
| `u`         | **Update** an existing JAR (add or change files)             | **u**pdate        |
| `m`         | Include a **manifest** file that we wrote                    | **m**anifest      |
| `e`         | Set the **entry point** (the main class). The tool writes `Main-Class` for us. | **e**ntry         |
| `-C folder` | **Change** to a folder first, then add the files from there  | **C**hange folder |

### 3.2 The commands we use most

| Job                                     | Command                                                 |
| --------------------------------------- | ------------------------------------------------------- |
| Create a plain JAR                      | `jar cf app.jar Main.class Greeter.class`               |
| Create an **executable** JAR (shortcut) | `jar cfe app.jar Main Main.class Greeter.class`         |
| Create with our own manifest file       | `jar cfm app.jar manifest.txt Main.class Greeter.class` |
| List the contents                       | `jar tf app.jar`                                        |
| Extract everything                      | `jar xf app.jar`                                        |
| Extract one file                        | `jar xf app.jar META-INF/MANIFEST.MF`                   |
| Add or change a file                    | `jar uf app.jar Extra.class`                            |

### 3.3 One rule about the order of letters

The **order of the letters** decides the **order of the names** that follow.

1. `jar cfm app.jar manifest.txt ...` : the letters are `f` then `m`, so we write the **jar name first**, then the manifest file.
2. `jar cmf manifest.txt app.jar ...` : the letters are `m` then `f`, so we write the **manifest first**, then the jar name.

Both work. Just keep the order of the letters and the names the same. In these notes we use `cfm`.

------

## 4. The manifest file

**Real-life example:** The label on a box that says "Open here. Start with the Main class."

The manifest is a small text file inside the JAR, at `META-INF/MANIFEST.MF`. It contains **headers** in the form `Name: value`.

| Header             | Meaning                                                      |
| ------------------ | ------------------------------------------------------------ |
| `Manifest-Version` | The manifest format version (the tool adds this)             |
| `Created-By`       | Which Java version made the JAR (the tool adds this)         |
| **`Main-Class`**   | The class that has `main()`. This makes the JAR **executable**. |
| **`Class-Path`**   | Other JAR files this program needs (see Demo 3)              |

### Rules for writing our own manifest text file

1. One header per line: the name, a colon, **one space**, then the value. Example: `Main-Class: Main`
2. The value of `Main-Class` is the **full class name**, with **no** `.class` at the end. For a class in a package, write `com.college.app.Main`.
3. The file **must end with a new line**. Press **Enter** after the last line. If you do not, Java ignores the last line (we will see this error in Section 9).
4. In `Class-Path`, write the names of JAR files separated by **spaces**. The paths are **relative to the location of the JAR file**. Use forward slashes `/`.

The `jar` tool takes our lines and adds them to the real `MANIFEST.MF` that it creates.

**The `e` option is a shortcut.** `jar cfe app.jar Main ...` writes `Main-Class: Main` into the manifest for us. We use our own manifest file (`m` option) when we need more headers, like `Class-Path`.

------

## 5. Demo 1: our first executable JAR

### The program

Two classes in one folder, with no package. The folder `demo1` has these files:

```
demo1/
  Greeter.java
  Main.java
public class Greeter {

    public static String greet(String name) {
        return "Hello, " + name + "! Welcome to Java JAR files.";
    }
}
public class Main {

    public static void main(String[] args) {
        String name = "Student";
        if (args.length > 0) {
            name = args[0];          // a name typed after the jar file name
        }
        System.out.println(Greeter.greet(name));
    }
}
```

### Step 1: Compile

```
javac Main.java Greeter.java
```

This gives `Main.class` and `Greeter.class`.

### Step 2: Create the executable JAR

```
jar cfe app.jar Main Main.class Greeter.class
```

Let us read this command part by part:

1. `jar` : the tool.
2. `c` : create a new JAR.
3. `f` : the file name comes next, which is `app.jar`.
4. `e` : the entry point comes next, which is `Main`. This is the class that has `main()`.
5. `Main.class Greeter.class` : the files to put inside.

### Step 3: Run it with one command

```
java -jar app.jar
```

**Output:**

```
Hello, Student! Welcome to Java JAR files.
```

We can also give a name after the jar file. It goes to `args[0]` of `main()`:

```
java -jar app.jar Ananya
```

**Output:**

```
Hello, Ananya! Welcome to Java JAR files.
```

### Step 4: Look inside the JAR

```
jar tf app.jar
```

**Output:**

```
META-INF/
META-INF/MANIFEST.MF
Main.class
Greeter.class
```

We see the `META-INF` folder with the manifest, and our two class files.

### Step 5: See the manifest

Extract only the manifest file, and display it. (On Windows use `type META-INF\MANIFEST.MF`. On Linux or Mac use `cat META-INF/MANIFEST.MF`.)

```
jar xf app.jar META-INF/MANIFEST.MF
```

**Contents of the manifest:**

```
Manifest-Version: 1.0
Created-By: 21.0.13.0.3 (Ubuntu)
Main-Class: Main
```

1. `Manifest-Version` and `Created-By` were added by the tool. Your `Created-By` value will be different.
2. `Main-Class: Main` was added because we used the `e` option.
3. The empty line at the end is normal.

### Step 6: The second method (our own manifest file)

Create a text file `manifest.txt` with this one line. **Press Enter at the end of the line.**

```
Main-Class: Main
```

Then use the `m` option:

```
jar cfm app2.jar manifest.txt Main.class Greeter.class
java -jar app2.jar
```

**Output:**

```
Hello, Student! Welcome to Java JAR files.
```

Both methods give the same result.

| Method     | Command                            | Use when                                |
| ---------- | ---------------------------------- | --------------------------------------- |
| `e` option | `jar cfe app.jar Main ...`         | We only need `Main-Class` (shortest)    |
| `m` option | `jar cfm app.jar manifest.txt ...` | We need more headers, like `Class-Path` |

**A useful fact:** After `app.jar` is built, it has everything it needs. You can delete the `.class` files, and `java -jar app.jar` still works. Just send `app.jar` to a friend.

------

## 6. Demo 2: packages and files inside the JAR

Real programs use packages and also need other files (text files, pictures, settings). Let us see both.

### The folder layout

```
demo2/
  welcome.txt
  src/
    com/college/app/Main.java
    com/college/util/Helper.java
package com.college.util;

public class Helper {

    public static String banner(String title) {
        return "=== " + title + " ===";
    }
}
package com.college.app;

import com.college.util.Helper;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class Main {

    public static void main(String[] args) throws IOException {
        System.out.println(Helper.banner("My College App"));

        // Read a text file that is stored INSIDE the jar
        InputStream in = Main.class.getResourceAsStream("/welcome.txt");
        if (in == null) {
            System.out.println("welcome.txt was not found");
            return;
        }

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(in))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        }
    }
}
```

**The text file `welcome.txt`:**

```text
Welcome to the JAR demo.
This text file is stored inside the jar file.
```

### Reading a file from inside the JAR

1. Files inside a JAR are **not normal files on the disk**. So `new FileReader("welcome.txt")` will not find them.
2. We use `Main.class.getResourceAsStream("/welcome.txt")`. It opens the file **from inside the JAR**.
3. The `/` at the start means "from the root of the JAR".
4. If the file is not found, it returns `null`, so we check for `null`.

### Step 1: Compile into a folder

```
mkdir out
javac -d out src/com/college/app/Main.java src/com/college/util/Helper.java
```

`-d out` means "put the compiled files in the folder `out`, and create the package folders there". After this, we have `out/com/college/app/Main.class` and `out/com/college/util/Helper.class`.

### Step 2: Copy the text file into `out`

Use `copy welcome.txt out` on Windows, or `cp welcome.txt out/` on Linux and Mac. Now everything we want in the JAR is inside `out`.

### Step 3: Create the JAR

```
jar cfe app.jar com.college.app.Main -C out .
```

1. `com.college.app.Main` is the **full name** of the main class (with the package).
2. `-C out .` means "go into the folder `out`, and add **everything** from there". The dot means "everything".
3. Without `-C` (we tried `jar cfe noC.jar com.college.app.Main out`), the files are stored as `out/com/college/...`. The package folders must start at the **top** of the JAR, so Java cannot find the class:

```
Error: Could not find or load main class com.college.app.Main
Caused by: java.lang.ClassNotFoundException: com.college.app.Main
```

### Step 4: Run it

```
java -jar app.jar
```

**Output:**

```
=== My College App ===
Welcome to the JAR demo.
This text file is stored inside the jar file.
```

### Step 5: Look inside

```
jar tf app.jar
```

**Output:**

```
META-INF/
META-INF/MANIFEST.MF
com/
com/college/
com/college/app/
com/college/app/Main.class
com/college/util/
com/college/util/Helper.class
welcome.txt
```

We see the package folders, both classes, and `welcome.txt` at the top.

**It works from any folder.** We also ran the same JAR from a different folder, and it gave the same output, because everything is inside the JAR.

### A common mistake: the main class name without the package

If we write only `Main` instead of the full name:

```
jar cfe bad.jar Main -C out .
java -jar bad.jar
```

**Output:**

```
Error: Could not find or load main class Main
Caused by: java.lang.ClassNotFoundException: Main
```

The class is really `com.college.app.Main`, so Java cannot find `Main`.

------

## 7. Demo 3: a JAR that uses another JAR

**The story:** Our program `Calc` uses a class `MathUtil` from a **library JAR**. This is just like using the MySQL driver JAR in a JDBC program.

### The folder layout

```
demo3/
  Calc.java
  manifest.txt
  libsrc/com/college/mathutil/MathUtil.java
  lib/                     (the library jar will go here)
```

**The library class:**

```java
package com.college.mathutil;

public class MathUtil {

    public static int square(int x) {
        return x * x;
    }

    public static int cube(int x) {
        return x * x * x;
    }
}
```

**Our program:**

```java
import com.college.mathutil.MathUtil;

public class Calc {

    public static void main(String[] args) {
        System.out.println("Square of 7 = " + MathUtil.square(7));
        System.out.println("Cube of 3   = " + MathUtil.cube(3));
    }
}
```

### Step 1: Build the library JAR

A library has no `main()`, so we make a **plain JAR** (no `e` option):

```
mkdir libout
mkdir lib
javac -d libout libsrc/com/college/mathutil/MathUtil.java
jar cf lib/mathutil.jar -C libout .
```

**Contents of `lib/mathutil.jar`:**

```
META-INF/
META-INF/MANIFEST.MF
com/
com/college/
com/college/mathutil/
com/college/mathutil/MathUtil.class
```

### Step 2: Compile our program with the library

The compiler also needs to know where the library is, so we use `-cp`:

```
javac -cp lib/mathutil.jar Calc.java
```

### Step 3: First try, without telling the JAR about the library

```
jar cfe calc1.jar Calc Calc.class
java -jar calc1.jar
```

**Output (first lines):**

```
Exception in thread "main" java.lang.NoClassDefFoundError: com/college/mathutil/MathUtil
	at Calc.main(Calc.java:6)
```

The program starts, but when it needs `MathUtil`, Java cannot find it. `NoClassDefFoundError` means "this class was there when we compiled, but it is missing now".

### Step 4: The fix, the `Class-Path` header

Write a manifest file `manifest.txt`. **Press Enter at the end of the last line.**

```text
Main-Class: Calc
Class-Path: lib/mathutil.jar
```

Create the JAR using this manifest, and run it:

```
jar cfm calc.jar manifest.txt Calc.class
java -jar calc.jar
```

**Output:**

```
Square of 7 = 49
Cube of 3   = 27
```

### Important rules about `Class-Path`

1. The path is **relative to the place where `calc.jar` is**. So `calc.jar` and the `lib` folder (with `lib/mathutil.jar` inside it) must stay together, in the same layout. If we move the `lib` folder away, we get the error again (shown after this list).
2. When we run with `java -jar`, the **`-cp` option is ignored**. We tried `java -cp lib/mathutil.jar -jar calc1.jar`, and it still failed with the same `NoClassDefFoundError`. So the manifest `Class-Path` is the only way.
3. For many libraries, write them in one line, separated by spaces. Example: `Class-Path: lib/a.jar lib/b.jar`
4. **For a JDBC program:** put the MySQL Connector/J JAR in the `lib` folder and write its name in `Class-Path`. Then your program can be run with `java -jar`.

**Output when the `lib` folder is moved away (first lines):**

```
Exception in thread "main" java.lang.NoClassDefFoundError: com/college/mathutil/MathUtil
	at Calc.main(Calc.java:6)
```

(Bigger projects use tools like Maven or Gradle, which can build one JAR with the libraries packed inside it. That is outside our syllabus.)

------

## 8. Other ways to run a JAR

### 8.1 `java -jar name.jar` (executable JAR)

This is the main way. We can add arguments after the name: `java -jar app.jar Ananya`.

### 8.2 `java -cp name.jar MainClass` (JAR without Main-Class)

If a JAR has no `Main-Class` (we made it with `jar cf`), we can still run it. We put the JAR on the classpath, and **we** name the main class.

```
jar cf plain.jar Main.class Greeter.class
java -cp plain.jar Main
```

**Output:**

```
Hello, Student! Welcome to Java JAR files.
```

(For a class in a package, write the full name, for example `java -cp plain.jar com.college.app.Main`.)

### 8.3 Double-click

On many computers, if Java is set to open `.jar` files, **double-clicking** an executable JAR runs it. This works best for programs with a **window** (GUI programs, like those you will make with Swing). A program that only prints text may open a console window for a moment and close it quickly.

### 8.4 Java version problem

A class file made by a **newer** Java will not run on an **older** Java. You get an `UnsupportedClassVersionError`. If the computer that will run your JAR has an older Java, compile with the `--release` option (needs JDK 9 or newer). For example, for Java 8:

```
javac --release 8 Main.java Greeter.java
```

(All the demos in these notes were compiled this way.)

------

## 9. Common errors and how to fix them

### Error 1: `no main manifest attribute`

```
java -jar plain.jar
no main manifest attribute, in plain.jar
```

**Reason:** The JAR has no `Main-Class` line. We made it with `jar cf` only.
 **Fix:** Create it again with the `e` option, or with a manifest file that has `Main-Class`.

**Same message, another reason:** The manifest file's **last line has no new line at the end**. We wrote `Main-Class: Main` without pressing Enter, made the JAR, and ran it:

```
no main manifest attribute, in nonl.jar
```

**Fix:** Press **Enter** after the last line of the manifest file.

### Error 2: `Could not find or load main class`

```
java -jar wrong.jar
Error: Could not find or load main class WrongName
Caused by: java.lang.ClassNotFoundException: WrongName
```

**Reasons:**

1. The class name is spelled wrong.
2. The class is in a package, but we wrote only the short name (see Demo 2).
3. We wrote `.class` at the end. For example, with `Main.class` as the name, we get:

```
Error: Could not find or load main class Main.class
Caused by: java.lang.ClassNotFoundException: Main.class
```

**Fix:** Write the exact **full name** of the class, without `.class`.

### Error 3: `NoClassDefFoundError`

```
Exception in thread "main" java.lang.NoClassDefFoundError: com/college/mathutil/MathUtil
```

**Reason:** The program needs a library JAR, but it is not found. `Class-Path` is missing, has the wrong path, or the `lib` folder was moved.
 **Fix:** Add `Class-Path` in the manifest, and keep the `lib` folder next to the JAR. Remember that `-cp` does not work with `-jar`.

### Error 4: `invalid header field` while creating the JAR

We wrote `Main-Class:Main` (with **no space** after the colon) in the manifest file:

```
java.io.IOException: invalid header field (line 1)
```

**Fix:** Put **one space** after the colon: `Main-Class: Main`.

### Error 5: `Unable to access jarfile`

**Reason:** The JAR name or path is wrong, or the JAR was not created (because of an error like Error 4). In our test, the JAR was not created, so this message appeared when we tried to run it:

```
Error: Unable to access jarfile nospace.jar
```

**Fix:** Check the file name and the folder, and make sure the `jar` command finished without errors.

### Error 6: `'jar' is not recognized as a command`

**Reason:** The JDK's `bin` folder is not in the PATH, or only the JRE is installed (the `jar` tool is part of the JDK).
 **Fix:** Install the JDK and add its `bin` folder to the PATH. (The same `bin` folder has `javac`.)

------

## 10. Revision points

1. A **JAR** (Java ARchive) is one ZIP-format file that holds many class files and other files. It keeps the folder structure and is compressed.
2. A JAR has a **`META-INF/MANIFEST.MF`** file with information about the JAR.
3. A **library JAR** has no starting point. An **executable JAR** has `Main-Class` in its manifest and runs with `java -jar name.jar`.
4. Create: `jar cf`. Create executable: `jar cfe app.jar MainClass files`. With our own manifest: `jar cfm app.jar manifest.txt files`. List: `jar tf`. Extract: `jar xf`. Update: `jar uf`.
5. The `-C folder .` option adds everything from a folder and keeps package paths correct.
6. **Manifest rules:** `Name: value` (one space after the colon). `Main-Class` is the full class name without `.class`. The last line must end with a new line.
7. For a class in a package, `Main-Class` must be the **full name** (`com.college.app.Main`).
8. To read a file stored inside a JAR, use `getResourceAsStream("/file.txt")`, not `FileReader`.
9. **`Class-Path`** in the manifest lists the library JARs (relative to the JAR's location, separated by spaces). With `-jar`, the `-cp` option is ignored.
10. A JAR without `Main-Class` can be run with `java -cp name.jar MainClass`.
11. A class compiled with a newer Java will not run on an older Java. Use `javac --release N`.

**Command cheat sheet**

| Job                                      | Command                                         |
| ---------------------------------------- | ----------------------------------------------- |
| Compile                                  | `javac Main.java Greeter.java`                  |
| Compile into a folder                    | `javac -d out src/.../Main.java`                |
| Make an executable JAR                   | `jar cfe app.jar Main Main.class Greeter.class` |
| Make a JAR from a folder (with packages) | `jar cfe app.jar com.college.app.Main -C out .` |
| Make a JAR with our own manifest         | `jar cfm app.jar manifest.txt Main.class`       |
| Run it                                   | `java -jar app.jar`                             |
| Run it with an argument                  | `java -jar app.jar Ananya`                      |
| List the contents                        | `jar tf app.jar`                                |
| Unpack                                   | `jar xf app.jar`                                |

------

## 11. Practice questions

### A. Theory

1. What is a JAR file? Why do we use it?
2. What is inside a JAR file? What is the `META-INF` folder?
3. What is the manifest file? Name two important headers.
4. What is the difference between a library JAR and an executable JAR?
5. Explain the command `jar cfe app.jar Main Main.class Greeter.class`, part by part.
6. What are the two ways to make a JAR executable?
7. What does `-C out .` do in a `jar` command? Why do we need it?
8. Why can we not read a file from inside a JAR with `FileReader`? What do we use instead?
9. How does a JAR tell Java where to find the library JARs it needs? Why does `-cp` not work with `-jar`?
10. Write the rules for writing a manifest file.

### B. Write the command

1. Compile `Main.java` and make an executable JAR called `hello.jar` whose main class is `Main`.
2. Show the list of files inside `hello.jar`.
3. Unpack all the files of `hello.jar`.
4. Run `hello.jar` and give it the argument `Ravi`.
5. Write a manifest file for the main class `com.shop.App` that also needs the library `lib/db.jar`.

### C. Find the error

1. A manifest has the line: `Main-Class: Main.class`
2. A manifest has the line: `Main-Class:Main`
3. A manifest file has the correct line `Main-Class: Main`, but we did not press Enter at the end of the line. We get "no main manifest attribute".
4. A program is in the package `com.shop`. We create the JAR with `jar cfe shop.jar Main -C out .` and it does not start.
5. A program needs `lib/db.jar`. We run `java -cp lib/db.jar -jar app.jar` and get `NoClassDefFoundError`.

### D. Lab exercises

1. Write a "Hello" program, make an executable JAR, run it with `java -jar`, and run it again with your name as an argument.
2. Make a JAR with three classes (`Main`, `Student`, `Result`). List its contents.
3. Unpack a JAR into a new folder, and read the `MANIFEST.MF` file.
4. Put a text file `quotes.txt` inside a JAR, and read and print it with `getResourceAsStream`.
5. Make a library JAR with a temperature converter class. Make another program that uses it, and run it with `java -jar` using `Class-Path`.
6. Make an executable JAR of the `StudentRecords` mini program from Part 1.
7. **Challenge:** Make an executable JAR of the JDBC program from Unit IV, with the MySQL Connector/J JAR in a `lib` folder, listed in `Class-Path`.

### E. Answers (Sections B and C)

**B1.**

```
javac Main.java
jar cfe hello.jar Main Main.class
```

**B2.** `jar tf hello.jar`

**B3.** `jar xf hello.jar`

**B4.** `java -jar hello.jar Ravi`

**B5.** (and press Enter after the last line)

```
Main-Class: com.shop.App
Class-Path: lib/db.jar
```

**C1.** Remove `.class`. Write `Main-Class: Main`.

**C2.** There must be one space after the colon: `Main-Class: Main`. Without it, the `jar` tool says `invalid header field`.

**C3.** The last line of the manifest must end with a new line. Press Enter after it, and create the JAR again.

**C4.** `Main-Class` needs the full name: `jar cfe shop.jar com.shop.Main -C out .`

**C5.** The `-cp` option is ignored when `-jar` is used. Put `Class-Path: lib/db.jar` in the manifest and create the JAR again with `jar cfm`.

------

## Unit V is complete

With Part 1 (Collections Framework and Generics) and Part 2 (executable JAR), all the topics of Unit V are covered.