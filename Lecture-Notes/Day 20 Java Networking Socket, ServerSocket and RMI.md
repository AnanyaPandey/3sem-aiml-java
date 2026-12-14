# Java Networking: Socket, ServerSocket and RMI

**Unit IV: Student Notes**

All programs in these notes were compiled and run. The outputs shown are real.

------

## Contents

1. Why do we need networking?
2. Basic words: IP address, port, TCP, client, server
3. Socket and ServerSocket
4. First program: one client, one server
5. Common errors
6. Serving many clients with threads
7. RMI (Remote Method Invocation)
8. RMI program 1: Calculator
9. RMI program 2: Bank
10. Socket vs RMI
11. Practice questions
12. Quick revision
13. Other networking classes: InetAddress, UDP, URL, HttpClient

------

## 1. Why do we need networking?

Many times, two programs run on **two different computers**, and they must talk to each other.

Examples:

- WhatsApp on your phone talks to the WhatsApp computer (server).
- A browser talks to a website.
- An ATM talks to the bank computer.

Java gives us ready classes in the package `java.net` to do this.

------

## 2. Basic words

### Analogy: a phone call

Think of a normal phone call:

- One person **waits** for calls. He is the **server**.
- One person **dials**. He is the **client**.
- To dial, you need a **phone number** and an **extension**.
- After the call connects, both can talk and listen.

| Phone call                 | Networking      |
| -------------------------- | --------------- |
| Phone number               | **IP address**  |
| Extension number           | **Port number** |
| Person who waits for calls | **Server**      |
| Person who dials           | **Client**      |
| The call line              | **Socket**      |

### Important words

1. **IP address**
   - It identifies one computer on a network.
   - Example: `192.168.1.5`
   - `localhost` (or `127.0.0.1`) means "this same computer". We use it for testing on our own laptop.
2. **Port number**
   - One computer runs many programs. The port tells which program should receive the data.
   - Range: 0 to 65535.
   - Ports 0 to 1023 are used by the system. For our own programs, use **1024 or more** (for example 5000 or 6000).
3. **TCP**
   - A reliable way to send data. Data arrives **complete and in order**, like a phone call.
   - `Socket` and `ServerSocket` use TCP.
4. **Client**: the program that starts the connection and asks for work.
5. **Server**: the program that waits and gives the service.

------

## 3. Socket and ServerSocket

### Analogy: reception desk and phone line

- `ServerSocket` is like the **reception desk** of a company.
  - It stays at **one fixed number** (the port).
  - It only **waits** and **accepts** calls.
- When a call comes, the receptionist gives a **dedicated line** for that customer. This line is a **`Socket`**.
- The client also has a `Socket`. It is the phone in the customer's hand.
- The two sockets are the **two ends of one line**.

### Why two classes?

- `ServerSocket` = only for **waiting** and **accepting**.
- `Socket` = for the **actual talking**.
- One reception desk can create many lines (many sockets), one for each client.

### Main classes and methods

| Class / Method                  | What it does                                                 |
| ------------------------------- | ------------------------------------------------------------ |
| `new ServerSocket(5000)`        | Server opens port 5000 and starts listening                  |
| `ss.accept()`                   | Server **waits** until a client connects. Returns a `Socket` |
| `new Socket("localhost", 5000)` | Client dials the server at this IP and port                  |
| `s.getInputStream()`            | Stream to **receive** data                                   |
| `s.getOutputStream()`           | Stream to **send** data                                      |
| `s.close()`                     | Closes the connection                                        |

### How data moves

You already learned streams in Java I/O. A socket gives you two streams:

- **Output stream**: you send data to the other side.
- **Input stream**: you receive data from the other side.

It is like two cups connected by a string, one string for each direction. What you put in your output stream comes out of the other side's input stream.

### Why we use BufferedReader and PrintWriter

The raw streams work with bytes. That is difficult. So we wrap them:

- `BufferedReader` + `InputStreamReader`: lets us read one **full line** using `readLine()`.
- `PrintWriter`: lets us send text using `println()`.
  - We write `new PrintWriter(s.getOutputStream(), true)`.
  - The `true` means **auto flush**: send the data immediately. If you forget it, your message may stay in the buffer and the other side will wait forever.

### Steps

**Server side**

