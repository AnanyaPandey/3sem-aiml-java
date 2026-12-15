# Simple GUI Programs

### AWT programs

**1. AwtWindow: just a window with a label.**
Teaching point: an AWT window does not close by itself. We must handle the close button.

java

```java
import java.awt.*;
import java.awt.event.*;

public class AwtWindow {
    public static void main(String[] args) {
        Frame frame = new Frame("My First AWT Window");
        Label label = new Label("Hello, this is an AWT window!");

        frame.add(label);
        frame.setSize(300, 150);
        frame.setVisible(true);

        // An AWT window does not close by itself. We must handle the close button.
        frame.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });
    }
}
```

**2. AwtAddNumbers: add two numbers with a button.**
Teaching point: the three event steps (create, implement the listener, register with `addActionListener`).

java

```java
import java.awt.*;
import java.awt.event.*;

public class AwtAddNumbers extends Frame implements ActionListener {

    TextField t1, t2;
    Button addButton;
    Label result;

    AwtAddNumbers() {
        setLayout(new FlowLayout());

        t1 = new TextField(10);
        t2 = new TextField(10);
        addButton = new Button("Add");
        result = new Label("Result: ");   // extra spaces make room for the answer

        add(new Label("First number:"));
        add(t1);
        add(new Label("Second number:"));
        add(t2);
        add(addButton);
        add(result);

        addButton.addActionListener(this);          // register the listener
        addWindowListener(new WindowAdapter() {     // make the close button work
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });

        setTitle("Add Two Numbers");
        setSize(250, 200);
        setVisible(true);
    }

    // This method runs when the button is clicked
    public void actionPerformed(ActionEvent e) {
        try {
            int a = Integer.parseInt(t1.getText().trim());
            int b = Integer.parseInt(t2.getText().trim());
            result.setText("Result: " + (a + b));
        } catch (NumberFormatException ex) {
            result.setText("Please enter numbers only");
        }
    }

    public static void main(String[] args) {
        new AwtAddNumbers();
    }
}
```

**3. AwtColorButtons: three buttons change the background colour.**
Teaching point: `e.getSource()` tells us which button was clicked.

java

```java
import java.awt.*;
import java.awt.event.*;

public class AwtColorButtons extends Frame implements ActionListener {

    Button red, green, blue;

    AwtColorButtons() {
        setLayout(new FlowLayout());

        red = new Button("Red");
        green = new Button("Green");
        blue = new Button("Blue");

        add(red);
        add(green);
        add(blue);

        // One listener (this class) handles all three buttons
        red.addActionListener(this);
        green.addActionListener(this);
        blue.addActionListener(this);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });

        setTitle("Change Colour");
        setSize(300, 150);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        // getSource() tells us which button was clicked
        if (e.getSource() == red) {
            setBackground(Color.RED);
        } else if (e.getSource() == green) {
            setBackground(Color.GREEN);
        } else {
            setBackground(Color.BLUE);
        }
    }

    public static void main(String[] args) {
        new AwtColorButtons();
    }
}
```

### Swing programs

**4. SwingWindow: the simplest Swing window.**
Teaching point: `setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE)` makes the close button work with one line. Compare it with the AWT version.

java

```java
import javax.swing.*;

public class SwingWindow {
    public static void main(String[] args) {
        JFrame frame = new JFrame("My First Swing Window");
        JLabel label = new JLabel("Hello, this is a Swing window!", SwingConstants.CENTER);

        frame.add(label);
        frame.setSize(300, 150);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);   // the close button works, no extra code
        frame.setVisible(true);
    }
}
```

**5. SwingGreeting: type a name, click, get a greeting.**
Teaching point: an event handler written inline (an anonymous class).

java

```java
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SwingGreeting {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Greeting");
        JLabel label = new JLabel("Enter your name:");
        JTextField field = new JTextField(15);
        JButton button = new JButton("Greet");
        JLabel result = new JLabel("");

        frame.setLayout(new FlowLayout());
        frame.add(label);
        frame.add(field);
        frame.add(button);
        frame.add(result);

        // Event handling: what should happen when the button is clicked
        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                result.setText("Hello, " + field.getText() + "!");
            }
        });

        frame.setSize(300, 150);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
```

**6. SwingAddNumbers: the same add program as the AWT one, in Swing.**
Teaching point: the code is almost the same. Only the class names get a J, and no window-close code is needed.

java

```java
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SwingAddNumbers extends JFrame implements ActionListener {

    JTextField t1, t2;
    JButton addButton;
    JLabel result;

    SwingAddNumbers() {
        setLayout(new FlowLayout());

        t1 = new JTextField(10);
        t2 = new JTextField(10);
        addButton = new JButton("Add");
        result = new JLabel("Result: ");

        add(new JLabel("First number:"));
        add(t1);
        add(new JLabel("Second number:"));
        add(t2);
        add(addButton);
        add(result);

        addButton.addActionListener(this);     // register the listener

        setTitle("Add Two Numbers");
        setSize(250, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    // This method runs when the button is clicked
    public void actionPerformed(ActionEvent e) {
        try {
            int a = Integer.parseInt(t1.getText().trim());
            int b = Integer.parseInt(t2.getText().trim());
            result.setText("Result: " + (a + b));
        } catch (NumberFormatException ex) {
            result.setText("Please enter numbers only");
        }
    }

    public static void main(String[] args) {
        new SwingAddNumbers();
    }
}
```