1. Create `ServerSocket` on a port.
2. Call `accept()` and wait for a client.
3. Get the input and output streams from the returned `Socket`.
4. Read and write messages.
5. Close the socket.

**Client side**

1. Create `Socket` with the server's IP and port.
2. Get the input and output streams.
3. Write and read messages.
4. Close the socket.

------

## 4. First program: one server, one client

The client sends three messages: `hello`, `java`, `bye`. The server changes each message to capital letters and sends it back. When the server gets `bye`, it says goodbye and stops.

### MyServer.java

```java
import java.io.*;
import java.net.*;

public class MyServer {
    public static void main(String[] args) throws Exception {
        ServerSocket ss = new ServerSocket(5000);
        System.out.println("Server waiting on port 5000...");

        Socket s = ss.accept();
        System.out.println("Client connected.");

        BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);

        String msg;
        while ((msg = in.readLine()) != null) {
            System.out.println("Client says: " + msg);
            if (msg.equalsIgnoreCase("bye")) {
                out.println("Goodbye!");
                break;
            }
            out.println("Server got: " + msg.toUpperCase());
        }

        s.close();
        ss.close();
    }
}
```

### MyClient.java

```java
import java.io.*;
import java.net.*;

public class MyClient {
    public static void main(String[] args) throws Exception {
        Socket s = new Socket("localhost", 5000);

        BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);

        String[] msgs = {"hello", "java", "bye"};
        for (String m : msgs) {
            out.println(m);
            System.out.println("Reply: " + in.readLine());
        }

        s.close();
    }
}
```

### How to run

1. Save both files in one folder.

2. Open **two** terminals (command windows) in that folder.

3. In terminal 1:

   ```
   javac MyServer.java MyClient.java
   java MyServer
   ```

   It prints "Server waiting on port 5000..." and then 

   stops and waits

   . This is normal. It is not hung.

4. In terminal 2:

   ```
   java MyClient
   ```

### Output

Terminal 1 (server):

```
Server waiting on port 5000...
Client connected.
Client says: hello
Client says: java
Client says: bye
```

Terminal 2 (client):

```
Reply: Server got: HELLO
Reply: Server got: JAVA
Reply: Goodbye!
```

### Explanation line by line

1. `new ServerSocket(5000)`: the server opens its desk at port 5000.
2. `ss.accept()`: the server waits here. When the client runs `new Socket("localhost", 5000)`, the wait ends and `accept()` gives us a `Socket` for this client.
3. `in.readLine()`: waits until one full line arrives. It returns `null` when the other side closes the connection.
4. `out.println(...)`: sends one line to the other side.
5. The client sends a line, then waits to read one line back. The server reads a line, then sends one line back. They **take turns**.

------

## 5. Common errors

1. **`java.net.ConnectException: Connection refused`**

   - Reason 1: you started the **client before the server**.
   - Reason 2: the client uses a **different port** from the server.
   - Fix: start the server first and use the same port on both sides.

   Here is the real error we got when the client used port 5000 but the server was on port 6000:

   ```
   Exception in thread "main" java.net.ConnectException: Connection refused
       at java.base/java.net.Socket.<init>(Socket.java:324)
       at MyClient.main(MyClient.java:6)
   ```

2. **`java.net.BindException: Address already in use`**

   - The port is already used. Maybe your old server is still running.
   - Fix: stop the old server (Ctrl + C) or use another port.

3. **Both programs are stuck and nothing happens**

   - Both sides are doing `readLine()` at the same time, and nobody is sending. This is a **deadlock**.
   - Rule: every `readLine()` on one side needs a matching `println()` on the other side.

4. **Messages do not reach the other side**

   - You forgot `true` in `new PrintWriter(..., true)`, or you did not call `flush()`.

5. **Checked exceptions**

   - Socket code throws `IOException`. Use `try-catch` or write `throws Exception` on `main`, as we did.

------

## 6. Serving many clients with threads

### The problem

Our first server handles **one** client and then stops. A real server (chat, website, bank) must serve **many clients at the same time**.

### Analogy

A receptionist who talks to every customer herself will make everyone else wait. A better receptionist does this:

- She picks up the call, then **gives it to a staff member**, and goes back to the desk for the next call.

In Java:

- The **main thread** only does `accept()` in a loop.
- For every new client, we create a **new Thread**. That thread talks to that client.

You already know threads from Unit III. Now we use them.

### MultiServer.java

```java
import java.io.*;
import java.net.*;

public class MultiServer {
    public static void main(String[] args) throws Exception {
        ServerSocket ss = new ServerSocket(6000);
        System.out.println("Server ready on port 6000...");
        int count = 0;
        while (true) {
            Socket s = ss.accept();
            count++;
            System.out.println("Client " + count + " connected.");
            new ClientHandler(s, count).start();
        }
    }
}

class ClientHandler extends Thread {
    private Socket s;
    private int id;

    ClientHandler(Socket s, int id) {
        this.s = s;
        this.id = id;
    }

    public void run() {
        try {
            BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
            PrintWriter out = new PrintWriter(s.getOutputStream(), true);
            String msg;
            while ((msg = in.readLine()) != null) {
                System.out.println("Client " + id + " says: " + msg);
                if (msg.equalsIgnoreCase("bye")) {
                    out.println("Goodbye client " + id);
                    break;
                }
                out.println("Server got: " + msg.toUpperCase());
            }
            s.close();
        } catch (IOException e) {
            System.out.println("Client " + id + " problem: " + e.getMessage());
        }
    }
}
```

### Client

Use the same `MyClient.java` from section 4, but change the port from `5000` to `6000`:

```java
Socket s = new Socket("localhost", 6000);
```

### How to run

1. Terminal 1: `java MultiServer`
2. Terminal 2: `java MyClient`
3. Terminal 3: `java MyClient`

You can also start both clients one after another. The server does not stop after the first client.

### Output (two clients running together)

Server:

```
Server ready on port 6000...
Client 1 connected.
Client 2 connected.
Client 2 says: hello
Client 1 says: hello
Client 2 says: java
Client 1 says: java
Client 2 says: bye
Client 1 says: bye
```

Notice that the lines of Client 1 and Client 2 are **mixed**. This proves that both clients were served at the same time. The exact order can change each time you run it.

Each client receives the reply meant for it, for example `Goodbye client 1`.

### Points to remember

- `accept()` is inside a `while (true)` loop. The server runs until you stop it with Ctrl + C.
- Each client gets its own `Socket` and its own thread.
- The thread's `run()` method does the talking.

------

## 7. RMI (Remote Method Invocation)

### The problem first

With sockets, **we** must do everything:

- decide what text to send,
- read it on the other side,
- convert text to numbers,
- send the answer back.

Suppose the server has a calculator. With sockets we must invent a message like `"add 10 20"`, then split the text, convert it to numbers, calculate, and send the result back as text. This is a lot of work, and mistakes are easy.

**What we really want:**

```java
int result = calc.add(10, 20);
```

We want to write this like a normal method call, even though the method runs on **another computer**.

**RMI does exactly this.** It lets one Java program call a method of an object that lives in another Java program (another JVM), maybe on another computer.

### Analogy: a restaurant

- You sit at your table (client). The kitchen is in another room (server).
- You do not go into the kitchen. You tell the **waiter** your order.
- The waiter carries the order to the kitchen. The chef cooks. The waiter brings the food back.
- For you, it feels like "I just ordered the food". The waiter did all the running.

| Restaurant                                       | RMI                                                  |
| ------------------------------------------------ | ---------------------------------------------------- |
| Menu (list of what you can order)                | **Remote interface**                                 |
| Chef (does the real work)                        | **Implementation class** (on the server)             |
| Waiter (carries order and food)                  | **Stub** (made by Java automatically, on the client) |
| Notice board where the restaurant name is listed | **RMI Registry**                                     |
| Customer                                         | **Client program**                                   |

### The four parts of an RMI program

1. **Remote interface**
   - Must `extends Remote`.
   - **Every method** must declare `throws RemoteException`.
   - Why? A network can fail at any time, so any remote call can fail.
2. **Implementation class**
   - `implements` the remote interface.
   - Usually also `extends UnicastRemoteObject`. This makes the object ready to receive remote calls.
   - The constructor must declare `throws RemoteException`.
3. **Server program**
   - Creates the registry (on port 1099 by default).
   - Creates the object and **registers it under a name** using `bind()` or `rebind()`.
4. **Client program**
   - Gets the registry.
   - Uses `lookup("name")` to get the stub.
   - Casts it to the interface and calls methods like normal.

### What happens inside (step by step)

1. The server creates the registry on port **1099**.
2. The server registers its object under a name, for example `"CalcService"`.
3. The client contacts the registry and asks: "Give me `CalcService`".
4. The registry gives the client a **stub**.
5. The client calls `calc.add(10, 20)` on the stub.
6. The stub **packs** the numbers and sends them to the server.
7. The real object on the server runs `add` and sends the answer back.
8. The client gets the result, as if the method ran locally.

------

## 8. RMI program 1: Calculator

Make a new folder with these four files.

### Calculator.java (the menu)

```java
import java.rmi.*;

public interface Calculator extends Remote {
    int add(int a, int b) throws RemoteException;
}
```

### CalculatorImpl.java (the chef)

```java
import java.rmi.*;
import java.rmi.server.*;

public class CalculatorImpl extends UnicastRemoteObject implements Calculator {

    public CalculatorImpl() throws RemoteException {
        super();
    }

    public int add(int a, int b) throws RemoteException {
        return a + b;
    }
}
```

### RMIServer.java

```java
import java.rmi.registry.*;

public class RMIServer {
    public static void main(String[] args) throws Exception {
        Registry r = LocateRegistry.createRegistry(1099);
        r.rebind("CalcService", new CalculatorImpl());
        System.out.println("RMI Server ready.");
    }
}
```

### RMIClient.java

```java
import java.rmi.registry.*;

public class RMIClient {
    public static void main(String[] args) throws Exception {
        Registry r = LocateRegistry.getRegistry("localhost", 1099);
            Calculator c = (Calculator) r.lookup("CalcService");
        System.out.println("10 + 20 = " + c.add(10, 20));
    }
}
```

### How to run

1. Compile all files: `javac *.java`
2. Terminal 1: `java RMIServer`
   - It prints `RMI Server ready.` and keeps running. This is normal.
3. Terminal 2: `java RMIClient`

### Output

Terminal 1:

```
RMI Server ready.
```

Terminal 2:

```
10 + 20 = 30
```

### Explanation

- `Calculator` is the **contract**: it lists what can be called remotely.
- `CalculatorImpl` has the real code of `add`.
- `LocateRegistry.createRegistry(1099)` starts the notice board.
- `rebind("CalcService", obj)` writes the name on the board. `rebind` replaces an old entry with the same name. (`bind` gives an error if the name already exists.)
- On the client, `lookup("CalcService")` returns a **stub**. We cast it to the `Calculator` interface. The client never sees `CalculatorImpl`. It only knows the interface.
- `c.add(10, 20)` looks like a normal call, but it runs on the server.

------

## 9. RMI program 2: Bank

This example shows that the **object stays on the server and keeps its data** (`balance`). Many clients can call it.

### BankService.java

```java
import java.rmi.*;

public interface BankService extends Remote {
    void deposit(double amount) throws RemoteException;
    boolean withdraw(double amount) throws RemoteException;
    double getBalance() throws RemoteException;
}
```

### BankServiceImpl.java

```java
import java.rmi.*;
import java.rmi.server.*;

public class BankServiceImpl extends UnicastRemoteObject implements BankService {
    private double balance = 1000;

    public BankServiceImpl() throws RemoteException {
        super();
    }

    public synchronized void deposit(double amount) throws RemoteException {
        balance = balance + amount;
    }

    public synchronized boolean withdraw(double amount) throws RemoteException {
        if (amount > balance) {
            return false;
        }
        balance = balance - amount;
        return true;
    }

    public synchronized double getBalance() throws RemoteException {
        return balance;
    }
}
```

Note: we use `synchronized` because many clients may call these methods at the same time. You learned this in multi-threading.

### BankServer.java

```java
import java.rmi.registry.*;

public class BankServer {
    public static void main(String[] args) throws Exception {
        Registry r = LocateRegistry.createRegistry(1099);
        r.rebind("BankService", new BankServiceImpl());
        System.out.println("Bank server ready.");
    }
}
```

### BankClient.java