**7. SwingLogin: a small login form.**
IMP point: `GridLayout` (rows and columns) and `JPasswordField`. The username is `admin` and the password is `1234`.

java

```java
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SwingLogin extends JFrame implements ActionListener {

    JTextField userField;
    JPasswordField passField;
    JButton loginButton;
    JLabel message;

    SwingLogin() {
        setLayout(new GridLayout(4, 2, 5, 5));      // 4 rows, 2 columns, 5 pixel gaps

        userField = new JTextField();
        passField = new JPasswordField();
        loginButton = new JButton("Login");
        message = new JLabel("");

        add(new JLabel("  Username:"));
        add(userField);
        add(new JLabel("  Password:"));
        add(passField);
        add(new JLabel(""));                        // an empty cell
        add(loginButton);
        add(new JLabel("  Message:"));
        add(message);

        loginButton.addActionListener(this);

        setTitle("Login");
        setSize(300, 180);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String user = userField.getText();
        String pass = new String(passField.getPassword());

        if (user.equals("admin") && pass.equals("1234")) {
            message.setText("Welcome, " + user + "!");
        } else {
            message.setText("Wrong username or password");
        }
    }

    public static void main(String[] args) {
        new SwingLogin();
    }
}
```

### Applet programs

**8. HelloApplet: the simplest applet.** An applet has no `main()`. It draws in `paint()`.

java

```java
import java.applet.Applet;
import java.awt.Graphics;

public class HelloApplet extends Applet {

    // paint() draws on the applet. There is no main() in an applet.
    public void paint(Graphics g) {
        g.drawString("Hello, this is my first Applet!", 50, 50);
    }
}
```

**9. AppletShapes: colours, lines, rectangles and ovals.**

java

```java
import java.applet.Applet;
import java.awt.Color;
import java.awt.Graphics;

public class AppletShapes extends Applet {

    public void paint(Graphics g) {
        g.setColor(Color.BLUE);
        g.drawString("Basic shapes in an Applet", 20, 20);

        g.setColor(Color.RED);
        g.drawLine(20, 40, 200, 40);          // x1, y1, x2, y2

        g.setColor(Color.GREEN);
        g.drawRect(20, 60, 80, 50);           // x, y, width, height (only the outline)
        g.fillRect(120, 60, 80, 50);          // filled rectangle

        g.setColor(Color.MAGENTA);
        g.drawOval(20, 130, 80, 50);          // oval inside this rectangle
        g.fillOval(120, 130, 80, 50);         // filled oval
    }
}
```

**10. AppletLifeCycle: shows the order of the life cycle methods.**
The output shows `init()`, then `start()`, then `paint()`. When the window is closed, `stop()` and `destroy()` run.

java

```java
import java.applet.Applet;
import java.awt.Graphics;

public class AppletLifeCycle extends Applet {

    String msg = "";

    public void init() {
        msg += "init ";
        System.out.println("init() called");         // runs once, when the applet is loaded
    }

    public void start() {
        msg += "start ";
        System.out.println("start() called");        // runs when the applet becomes active
    }

    public void paint(Graphics g) {
        g.drawString("Methods called: " + msg, 10, 30);
        System.out.println("paint() called");        // runs whenever the applet must draw itself
    }

    public void stop() {
        System.out.println("stop() called");         // runs when the user leaves the page
    }

    public void destroy() {
        System.out.println("destroy() called");      // runs when the applet is removed
    }
}
```

### How to run the applets

Browsers no longer run applets, and the `appletviewer` tool is not in new JDKs (it works only with JDK 8 or older). So I wrote a small helper that shows any applet in a normal window. It calls the methods in the same order as a browser: `init`, `start`, then `paint`.

**11. AppletRunner (the helper, not an applet)**

java

```java
import java.applet.Applet;
import java.awt.Frame;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

// Runs any applet in a normal window, so we do not need a browser or appletviewer.
// Use:  java AppletRunner HelloApplet
public class AppletRunner {
    public static void main(String[] args) throws Exception {
        Applet applet = (Applet) Class.forName(args[0]).getDeclaredConstructor().newInstance();

        Frame frame = new Frame("Applet Runner: " + args[0]);
        frame.add(applet);
        frame.setSize(300, 250);

        frame.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                applet.stop();
                applet.destroy();
                System.exit(0);
            }
        });

        applet.init();             // the same order a browser uses: init, start, paint
        frame.setVisible(true);
        applet.start();
    }
}
```

Compile the applet and the helper, then run:

```
javac HelloApplet.java AppletRunner.java
java AppletRunner HelloApplet
```

**For students with JDK 8:** save this as `HelloApplet.html` in the same folder and run `appletviewer HelloApplet.html`.

html

```html
<html>
<body>
<applet code="HelloApplet.class" width="300" height="200">
</applet>
</body>
</html>
```