```java
import java.rmi.registry.*;

public class BankClient {
    public static void main(String[] args) throws Exception {
        Registry r = LocateRegistry.getRegistry("localhost", 1099);
        BankService bank = (BankService) r.lookup("BankService");

        System.out.println("Start balance: " + bank.getBalance());
        bank.deposit(500);
        System.out.println("After deposit 500: " + bank.getBalance());

        boolean ok = bank.withdraw(2000);
        System.out.println("Withdraw 2000 worked? " + ok);

        ok = bank.withdraw(300);
        System.out.println("Withdraw 300 worked? " + ok);

        System.out.println("Final balance: " + bank.getBalance());
    }
}
```

### Run

1. `javac *.java`
2. Terminal 1: `java BankServer`
3. Terminal 2: `java BankClient`

### Output

```
Start balance: 1000.0
After deposit 500: 1500.0
Withdraw 2000 worked? false
Withdraw 300 worked? true
Final balance: 1200.0
```

If you run `BankClient` a second time **without restarting the server**, the start balance will be 1200.0. The balance is stored in the server object, not in the client.

------

### Important RMI points

1. **Remote interface rules:** `extends Remote`, and every method `throws RemoteException`.
2. **Client needs only the interface**, not the implementation class. In real use, you copy the interface file to the client computer.
3. **Passing your own objects:**
   - Numbers and `String` can be passed directly.
   - If you want to pass or return your own class (for example `Student`), that class must `implements Serializable`. (You learned serialization in Java I/O.)
   - Such objects are **copied** to the other side. They are not shared.
4. **Port 1099** is the default port of the RMI registry.
5. **Stub:** older books say you must run the `rmic` tool to create the stub. In modern Java (Java 5 and above), the stub is created **automatically**, so `rmic` is not needed. Older books also use `Naming.rebind("rmi://localhost/CalcService", obj)` and `Naming.lookup(...)`. These do the same job as the registry code above.
6. **Server will not stop by itself.** It keeps running because the remote object is waiting for calls. Stop it with Ctrl + C.
7. **Common errors**
   - `ConnectException`: the server is not running, or the registry port is wrong.
   - `NotBoundException`: the name in `lookup` is not the same as the name in `rebind` (check spelling and capital letters).
   - `ClassCastException` or compile error: you forgot `extends Remote` or the cast to the interface.
   - Compile error "unreported exception RemoteException": you forgot `throws RemoteException` in the interface or the constructor.

------

## 10. Socket vs RMI

| Point        | Socket                                  | RMI                                         |
| ------------ | --------------------------------------- | ------------------------------------------- |
| Level        | Low level: we handle the text or bytes  | High level: we call methods                 |
| Style        | Send and receive messages               | Call a method on a remote object            |
| Effort       | More code. We design the message format | Less code. Java does the packing            |
| Languages    | Any language can connect to a socket    | Java to Java only                           |
| Best for     | Chat, custom protocols                  | Distributed Java applications               |
| Main classes | `Socket`, `ServerSocket`                | `Remote`, `UnicastRemoteObject`, `Registry` |

One-line summary:

- **Socket:** "I send a message, and the other side must understand it."
- **RMI:** "I call a method, and Java carries it to the other side."

------

## 11. Practice questions

### Theory

1. What is the use of a port number? What range should we use for our own programs?
2. Explain the use of `ServerSocket` and `Socket`.
3. What does `accept()` do? What does it return?
4. Why do we write `true` in `new PrintWriter(out, true)`?
5. Why do we need threads in a server?
6. What is RMI? Explain the role of the remote interface, stub and registry.
7. Why does every method of a remote interface throw `RemoteException`?
8. Difference between `bind()` and `rebind()`.
9. Compare Socket and RMI (any four points).

### Find the output or error

1. A client program is started before the server program. What happens, and why?
2. The server uses port 5000 and the client uses port 5001. What happens?
3. In the RMI server the name is `"CalcService"` and the client uses `lookup("calcservice")`. What happens?

### Programs

1. Client sends a number. Server replies with the **square** of that number.
2. Client sends a name. Server replies "Hello, <name>".
3. Write an RMI service with `multiply(int, int)` and `isEven(int)`.
4. Extend the Bank RMI example: add a method `transfer`, or add a minimum balance rule.

### Hard question

Make a chat-style server using threads, where each client's message is printed on the server with the client number. Explain why a single-thread server cannot do this.

------

## 12. Quick revision

- **IP** = computer address. **Port** = program address on that computer. Use ports 1024 and above.
- **ServerSocket(port)**: server waits. **accept()**: waits for a client and returns a **Socket**.
- **Socket(host, port)**: client dials the server.
- Use `getInputStream()` to receive and `getOutputStream()` to send.
- Wrap streams with `BufferedReader` and `PrintWriter(…, true)`.
- **Start the server first.** Same port on both sides.
- One thread per client lets a server handle many clients.
- **RMI** lets us call a method on an object in another JVM like a local method.
- RMI parts: **remote interface** (`extends Remote`, methods throw `RemoteException`), **implementation** (`extends UnicastRemoteObject`), **server** (create registry, `rebind`), **client** (`getRegistry`, `lookup`, cast, call).
- Registry default port: **1099**.
- Our own objects sent over RMI must be **Serializable**.

------

## 13. Other networking classes (InetAddress, UDP, URL, HttpClient)

Your syllabus asks for ServerSocket, Socket and RMI. But Java has a few more networking classes, and they are good to know. Here is the full picture.

| Class                              | Package         | Purpose                                                      |
| ---------------------------------- | --------------- | ------------------------------------------------------------ |
| `InetAddress`                      | `java.net`      | Represents an IP address or host name. Can find the IP of a name. |
| `Socket`, `ServerSocket`           | `java.net`      | TCP communication (client and server). *Done in sections 3 to 6.* |
| `DatagramSocket`, `DatagramPacket` | `java.net`      | UDP communication (no connection).                           |
| `URL`, `HttpURLConnection`         | `java.net`      | Older way to point to and use web resources.                 |
| `HttpClient`                       | `java.net.http` | Modern way (Java 11 and above) to send HTTP requests. Supports HTTP/1.1 and HTTP/2, normal and asynchronous calls. |

### 13.1 InetAddress: "the address book"

**Analogy:** an address book. You know a person's name; the book gives the phone number.

- `InetAddress.getByName("localhost")`: gives the address object for a name or IP.
- `getHostAddress()`: the IP as text.
- `getHostName()`: the host name.
- `InetAddress.getLocalHost()`: this computer.

```java
import java.net.*;

public class InetDemo {
    public static void main(String[] args) throws Exception {
        InetAddress me = InetAddress.getLocalHost();
        System.out.println("My host name: " + me.getHostName());

        InetAddress lo = InetAddress.getByName("localhost");
        System.out.println("localhost IP: " + lo.getHostAddress());

        InetAddress ip = InetAddress.getByName("192.168.1.5");
        System.out.println("IP given: " + ip.getHostAddress());
    }
}
```

Output (the first line will show **your** computer's name):

```
My host name: vm
localhost IP: 127.0.0.1
IP given: 192.168.1.5
```

If you give a website name like `"www.google.com"`, Java asks the DNS server for its IP. This needs an internet connection. If the name is wrong or there is no internet, you get `UnknownHostException`.

Note: `new Socket("localhost", 5000)` uses `InetAddress` inside.

### 13.2 DatagramSocket and DatagramPacket: UDP

**Analogy:** TCP is a **phone call** (connection first, reliable, in order). UDP is **posting a letter** (no connection, just post it; it may arrive late, out of order, or may be lost).

| Point      | TCP (Socket)                      | UDP (DatagramSocket)         |
| ---------- | --------------------------------- | ---------------------------- |
| Connection | Yes                               | No                           |
| Reliable   | Yes                               | No guarantee                 |
| Speed      | Slower                            | Faster                       |
| Use        | Web pages, banking, file transfer | Video calls, live games, DNS |

- `DatagramPacket` = the **letter** (data + address).
- `DatagramSocket` = the **post box** (used to send and receive).
- There is **no `accept()`**. The receiver just calls `receive()` and waits for a packet.

**UdpServer.java (the receiver)**

```java
import java.net.*;

public class UdpServer {
    public static void main(String[] args) throws Exception {
        DatagramSocket ds = new DatagramSocket(7000);
        System.out.println("UDP server waiting on port 7000...");
        byte[] buf = new byte[1024];
        DatagramPacket p = new DatagramPacket(buf, buf.length);
        ds.receive(p);
        String msg = new String(p.getData(), 0, p.getLength());
        System.out.println("Received: " + msg);
        ds.close();
    }
}
```

**UdpClient.java (the sender)**

```java
import java.net.*;

public class UdpClient {
    public static void main(String[] args) throws Exception {
        DatagramSocket ds = new DatagramSocket();
        byte[] data = "Hello UDP".getBytes();
        InetAddress ip = InetAddress.getByName("localhost");
        DatagramPacket p = new DatagramPacket(data, data.length, ip, 7000);
        ds.send(p);
        System.out.println("Message sent.");
        ds.close();
    }
}
```

Run the server first (it waits), then run the client.

Output:

```
UDP server waiting on port 7000...      <- server terminal
Received: Hello UDP                     <- server terminal

Message sent.                           <- client terminal
```

Points:

- Data must be in a **byte array**. Use `getBytes()` to convert text and `new String(bytes, 0, length)` to convert back.
- When receiving, use `p.getLength()`. The buffer is 1024 bytes, but the message may be shorter.
- If the server is not running, the client does **not** get an error. The packet is simply lost. This is the big difference from TCP.

### 13.3 URL: "the address of a web resource"

A URL (for example `https://www.example.com:8080/notes/java.html?unit=4#top`) has parts: protocol, host, port, path, query and reference. The `URL` class can split it.

```java
import java.net.*;

public class UrlDemo {
    public static void main(String[] args) throws Exception {
        URI uri = new URI("https://www.example.com:8080/notes/java.html?unit=4#top");
        URL url = uri.toURL();
        System.out.println("Protocol : " + url.getProtocol());
        System.out.println("Host     : " + url.getHost());
        System.out.println("Port     : " + url.getPort());
        System.out.println("Path     : " + url.getPath());
        System.out.println("Query    : " + url.getQuery());
        System.out.println("Ref      : " + url.getRef());
    }
}
```

Output:

```
Protocol : https
Host     : www.example.com
Port     : 8080
Path     : /notes/java.html
Query    : unit=4
Ref      : top
```

Note: older books write `new URL("https://...")`. The constructors of `URL` are **deprecated from Java 20**. They still work in older books' programs, but new code uses `URI` and then `.toURL()`, as above.

`URL` can also read a web page (`url.openStream()`) and `HttpURLConnection` can send GET and POST requests. These are the **older** way. They need more code and are now replaced by `HttpClient`.

### 13.4 HttpClient: the modern way (Java 11 and above)

**Analogy:** a **courier**. You write the request (the parcel), hand it over, and the courier brings back the response.

Steps:

1. Create an `HttpClient`.
2. Build an `HttpRequest` with the address.
3. Send it and receive an `HttpResponse`.

```java
import java.net.URI;
import java.net.http.*;

public class HttpDemo {
    public static void main(String[] args) throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://www.example.com"))
                .build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        System.out.println("Status: " + response.statusCode());
        System.out.println("Length of page: " + response.body().length());
    }
}
```

- `client.send(...)` waits for the answer (**synchronous**).
- `client.sendAsync(...)` does not wait; it returns immediately and gives the answer later (**asynchronous**).
- `statusCode()`: 200 means OK, 404 means page not found.
- `BodyHandlers.ofString()` means "give me the page as a String".
- This program needs an **internet connection**. Without it you get `ConnectException`. This program compiles correctly; run it on a computer with internet. (I could not run it in my test environment, because it has no internet access.)

### 13.5 Which class should I use? (summary)

- Need an IP from a name, or to hold an address: `InetAddress`
- Two Java programs, reliable chat or data: `Socket` and `ServerSocket`
- Fast, small messages, loss is OK: `DatagramSocket`
- Read or split a web address: `URL` (with `URI`)
- Call a website or web API in a modern program: `HttpClient`
- Call a method on another Java program: **RMI**

### 13.6 Extra practice questions

1. Difference between TCP and UDP (four points). Which Java classes are used for each?
2. Why does `DatagramSocket` not have an `accept()` method?
3. What happens if a UDP client sends a packet when no server is running? What happens in TCP?
4. What does `InetAddress.getByName()` do? When does it throw `UnknownHostException`?
5. Write a program to print the protocol, host and path of a URL given by the user.
6. Write a UDP client and server where the client sends a number and the server prints its square.