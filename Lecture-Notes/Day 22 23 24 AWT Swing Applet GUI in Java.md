- # Unit 4 – GUI Programming with AWT and Swing

  Topics covered in these notes: GUI basics, AWT components and containers, layout managers, event handling, Swing components, applets (short overview), full sample programs, how to compile and run, exam questions, and practice programs for students.

  ------

  ## 1. Why do we need a GUI?

  Every program students have written so far is a **console program**. The program asks, the user types, the program prints, and it ends.

  ```
  Enter your name: Ravi
  Enter your marks: 78
  Result: PASS
  ```

  Now think of apps people really use: WhatsApp, a bank app, a railway site. Nobody types commands. They see windows, buttons, text boxes and tick boxes. This is called a **GUI (Graphical User Interface)**.

  ### Analogy: form-filling clerk vs ATM

  - **Console program = clerk with a form.** The clerk asks name first, then marks. The program controls the order. You cannot give marks before name.
  - **GUI program = ATM machine.** The screen shows buttons (Withdraw, Balance, Mini Statement). The ATM does nothing until you press something. You choose what to press and in which order. When you press, it **reacts**.

  So a GUI program opens a window, puts buttons and boxes on it, and then **waits**. The **user controls the flow**. The program only **reacts**.

  This style is called **event-driven programming**. An **event** is anything the user does: a click, a key press, ticking a checkbox, closing the window.

  | Console program                      | GUI program                                   |
  | ------------------------------------ | --------------------------------------------- |
  | Program controls the order           | User controls the order                       |
  | Runs top to bottom and ends          | Opens a window and keeps waiting              |
  | Uses `Scanner`, `System.out.println` | Uses windows, buttons, text fields, listeners |

  ------

  ## 2. Two toolkits: AWT and Swing

  - **AWT** (Abstract Window Toolkit) – package `java.awt`. The old one, from Java 1.0.
  - **Swing** – package `javax.swing`. The newer one, built **on top of** AWT.

  We learn AWT first because Swing reuses AWT's foundation: components and containers, layout managers, and the whole event handling system.

  ### Analogy: the school uniform

  - **AWT** is like the school telling every student: "Go to your local tailor and get the uniform made." Students in different cities get slightly different uniforms. When Java creates an AWT button, it asks the **operating system** to make a real native button. So it looks different on Windows, Linux and Mac. These are **heavyweight** components (they depend on the OS).
  - **Swing** is like the school **stitching all uniforms itself**. Java draws the button on its own. It looks the same everywhere, and Java can offer many more components. These are **lightweight** components.

  ------

  ## 3. Component and Container

  ### Analogy: a school bag

  - Pen, book, lunch box: things you put inside the bag. They are **components**.
  - The bag: holds other things. It is a **container**.
  - A pencil box: goes inside the bag, but also holds pens. It is **both** a component and a container.

  In Java:

  - **Component** = anything visible on screen: Button, Label, TextField, Checkbox.
  - **Container** = a component that can **hold** other components.
  - **Frame** = a proper window with title bar, minimize and close buttons. (The bag.)
  - **Panel** = an invisible box inside a window, used to group things. It cannot exist alone. (The pencil box.)

  ### AWT class hierarchy

  ```
  java.lang.Object
     └── Component
           ├── Button
           ├── Label
           ├── TextField
           ├── TextArea
           ├── Checkbox
           ├── Choice          (dropdown)
           ├── List
           └── Container       (holds other components)
                 ├── Panel
                 │     └── Applet
                 └── Window
                       ├── Frame
                       └── Dialog
  ```

  Container extends Component, so a container **is a** component. That is why a Panel can be put inside a Frame. This is inheritance from Unit 2.

  ### Common AWT components

  | Component       | What it is                            | Example use   |
  | --------------- | ------------------------------------- | ------------- |
  | `Label`         | Fixed text                            | "Enter Name:" |
  | `Button`        | Clickable button                      | "Submit"      |
  | `TextField`     | One-line input box                    | Name          |
  | `TextArea`      | Multi-line input box                  | Address       |
  | `Checkbox`      | Tick box                              | "I agree"     |
  | `CheckboxGroup` | Makes checkboxes act as radio buttons | Male / Female |
  | `Choice`        | Dropdown                              | Branch        |
  | `List`          | Scrollable list                       | Subjects      |

  ------

  ## 4. Your first window

  Every GUI program follows 5 steps:

  1. **Create** the window (a Frame). It exists only in memory.
  2. Give it a **size**. Without this it opens as a tiny strip.
  3. Decide the **layout** (arrangement rule).
  4. **Add** components.
  5. Make it **visible**.

  ```java
  import java.awt.*;
  
  public class FirstFrame {
      public static void main(String[] args) {
          Frame f = new Frame("My First Window");   // 1. create
  
          f.setSize(400, 300);                      // 2. size
          f.setLayout(new FlowLayout());            // 3. layout
  
          Label lbl = new Label("Hello, GUI!");
          Button btn = new Button("Click Me");
          f.add(lbl);                               // 4. add
          f.add(btn);
  
          f.setVisible(true);                       // 5. show
      }
  }
  ```

  **Two surprises when students run this:**

  - Clicking the button does **nothing**. We have a doorbell but nobody is listening. (See Event Handling.)
  - The **close (X) button does not work** in AWT. Stop the program with `Ctrl + C` in the terminal. We fix this in the Event Handling section.

  ### Two ways to make a window

  **Way 1:** create a Frame object (as above).

  **Way 2:** extend Frame (the common style in textbooks and exams):

  ```java
  import java.awt.*;
  
  public class MyWindow extends Frame {
  
      MyWindow() {
          super("My Window");           // sets the title
          setLayout(new FlowLayout());
          add(new Label("Name:"));
          add(new TextField(20));       // about 20 characters wide
          add(new Button("Submit"));
          setSize(400, 200);
          setVisible(true);
      }
  
      public static void main(String[] args) {
          new MyWindow();
      }
  }
  ```

  `MyWindow` **IS-A** Frame, so we can call `setSize`, `add` and `setVisible` directly.

  ------

  ## 5. Layout Managers

  When you write `add(button)`, you never say **where** it goes. A **Layout Manager** decides. If you gave fixed pixel positions yourself, the screen would break when the window is resized.

  ### Analogy: the teacher's seating plan

  Students (components) do not choose their seats. The teacher (layout manager) has a rule. Different teachers, different rules.

  ### 5.1 FlowLayout – "sit one after another"

  Components go **left to right in a row**. When the row is full, they wrap to the next row (like words in a Word document). Each component keeps its natural size.

  ```
  [ One ] [ Two ] [ Three ]
  setLayout(new FlowLayout());
  ```

  ### 5.2 BorderLayout – "five zones"

  The window is divided into **NORTH, SOUTH, EAST, WEST, CENTER**, like a map.

  ```
  +--------------------------------+
  |             NORTH              |
  +------+------------------+------+
  | WEST |      CENTER      | EAST |
  +------+------------------+------+
  |             SOUTH              |
  +--------------------------------+
  setLayout(new BorderLayout());
  add(new Button("Top"),    BorderLayout.NORTH);
  add(new Button("Bottom"), BorderLayout.SOUTH);
  add(new Button("Left"),   BorderLayout.WEST);
  add(new Button("Right"),  BorderLayout.EAST);
  add(new Button("Middle"), BorderLayout.CENTER);
  ```

  - **One component per region.** A second one in the same region replaces the first.
  - CENTER takes all the leftover space.
  - Components are **stretched** to fill their region.
  - Unused regions take no space.
  - Example: a text editor has the menu on top (NORTH), a status bar at the bottom (SOUTH), and the typing area in CENTER.

  ### 5.3 GridLayout – "equal benches in rows and columns"

  The window is divided into a grid of **equal-size cells**, like a calculator keypad.

  ```java
  setLayout(new GridLayout(4, 3));    // 4 rows, 3 columns
  [ 1 ] [ 2 ] [ 3 ]
  [ 4 ] [ 5 ] [ 6 ]
  [ 7 ] [ 8 ] [ 9 ]
  [ * ] [ 0 ] [ # ]
  ```

  - Components fill cells left to right, top to bottom, in the order added.
  - Every cell is the same size and the component is stretched to fill it.
  - `new GridLayout(rows, cols, hgap, vgap)` adds gaps in pixels.

  ### 5.4 Layout demo programs

  ```java
  import javax.swing.*;
  import java.awt.*;
  
  public class FlowDemo {
      public static void main(String[] args) {
          JFrame f = new JFrame("FlowLayout Demo");
          f.setLayout(new FlowLayout());
          f.add(new JButton("One"));
          f.add(new JButton("Two"));
          f.add(new JButton("Three"));
          f.add(new JButton("Four"));
          f.add(new JButton("Five"));
          f.setSize(300, 150);
          f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
          f.setVisible(true);
      }
  }
  ```

  Run it and make the window narrower with the mouse. The buttons wrap to the next row.

  ```java
  import javax.swing.*;
  import java.awt.*;
  
  public class BorderDemo {
      public static void main(String[] args) {
          JFrame f = new JFrame("BorderLayout Demo");
          f.setLayout(new BorderLayout());
          f.add(new JButton("North"),  BorderLayout.NORTH);
          f.add(new JButton("South"),  BorderLayout.SOUTH);
          f.add(new JButton("West"),   BorderLayout.WEST);
          f.add(new JButton("East"),   BorderLayout.EAST);
          f.add(new JButton("Center"), BorderLayout.CENTER);
          f.setSize(400, 300);
          f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
          f.setVisible(true);
      }
  }
  import javax.swing.*;
  import java.awt.*;
  
  public class GridDemo {
      public static void main(String[] args) {
          JFrame f = new JFrame("GridLayout Demo");
          f.setLayout(new GridLayout(3, 3, 5, 5));
          for (int i = 1; i <= 9; i++) {
              f.add(new JButton("" + i));
          }
          f.setSize(300, 300);
          f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
          f.setVisible(true);
      }
  }
  ```

  ### 5.5 Combining layouts with Panels

  No real screen fits one rule. The trick: put **Panels inside the Frame**, and give each Panel **its own layout**.

  Analogy: the school building is arranged in wings (BorderLayout), and each classroom has its own seating plan (GridLayout or FlowLayout).

  Calculator idea:

  - Frame uses BorderLayout.
  - Display box in NORTH.
  - A Panel with `GridLayout(4, 4)` holding 16 keys in CENTER.

  ```java
  f.setLayout(new BorderLayout());
  f.add(display, BorderLayout.NORTH);
  
  JPanel keys = new JPanel(new GridLayout(4, 4));
  // add 16 buttons to keys
  f.add(keys, BorderLayout.CENTER);
  ```

  ### 5.6 Default layouts (a common trap)

  | Container      | Default layout |
  | -------------- | -------------- |
  | Frame / JFrame | BorderLayout   |
  | Panel / JPanel | FlowLayout     |
  | Applet         | FlowLayout     |

  **The trap:** a student adds 3 buttons to a Frame without calling `setLayout`. Only the **last button** shows, filling the whole window. The default is BorderLayout, and `add()` without a region means CENTER. All three go into CENTER and each replaces the one before.

  ### 5.7 No layout: `setLayout(null)`

  You can switch the layout manager off and place everything yourself with `setBounds(x, y, width, height)`. Many textbooks use this, so students will see it. But the screen does not adjust when resized. Show it once, and use real layouts for lab work.

  ------

  ## 6. Event Handling

  Our window has a button, but clicking it does nothing. We need a way to say: "When this button is clicked, run this code."

  We do not know **when** the user will click. So we tell Java in advance: "When the click happens, you call my code."

  ### 6.1 Analogy: the doorbell

  - **Doorbell button**: where the action starts.
  - **The ring**: what happened. It carries information.
  - **Person inside the house**: hears the ring and decides what to do.

  Two important points:

  1. The doorbell does not open the door itself. It only rings. Someone else reacts.
  2. The person must be **at home and listening**. If nobody is inside, the bell rings and nothing happens.

  | Doorbell                | Java                             | Technical name                   |
  | ----------------------- | -------------------------------- | -------------------------------- |
  | Doorbell button         | The Button on screen             | **Event source**                 |
  | The ring                | Object with details of the click | **Event object** (`ActionEvent`) |
  | Person inside           | Object that knows what to do     | **Listener** (`ActionListener`)  |
  | Person agrees to listen | `button.addActionListener(...)`  | **Registering**                  |
  | Opening the door        | Your code                        | `actionPerformed()` method       |

  ### 6.2 Delegation Event Model

  > The event source does **not** handle the event itself. It **delegates** (hands over) the event to a listener object that has registered for it.

  **Three steps (write these in exams):**

  1. Import `java.awt.event.*` and make a class that **implements** the listener interface.
  2. **Override** the interface method and write the reaction code inside it.
  3. **Register** the listener with the source using `addXxxListener()`.

  Forgetting step 3 is the most common bug: the program runs, the button shows, the click does nothing. That is the "nobody is at home" bug.

  ### 6.3 Why `implements ActionListener`?

  `ActionListener` is an interface with exactly one method:

  ```java
  public void actionPerformed(ActionEvent e)
  ```

  It is a contract. The button says: "I will only call objects that have a method named `actionPerformed`." When your class implements the interface, it signs the contract. So the method name and signature must be exact.

  ### 6.4 First example: Click Counter (AWT)

  ```java
  import java.awt.*;
  import java.awt.event.*;
  
  public class ClickCounter extends Frame implements ActionListener {
  
      Label lbl;
      Button btn;
      int count = 0;
  
      ClickCounter() {
          super("Click Counter");
          setLayout(new FlowLayout());
  
          lbl = new Label("Clicks: 0     ");
          btn = new Button("Click Me");
  
          btn.addActionListener(this);      // register: "this" object will listen
  
          add(lbl);
          add(btn);
  
          // make the X button work (explained in 6.6)
          addWindowListener(new WindowAdapter() {
              public void windowClosing(WindowEvent e) {
                  System.exit(0);
              }
          });
  
          setSize(300, 150);
          setVisible(true);
      }
  
      public void actionPerformed(ActionEvent e) {
          count++;
          lbl.setText("Clicks: " + count);
      }
  
      public static void main(String[] args) {
          new ClickCounter();
      }
  }
  ```

  **Key points:**

  - `implements ActionListener`: the window signs the contract.
  - `btn.addActionListener(this)`: "when you are clicked, call **this** object's `actionPerformed`." The window holds the button and also listens to it.
  - **Nobody writes a line that calls `actionPerformed`.** Java calls it automatically when the click happens. This feels strange to students because in normal programs we call our own methods.
  - The extra spaces in `"Clicks: 0     "` keep room in the label, because AWT labels can cut longer text.

  ### 6.5 Many buttons, one listener: `getSource()`

  If both an "Add" and a "Clear" button use `this` as listener, both clicks go into the same `actionPerformed`. How do we know which one?

  Analogy: a front doorbell and a back doorbell ringing in the same room. The person inside checks **which door** the ring came from.

  ```java
  public void actionPerformed(ActionEvent e) {
      if (e.getSource() == addBtn) {
          // code for Add
      } else if (e.getSource() == clearBtn) {
          // code for Clear
      }
  }
  ```

  `e.getSource()` returns the component that caused the event. (`e.getActionCommand()` returns the button's label text. It is shorter, but it breaks if the label changes, so `getSource()` is safer.)

  ### 6.6 Closing the window: Adapter classes

  Clicking X creates a **window event**, so we need a `WindowListener`. But that interface has **7 methods**:

  ```
  windowOpened, windowClosing, windowClosed, windowIconified, windowDeiconified, windowActivated, windowDeactivated
  ```

  We only care about `windowClosing`, but an interface forces us to write all 7. Messy.

  **Analogy: the pre-filled form.** A form has 7 fields and you must fill all. Painful. Someone gives you a copy where all 7 are already filled with "N/A". You change only the field you care about.

  An **Adapter class** is that pre-filled form. `WindowAdapter` implements `WindowListener` with all 7 methods empty. You extend it and override only what you need.

  ```java
  addWindowListener(new WindowAdapter() {
      public void windowClosing(WindowEvent e) {
          System.exit(0);
      }
  });
  ```

  `new WindowAdapter() { ... }` is an **anonymous inner class**: a class with no name, created and used in one place (Inner Classes, Unit 2). Students can copy this block into any AWT window.

  | Listener              | Methods | Adapter class        |
  | --------------------- | ------- | -------------------- |
  | `WindowListener`      | 7       | `WindowAdapter`      |
  | `MouseListener`       | 5       | `MouseAdapter`       |
  | `KeyListener`         | 3       | `KeyAdapter`         |
  | `MouseMotionListener` | 2       | `MouseMotionAdapter` |
  | `ActionListener`      | 1       | None (not needed)    |

  ### 6.7 Mouse event example with an Adapter

  ```java
  import javax.swing.*;
  import java.awt.*;
  import java.awt.event.*;
  
  public class MouseDemo extends JFrame {
  
      JLabel info;
  
      MouseDemo() {
          super("Mouse Demo");
          info = new JLabel("Click anywhere in the window", JLabel.CENTER);
          add(info, BorderLayout.CENTER);
  
          // MouseListener has 5 methods, we need only one, so we use MouseAdapter
          addMouseListener(new MouseAdapter() {
              public void mouseClicked(MouseEvent e) {
                  info.setText("Clicked at x = " + e.getX() + ", y = " + e.getY());
              }
          });
  
          setSize(350, 200);
          setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
          setVisible(true);
      }
  
      public static void main(String[] args) {
          new MouseDemo();
      }
  }
  ```

  ### 6.8 The pattern for all events

  **XxxEvent → XxxListener → addXxxListener()**

  | User action                       | Event         | Listener              | Method(s)                                                    | Register with            |
  | --------------------------------- | ------------- | --------------------- | ------------------------------------------------------------ | ------------------------ |
  | Button click, Enter in text field | `ActionEvent` | `ActionListener`      | `actionPerformed`                                            | `addActionListener`      |
  | Tick checkbox, choose in dropdown | `ItemEvent`   | `ItemListener`        | `itemStateChanged`                                           | `addItemListener`        |
  | Key press                         | `KeyEvent`    | `KeyListener`         | `keyPressed`, `keyReleased`, `keyTyped`                      | `addKeyListener`         |
  | Mouse click, press, enter, exit   | `MouseEvent`  | `MouseListener`       | `mouseClicked`, `mousePressed`, `mouseReleased`, `mouseEntered`, `mouseExited` | `addMouseListener`       |
  | Mouse move, drag                  | `MouseEvent`  | `MouseMotionListener` | `mouseMoved`, `mouseDragged`                                 | `addMouseMotionListener` |
  | Window open, close, minimize      | `WindowEvent` | `WindowListener`      | 7 methods                                                    | `addWindowListener`      |

  Students need not memorise the table. If it is a mouse event, the listener is `MouseListener` and you register with `addMouseListener`.

  ------

  ## 7. Swing

  ### 7.1 Swing is AWT with a J in front

  | AWT                          | Swing                                            | Use                                 |
  | ---------------------------- | ------------------------------------------------ | ----------------------------------- |
  | `Frame`                      | `JFrame`                                         | Main window                         |
  | `Panel`                      | `JPanel`                                         | Box inside a window                 |
  | `Label`                      | `JLabel`                                         | Fixed text (can also show an image) |
  | `Button`                     | `JButton`                                        | Clickable button                    |
  | `TextField`                  | `JTextField`                                     | One-line input                      |
  | `TextArea`                   | `JTextArea`                                      | Multi-line input                    |
  | `Checkbox`                   | `JCheckBox`                                      | Tick box                            |
  | `Choice`                     | `JComboBox`                                      | Dropdown                            |
  | `List`                       | `JList`                                          | List of items                       |
  | (none)                       | `JPasswordField`                                 | Input that shows dots               |
  | `Checkbox` + `CheckboxGroup` | `JRadioButton` + `ButtonGroup`                   | Choose only one                     |
  | (none)                       | `JOptionPane`                                    | Ready-made pop-up boxes             |
  | (none)                       | `JTable`, `JTree`, `JTabbedPane`, `JProgressBar` | Advanced components                 |

  ### 7.2 Swing is built on top of AWT

  - `JFrame` extends AWT's `Frame`. Swing components extend `JComponent`, which extends AWT's `Container`.
  - Swing uses the **same layout managers** from `java.awt`.
  - Swing uses the **same event handling** from `java.awt.event`.

  So everything in sections 5 and 6 applies to Swing.

  ```
  Component (AWT)
     └── Container (AWT)
           ├── JComponent (Swing)
           │      ├── JButton, JLabel, JTextField, JTextArea,
           │      ├── JCheckBox, JRadioButton, JComboBox,
           │      └── JPanel, JTable, JList ...
           └── Window (AWT)
                  └── Frame (AWT)
                         └── JFrame (Swing)
  ```

  ### 7.3 What changes in JFrame

  1. **Closing is one line.**

     ```java
     setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
     ```

     No WindowAdapter needed. If you forget it, the window disappears but the program **keeps running** and the terminal stays busy.

  2. **Content pane.** A JFrame has an inner area called the content pane where components go. `add(...)` quietly adds to it. Old books write `getContentPane().add(...)`. It means the same.

  3. **`pack()`** makes the window exactly big enough for its components, instead of guessing a size with `setSize()`.

  ### 7.4 Imports (a common lab error)

  ```java
  import javax.swing.*;      // Swing components
  import java.awt.*;         // layouts
  import java.awt.event.*;   // events
  ```

  `javax.swing` is a different package from `java.awt`. Also, `import java.awt.*;` does **not** include the sub-package `java.awt.event`.

  ### 7.5 Radio buttons and ButtonGroup

  Analogy: the old car radio with push buttons. When you press one, the earlier one pops out. Only one stays pressed.

  - A `JRadioButton` alone does not know about the others.
  - `ButtonGroup` is the rule "only one in this group can be selected."
  - Without the group, a student can select both Male and Female.
  - `ButtonGroup` is invisible. You still add the radio buttons to the panel separately.

  ### 7.6 JOptionPane: quick pop-ups

  ```java
  JOptionPane.showMessageDialog(null, "Saved successfully!");               // message
  String name = JOptionPane.showInputDialog("Enter your name:");            // asks input
  int choice = JOptionPane.showConfirmDialog(null, "Are you sure?");        // Yes / No / Cancel
  if (choice == JOptionPane.YES_OPTION) {
      // user clicked Yes
  }
  ```

  ### 7.7 Reading and setting values

  | Component                           | Read                                      | Set                       |
  | ----------------------------------- | ----------------------------------------- | ------------------------- |
  | `JTextField`, `JTextArea`, `JLabel` | `getText()`                               | `setText("...")`          |
  | `JPasswordField`                    | `getPassword()` (returns `char[]`)        | `setText("...")`          |
  | `JRadioButton`, `JCheckBox`         | `isSelected()`                            | `setSelected(true/false)` |
  | `JComboBox`                         | `getSelectedItem()`, `getSelectedIndex()` | `setSelectedIndex(n)`     |
  | `ButtonGroup`                       | –                                         | `clearSelection()`        |

  Text from a field is always a **String**. For numbers, convert with `Integer.parseInt()` or `Double.parseDouble()` (Wrapper classes, Unit 3). Wrong input throws `NumberFormatException`, so use try/catch (Exception Handling, Unit 2).

  ### 7.8 Click Counter in Swing

  Compare with the AWT version. The event handling part is identical.

  ```java
  import javax.swing.*;
  import java.awt.*;
  import java.awt.event.*;
  
  public class SwingCounter extends JFrame implements ActionListener {
  
      JLabel lbl;
      JButton btn;
      int count = 0;
  
      SwingCounter() {
          super("Swing Counter");
          setLayout(new FlowLayout());
  
          lbl = new JLabel("Clicks: 0");
          btn = new JButton("Click Me");
          btn.addActionListener(this);
  
          add(lbl);
          add(btn);
  
          setSize(300, 150);
          setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
          setVisible(true);
      }
  
      public void actionPerformed(ActionEvent e) {
          count++;
          lbl.setText("Clicks: " + count);
      }
  
      public static void main(String[] args) {
          new SwingCounter();
      }
  }
  ```

  What changed: `Frame → JFrame`, `Label → JLabel`, `Button → JButton`, one close line added, WindowAdapter removed.

  ------

  ## 8. The recipe for any GUI program

  **6 steps:**

  1. **Sketch** the screen on paper: which labels, input boxes and buttons?
  2. **Choose the layout.** Usually BorderLayout for the main window, and a Panel with GridLayout for label and input pairs.
  3. **Declare components** as class variables (so `actionPerformed` can use them).
  4. **Create and add** them in the constructor.
  5. **Register the listener** on each button: `btn.addActionListener(this);`
  6. **Write the logic** in `actionPerformed`: **read → work → show**.

  ### Template

  ```java
  import javax.swing.*;
  import java.awt.*;
  import java.awt.event.*;
  
  public class MyApp extends JFrame implements ActionListener {
  
      // STEP 3: components as variables
      JTextField input;
      JButton btn;
      JLabel result;
  
      MyApp() {
          super("My App");
          setLayout(new FlowLayout());
  
          // STEP 4: create and add
          input = new JTextField(10);
          btn = new JButton("Go");
          result = new JLabel("Result will show here");
  
          add(new JLabel("Enter value:"));
          add(input);
          add(btn);
          add(result);
  
          // STEP 5: register listener
          btn.addActionListener(this);
  
          setSize(350, 150);
          setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
          setVisible(true);
      }
  
      // STEP 6: logic
      public void actionPerformed(ActionEvent e) {
          // read -> work -> show
      }
  
      public static void main(String[] args) {
          new MyApp();
      }
  }
  ```

  Only three things change from program to program: the components, the layout, and the code inside `actionPerformed`.

  ### Quick guide: which component?

  | The user must...              | Use                            |
  | ----------------------------- | ------------------------------ |
  | Type a short text or number   | `JTextField`                   |
  | Type a password               | `JPasswordField`               |
  | Type a long text              | `JTextArea`                    |
  | Click to do something         | `JButton`                      |
  | Pick one of a few options     | `JRadioButton` + `ButtonGroup` |
  | Tick yes/no                   | `JCheckBox`                    |
  | Pick from a long list         | `JComboBox`                    |
  | See a short result            | `JLabel`                       |
  | See a long result             | `JTextArea`                    |
  | Get a warning or confirmation | `JOptionPane`                  |

  ### Quick guide: which layout?

  - A few items in a row: `FlowLayout`
  - Label and input pairs (forms): `GridLayout(rows, 2)`
  - Keypad or equal buttons: `GridLayout`
  - Main screen with top, middle, bottom: `BorderLayout`
  - Complex screen: Panels inside a Frame, each with its own layout

  ------

  ## 9. Sample programs

  ### 9.1 Temperature Converter

  Sketch: a label, an input box, a Convert button, and a result label.

  ```java
  import javax.swing.*;
  import java.awt.*;
  import java.awt.event.*;
  
  public class TempConverter extends JFrame implements ActionListener {
  
      JTextField celsiusField;
      JButton convertBtn;
      JLabel resultLabel;
  
      TempConverter() {
          super("Temperature Converter");
          setLayout(new FlowLayout());
  
          celsiusField = new JTextField(8);
          convertBtn = new JButton("Convert");
          resultLabel = new JLabel("Fahrenheit: ");
  
          add(new JLabel("Celsius:"));
          add(celsiusField);
          add(convertBtn);
          add(resultLabel);
  
          convertBtn.addActionListener(this);
  
          setSize(400, 120);
          setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
          setVisible(true);
      }
  
      public void actionPerformed(ActionEvent e) {
          try {
              double c = Double.parseDouble(celsiusField.getText().trim());   // read
              double f = c * 9 / 5 + 32;                                      // work
              resultLabel.setText("Fahrenheit: " + f);                        // show
          } catch (NumberFormatException ex) {
              JOptionPane.showMessageDialog(this, "Please enter a valid number.");
          }
      }
  
      public static void main(String[] args) {
          new TempConverter();
      }
  }
  ```

  ### 9.2 Login Form

  Uses `JPasswordField`. Username is `admin`, password is `1234`.

  ```java
  import javax.swing.*;
  import java.awt.*;
  import java.awt.event.*;
  
  public class LoginForm extends JFrame implements ActionListener {
  
      JTextField userField;
      JPasswordField passField;
      JButton loginBtn;
  
      LoginForm() {
          super("Login");
          setLayout(new BorderLayout());
  
          JPanel form = new JPanel(new GridLayout(2, 2, 5, 5));
          form.add(new JLabel("Username:"));
          userField = new JTextField();
          form.add(userField);
          form.add(new JLabel("Password:"));
          passField = new JPasswordField();
          form.add(passField);
  
          loginBtn = new JButton("Login");
          loginBtn.addActionListener(this);
  
          add(form, BorderLayout.CENTER);
          add(loginBtn, BorderLayout.SOUTH);
  
          setSize(300, 130);
          setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
          setVisible(true);
      }
  
      public void actionPerformed(ActionEvent e) {
          String user = userField.getText().trim();
          String pass = new String(passField.getPassword());   // char[] to String
  
          if (user.equals("admin") && pass.equals("1234")) {
              JOptionPane.showMessageDialog(this, "Login successful");
          } else {
              JOptionPane.showMessageDialog(this, "Invalid credentials");
          }
      }
  
      public static void main(String[] args) {
          new LoginForm();
      }
  }
  ```

  ### 9.3 Colour Changer

  Three buttons change the colour of a panel. Uses `getSource()`.

  ```java
  import javax.swing.*;
  import java.awt.*;
  import java.awt.event.*;
  
  public class ColourChanger extends JFrame implements ActionListener {
  
      JPanel colourPanel;
      JButton redBtn, greenBtn, blueBtn;
  
      ColourChanger() {
          super("Colour Changer");
          setLayout(new BorderLayout());
  
          colourPanel = new JPanel();
          colourPanel.setBackground(Color.WHITE);
  
          redBtn = new JButton("Red");
          greenBtn = new JButton("Green");
          blueBtn = new JButton("Blue");
  
          redBtn.addActionListener(this);
          greenBtn.addActionListener(this);
          blueBtn.addActionListener(this);
  
          JPanel buttons = new JPanel(new FlowLayout());
          buttons.add(redBtn);
          buttons.add(greenBtn);
          buttons.add(blueBtn);
  
          add(colourPanel, BorderLayout.CENTER);
          add(buttons, BorderLayout.SOUTH);
  
          setSize(350, 250);
          setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
          setVisible(true);
      }
  
      public void actionPerformed(ActionEvent e) {
          if (e.getSource() == redBtn) {
              colourPanel.setBackground(Color.RED);
          } else if (e.getSource() == greenBtn) {
              colourPanel.setBackground(Color.GREEN);
          } else if (e.getSource() == blueBtn) {
              colourPanel.setBackground(Color.BLUE);
          }
      }
  
      public static void main(String[] args) {
          new ColourChanger();
      }
  }
  ```

  ### 9.4 Simple Calculator (two numbers, four operations)

  ```java
  import javax.swing.*;
  import java.awt.*;
  import java.awt.event.*;
  
  public class SimpleCalc extends JFrame implements ActionListener {
  
      JTextField num1Field, num2Field;
      JLabel resultLabel;
      JButton addBtn, subBtn, mulBtn, divBtn;
  
      SimpleCalc() {
          super("Simple Calculator");
          setLayout(new BorderLayout());
  
          JPanel form = new JPanel(new GridLayout(3, 2, 5, 5));
          form.add(new JLabel("First number:"));
          num1Field = new JTextField();
          form.add(num1Field);
          form.add(new JLabel("Second number:"));
          num2Field = new JTextField();
          form.add(num2Field);
          form.add(new JLabel("Result:"));
          resultLabel = new JLabel("-");
          form.add(resultLabel);
  
          addBtn = new JButton("+");
          subBtn = new JButton("-");
          mulBtn = new JButton("*");
          divBtn = new JButton("/");
          addBtn.addActionListener(this);
          subBtn.addActionListener(this);
          mulBtn.addActionListener(this);
          divBtn.addActionListener(this);
  
          JPanel buttons = new JPanel(new FlowLayout());
          buttons.add(addBtn);
          buttons.add(subBtn);
          buttons.add(mulBtn);
          buttons.add(divBtn);
  
          add(form, BorderLayout.CENTER);
          add(buttons, BorderLayout.SOUTH);
  
          setSize(320, 220);
          setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
          setVisible(true);
      }
  
      public void actionPerformed(ActionEvent e) {
          try {
              double a = Double.parseDouble(num1Field.getText().trim());
              double b = Double.parseDouble(num2Field.getText().trim());
              double r = 0;
  
              if (e.getSource() == addBtn) {
                  r = a + b;
              } else if (e.getSource() == subBtn) {
                  r = a - b;
              } else if (e.getSource() == mulBtn) {
                  r = a * b;
              } else if (e.getSource() == divBtn) {
                  if (b == 0) {
                      JOptionPane.showMessageDialog(this, "Cannot divide by zero.");
                      return;
                  }
                  r = a / b;
              }
              resultLabel.setText("" + r);
          } catch (NumberFormatException ex) {
              JOptionPane.showMessageDialog(this, "Please enter valid numbers.");
          }
      }
  
      public static void main(String[] args) {
          new SimpleCalc();
      }
  }
  ```

  ### 9.5 Student Registration Form (full example)

  Design:

  - The Frame uses **BorderLayout**.
  - CENTER holds a JPanel with **GridLayout(6, 2)**: label on the left, input on the right.
  - SOUTH holds a JTextArea (inside a JScrollPane) that shows the result.
  - One listener (`this`) handles both buttons using `getSource()`.
  - The gender row has a small FlowLayout panel inside, because two radio buttons must share one grid cell. This is the nested panels idea.

  ```java
  import javax.swing.*;
  import java.awt.*;
  import java.awt.event.*;
  
  public class StudentForm extends JFrame implements ActionListener {
  
      JTextField nameField, rollField;
      JRadioButton maleBtn, femaleBtn;
      ButtonGroup genderGroup;
      JComboBox<String> branchBox;
      JCheckBox hostelBox;
      JButton submitBtn, clearBtn;
      JTextArea output;
  
      StudentForm() {
          super("Student Registration");
          setLayout(new BorderLayout());
  
          JPanel form = new JPanel(new GridLayout(6, 2, 5, 5));
  
          form.add(new JLabel("Name:"));
          nameField = new JTextField();
          form.add(nameField);
  
          form.add(new JLabel("Roll No:"));
          rollField = new JTextField();
          form.add(rollField);
  
          form.add(new JLabel("Gender:"));
          maleBtn = new JRadioButton("Male");
          femaleBtn = new JRadioButton("Female");
          genderGroup = new ButtonGroup();
          genderGroup.add(maleBtn);
          genderGroup.add(femaleBtn);
          JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
          genderPanel.add(maleBtn);
          genderPanel.add(femaleBtn);
          form.add(genderPanel);
  
          form.add(new JLabel("Branch:"));
          String[] branches = {"CSE", "AI&ML", "ECE", "Mechanical", "Civil"};
          branchBox = new JComboBox<>(branches);
          form.add(branchBox);
  
          form.add(new JLabel("Hostel:"));
          hostelBox = new JCheckBox("Needs hostel");
          form.add(hostelBox);
  
          submitBtn = new JButton("Submit");
          clearBtn = new JButton("Clear");
          form.add(submitBtn);
          form.add(clearBtn);
  
          submitBtn.addActionListener(this);
          clearBtn.addActionListener(this);
  
          output = new JTextArea(6, 30);
          output.setEditable(false);
  
          add(form, BorderLayout.CENTER);
          add(new JScrollPane(output), BorderLayout.SOUTH);
  
          setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
          pack();
          setVisible(true);
      }
  
      public void actionPerformed(ActionEvent e) {
          if (e.getSource() == submitBtn) {
              String name = nameField.getText().trim();
              String roll = rollField.getText().trim();
  
              if (name.isEmpty() || roll.isEmpty()) {
                  JOptionPane.showMessageDialog(this, "Name and Roll No are required.");
                  return;
              }
  
              String gender = "Not selected";
              if (maleBtn.isSelected()) gender = "Male";
              else if (femaleBtn.isSelected()) gender = "Female";
  
              String branch = (String) branchBox.getSelectedItem();
              String hostel = hostelBox.isSelected() ? "Yes" : "No";
  
              output.setText("Name: " + name
                      + "\nRoll No: " + roll
                      + "\nGender: " + gender
                      + "\nBranch: " + branch
                      + "\nHostel: " + hostel);
  
          } else if (e.getSource() == clearBtn) {
              nameField.setText("");
              rollField.setText("");
              genderGroup.clearSelection();
              branchBox.setSelectedIndex(0);
              hostelBox.setSelected(false);
              output.setText("");
          }
      }
  
      public static void main(String[] args) {
          new StudentForm();
      }
  }
  ```

  How to walk students through it, in four questions:

  1. **Where is everything placed?** Frame: BorderLayout. Form panel in CENTER, output in SOUTH. Inside the form: GridLayout with two columns.
  2. **Who is listening?** The window itself (`this`), registered on both buttons.
  3. **Which button was clicked?** `e.getSource()`.
  4. **What does Submit do?** Read all values, check name and roll are not empty, build a string, show it in the text area.

  ### 9.6 Bank Account (OOP + Exceptions + GUI together)

  This program combines a class with **encapsulation**, a **custom exception**, **wrapper class parsing**, and a **GUI**. It is a good model for the difficult question in a test.

  ```java
  import javax.swing.*;
  import java.awt.*;
  import java.awt.event.*;
  
  class InsufficientFundsException extends Exception {
      InsufficientFundsException(String message) {
          super(message);
      }
  }
  
  class BankAccount {
      private double balance;
  
      BankAccount(double openingBalance) {
          balance = openingBalance;
      }
  
      double getBalance() {
          return balance;
      }
  
      void deposit(double amount) {
          if (amount <= 0) {
              throw new IllegalArgumentException("Amount must be more than 0.");
          }
          balance += amount;
      }
  
      void withdraw(double amount) throws InsufficientFundsException {
          if (amount <= 0) {
              throw new IllegalArgumentException("Amount must be more than 0.");
          }
          if (amount > balance) {
              throw new InsufficientFundsException("Not enough balance.");
          }
          balance -= amount;
      }
  }
  
  public class BankApp extends JFrame implements ActionListener {
  
      BankAccount account = new BankAccount(1000);   // opening balance 1000
  
      JLabel balanceLabel;
      JTextField amountField;
      JButton depositBtn, withdrawBtn;
  
      BankApp() {
          super("Bank Account");
          setLayout(new BorderLayout());
  
          balanceLabel = new JLabel("Balance: " + account.getBalance(), JLabel.CENTER);
  
          JPanel middle = new JPanel(new FlowLayout());
          middle.add(new JLabel("Amount:"));
          amountField = new JTextField(10);
          middle.add(amountField);
  
          JPanel buttons = new JPanel(new FlowLayout());
          depositBtn = new JButton("Deposit");
          withdrawBtn = new JButton("Withdraw");
          buttons.add(depositBtn);
          buttons.add(withdrawBtn);
  
          depositBtn.addActionListener(this);
          withdrawBtn.addActionListener(this);
  
          add(balanceLabel, BorderLayout.NORTH);
          add(middle, BorderLayout.CENTER);
          add(buttons, BorderLayout.SOUTH);
  
          setSize(350, 160);
          setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
          setVisible(true);
      }
  
      public void actionPerformed(ActionEvent e) {
          try {
              double amount = Double.parseDouble(amountField.getText().trim());
  
              if (e.getSource() == depositBtn) {
                  account.deposit(amount);
              } else if (e.getSource() == withdrawBtn) {
                  account.withdraw(amount);
              }
  
              balanceLabel.setText("Balance: " + account.getBalance());
              amountField.setText("");
  
          } catch (NumberFormatException ex) {
              JOptionPane.showMessageDialog(this, "Please enter a valid number.");
          } catch (InsufficientFundsException ex) {
              JOptionPane.showMessageDialog(this, ex.getMessage());
          } catch (IllegalArgumentException ex) {
              JOptionPane.showMessageDialog(this, ex.getMessage());
          }
      }
  
      public static void main(String[] args) {
          new BankApp();
      }
  }
  ```

  Teaching points:

  - `balance` is `private`. The GUI cannot change it directly, only through `deposit` and `withdraw` (encapsulation).
  - `InsufficientFundsException` is a custom checked exception, so `withdraw` must declare `throws`.
  - Catch order matters: `NumberFormatException` is a child of `IllegalArgumentException`, so the child must come first.
  - The GUI class only handles screen work. The business rules live in `BankAccount`.

  ------

  ## 10. How to compile and run

  A GUI program is compiled and run like any other Java file.

  ```
  javac StudentForm.java
  java StudentForm
  ```

  **Steps on Windows 11:**

  1. Check Java: run `javac -version` and `java -version`. Both must show a version. If `javac` is not found, install the JDK.
  2. Save the file as `ClassName.java`. The file name must be **exactly** the same as the `public class` name, including capital letters. In Notepad, set "Save as type" to **All Files**, or Windows saves it as `StudentForm.java.txt`.
  3. In File Explorer, open the folder, click the address bar, type `cmd`, press Enter.
  4. Compile: `javac StudentForm.java`. No message means success, and a `.class` file appears.
  5. Run: `java StudentForm`. Use the class name only, not `.java` or `.class`. The window opens.

  **What students will see:**

  - The title bar and X button are drawn by Windows 11.
  - The inside uses Swing's default **Metal look and feel**: grey background and slightly old-style buttons. It is not the Windows 11 style. This is normal.
  - To use the Windows look, add this at the start of `main`:

  ```java
  try {
      UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
  } catch (Exception e) {
      e.printStackTrace();
  }
  ```

  - To open the window in the centre of the screen, add `setLocationRelativeTo(null);` just before `setVisible(true)`.

  **Common errors at this step:**

  | Error                                                        | Reason                                                       |
  | ------------------------------------------------------------ | ------------------------------------------------------------ |
  | `'javac' is not recognized`                                  | JDK not installed or not in PATH                             |
  | `class X is public, should be declared in a file named X.java` | File name and class name do not match                        |
  | `cannot find symbol ... ActionListener`                      | Missing `import java.awt.event.*;`                           |
  | `Could not find or load main class`                          | Wrong folder, or typed `java X.class`                        |
  | `HeadlessException`                                          | No display (remote terminal). Run on the computer's own screen |

  Note: two students having the same class name in different folders is fine. The problem happens only when both files are in the same folder.

  ------

  ## 11. AWT vs Swing

  | Point              | AWT                                   | Swing                                                        |
  | ------------------ | ------------------------------------- | ------------------------------------------------------------ |
  | Package            | `java.awt`                            | `javax.swing`                                                |
  | Component type     | Heavyweight (OS draws)                | Lightweight (Java draws)                                     |
  | Look               | Changes with OS                       | Same on all OS, changeable look and feel                     |
  | Components         | Basic, limited                        | Rich (JTable, JTree, JTabbedPane, JProgressBar, JPasswordField) |
  | Class names        | `Button`, `Frame`                     | `JButton`, `JFrame`                                          |
  | Closing the window | Needs WindowListener or WindowAdapter | `setDefaultCloseOperation(EXIT_ON_CLOSE)`                    |
  | Architecture       | No MVC                                | Follows MVC (data and view kept separate)                    |
  | Relationship       | Older, the base                       | Built on top of AWT, uses AWT layouts and events             |

  ------

  ## 12. Common mistakes in the lab

  1. **Window does not appear** → forgot `setVisible(true)`.
  2. **Window is a tiny strip** → forgot `setSize()` or `pack()`.
  3. **AWT window will not close** → no WindowAdapter. Press `Ctrl + C` in the terminal.
  4. **Swing window closes but terminal stays busy** → forgot `EXIT_ON_CLOSE`.
  5. **Button click does nothing** → forgot `addActionListener(this)`.
  6. **Error "does not override abstract method actionPerformed"** → wrong method name or signature. It must be exactly `public void actionPerformed(ActionEvent e)`.
  7. **Only one component visible in a Frame** → default BorderLayout puts everything in CENTER. Set a layout.
  8. **Both radio buttons can be selected** → forgot `ButtonGroup`.
  9. **`cannot find symbol ActionListener`** → missing `import java.awt.event.*;`.
  10. **Mixing `Button` and `JButton` in one window** → avoid mixing AWT and Swing components.
  11. **Number from a text field gives an error** → text is always a String. Use `Integer.parseInt` or `Double.parseDouble`, with try/catch.

  ------

  ## 13. Quick revision points

  - GUI programs are **event-driven**: they wait for the user and react.
  - **Component** = visible item. **Container** = holds other components. Frame and Panel are containers.
  - Layout managers: **FlowLayout** (row, wraps), **BorderLayout** (5 regions), **GridLayout** (equal grid).
  - Defaults: Frame/JFrame → BorderLayout. Panel/JPanel → FlowLayout.
  - **Delegation Event Model**: Source → Event object → Listener.
  - Steps: implement the listener → override the method → register with `addXxxListener()`.
  - `e.getSource()` tells which component caused the event.
  - **Adapter classes** are pre-filled listeners, so you override only what you need.
  - **AWT** = heavyweight. **Swing** = lightweight, J-classes, built on AWT.
  - `JFrame.EXIT_ON_CLOSE` closes a Swing app. AWT needs a WindowAdapter.
  - Pattern: **XxxEvent → XxxListener → addXxxListener**.

  ------

  ## 14. Short answer questions (2 marks each)

  1. What is a GUI?
  2. What is the difference between a Component and a Container?
  3. What is the difference between Frame and Panel?
  4. What is a Layout Manager? Name three layout managers.
  5. What is the default layout of Frame and of Panel?
  6. What is an event? What is an event source?
  7. What is a listener? Which method does `ActionListener` have?
  8. What is the Delegation Event Model?
  9. What are adapter classes? Why are they used?
  10. What are heavyweight components? Give one example.
  11. What are lightweight components? Give one example.
  12. What is the use of `ButtonGroup`?
  13. What is the use of `JOptionPane`?
  14. What does `setVisible(true)` do?
  15. What is the use of `pack()`?
  16. What does `JFrame.EXIT_ON_CLOSE` do?
  17. In which packages are AWT and Swing?
  18. What is the use of `e.getSource()`?
  19. Which listener and method handle a mouse click?
  20. Why must a number from a `JTextField` be converted before use?

  ### Answers (short)

  1. A GUI is a graphical interface with windows, buttons and boxes, so the user can interact with a program by clicking and typing instead of console commands.
  2. A component is any visible item (button, label). A container is a component that can hold other components (Frame, Panel).
  3. Frame is a full window with a title bar and buttons. Panel is a plain box placed inside a window to group components.
  4. A layout manager decides the position and size of components in a container. FlowLayout, BorderLayout, GridLayout.
  5. Frame: BorderLayout. Panel: FlowLayout.
  6. An event is an action done by the user (click, key press). The event source is the component where it happens (for example a button).
  7. A listener is an object that reacts to an event. `ActionListener` has `actionPerformed(ActionEvent e)`.
  8. The source does not handle the event itself. It delegates it to a listener that is registered with it.
  9. An adapter class is a class that implements a listener interface with empty methods. It lets us override only the method we need.
  10. Components drawn by the operating system using native peers. Example: AWT `Button`.
  11. Components drawn by Java itself, without OS peers. Example: Swing `JButton`.
  12. It makes sure only one radio button in the group can be selected at a time.
  13. It shows ready-made pop-up boxes for messages, input and confirmation.
  14. It shows the window on the screen. Without it, the window stays hidden.
  15. It sizes the window to fit exactly all its components.
  16. It stops the program when the window's close button is clicked.
  17. AWT: `java.awt`. Swing: `javax.swing`.
  18. It returns the component that caused the event, so we can know which button was clicked.
  19. `MouseListener`, method `mouseClicked(MouseEvent e)`.
  20. Text fields always give a String. To do arithmetic we convert it with `Integer.parseInt()` or `Double.parseDouble()`.

  ------

  ## 15. Find the output / find the error

  **Q1.** A Frame with three buttons is made as below. How many buttons are visible?

  ```java
  Frame f = new Frame("Test");
  f.add(new Button("A"));
  f.add(new Button("B"));
  f.add(new Button("C"));
  f.setSize(300, 200);
  f.setVisible(true);
  ```

  **Q2.** A student writes this. What happens?

  ```java
  public class Test extends Frame implements ActionListener {
      public void actionPerform(ActionEvent e) {
          System.out.println("Clicked");
      }
  }
  ```

  **Q3.** A JFrame program creates the window, adds components, but has no `setVisible(true)`. What is the output?

  **Q4.** A button is created and added to the window, and `actionPerformed` is written correctly. But `addActionListener` is never called. What happens when the button is clicked?

  **Q5.** A Swing program has no `setDefaultCloseOperation`. The user clicks X. What happens?

  **Q6.** What does this program show?

  ```java
  JFrame f = new JFrame("Grid");
  f.setLayout(new GridLayout(2, 2));
  for (int i = 1; i <= 5; i++) {
      f.add(new JButton("" + i));
  }
  f.setSize(300, 200);
  f.setVisible(true);
  ```

  **Q7.** What is the value shown in the label after the button is clicked 3 times?

  ```java
  int count = 0;
  public void actionPerformed(ActionEvent e) {
      count++;
      lbl.setText("Clicks: " + count);
  }
  ```

  **Q8.** A student adds `JRadioButton` "Male" and "Female" to a panel without a `ButtonGroup`. What problem will the user see?

  ### Answers

  1. Only **one** button, "C", is visible and fills the whole window. The default layout of Frame is BorderLayout, and `add()` without a region means CENTER. Each new button replaces the previous one.
  2. **Compile error.** The class does not override the required method `actionPerformed`. The name `actionPerform` is wrong, so the class is not abstract and does not implement the interface method.
  3. **Nothing is shown.** The window is created in memory but never displayed. (The program may keep running in the background.)
  4. **Nothing happens.** No listener is registered, so nobody hears the click. (The doorbell rings in an empty house.)
  5. The window **disappears, but the program keeps running** in the background, and the terminal stays busy. The default close action only hides the window.
  6. A grid with **2 rows and 3 columns**. When the number of rows is fixed, Java works out the columns from the number of components. Buttons 1, 2, 3 in the first row, 4 and 5 in the second row, and the last cell is empty.
  7. `Clicks: 3`
  8. The user can select **both** radio buttons at the same time. Without a `ButtonGroup`, the buttons do not know about each other.

  ------

  ## 16. Long answer questions

  **L1. (10 marks)** Explain the Delegation Event Model with a neat diagram. Write a program that shows the number of times a button is clicked.

  *Answer points:* definition; three parts (source, event object, listener); diagram of Source → Event → Listener; three steps (implement, override, register); the doorbell analogy; Click Counter program from section 6.4 or 7.8.

  **L2. (10 marks)** Explain FlowLayout, BorderLayout and GridLayout with examples.

  *Answer points:* for each one, the rule, a small diagram, one code snippet, one real example (text editor for BorderLayout, calculator keypad for GridLayout); default layouts of Frame and Panel; nesting Panels.

  **L3. (5 marks)** Compare AWT and Swing.

  *Answer points:* table from section 11 with at least 6 points.

  **L4. (5 marks)** What are adapter classes? Why are they needed? Explain with an example.

  *Answer points:* listener interfaces with many methods; pre-filled form analogy; `WindowAdapter` with `windowClosing` example; table of adapters; no adapter for `ActionListener`.

  **L5. (5 marks)** Draw and explain the AWT class hierarchy.

  *Answer points:* diagram from section 3; Component, Container, Panel, Window, Frame; Container is also a Component.

  **L6. (10 marks)** Write a Swing program for a login screen with a username field, a password field and a Login button. Show "Login successful" for username `admin` and password `1234`, and "Invalid credentials" otherwise.

  *Answer:* Program in section 9.2.

  **L7. (10 marks)** Write a Swing program for a simple calculator that takes two numbers and has buttons for add, subtract, multiply and divide. Handle wrong input and divide by zero.

  *Answer:* Program in section 9.4.

  **L8. Difficult applied question (15 marks)**

  > Design a Swing application for a bank account. Create a class `BankAccount` with a private balance and methods `deposit` and `withdraw`. If the user tries to withdraw more than the balance, throw a user-defined exception `InsufficientFundsException`. The screen must show the current balance, an amount field, and Deposit and Withdraw buttons. Wrong input (letters, negative numbers, empty field) must show an error message. Use proper OOP principles.

  *Answer points:* separate `BankAccount` class (encapsulation); custom exception class that extends `Exception`; `throws` in `withdraw`; GUI class extends `JFrame implements ActionListener`; one listener with `getSource()`; `Double.parseDouble` inside try/catch; catch `NumberFormatException` before `IllegalArgumentException`; `JOptionPane` for errors. Model answer: section 9.6.

  **L9. Difficult applied question (15 marks)**

  > Write a Swing program for a student marks screen. The user enters marks for 3 subjects (out of 100). On clicking "Result", the program shows the total, the percentage and the grade (75 and above: Distinction, 60 to 74: First Class, 40 to 59: Pass, below 40: Fail). Marks outside 0 to 100 or non-numeric input must show an error. A "Clear" button must reset all fields. Use a separate class `Student` that holds the marks and calculates total, percentage and grade.

  *Answer points:* `Student` class with private fields and methods `getTotal()`, `getPercentage()`, `getGrade()`; GridLayout form panel; try/catch for `NumberFormatException`; range check; two buttons handled with `getSource()`.

  ------

  ## 17. Practice programs for students

  These are for students to try on their own. Each one uses the 6-step recipe from section 8. Do them in order.

  **Rules for every program:**

  - Save the file as `ClassName.java` and use the same name for the class.
  - Use `JFrame`, and add `setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);`
  - Use `implements ActionListener` and register each button.
  - Start by drawing the screen on paper.

  ### Level 1: Easy

  **P1. Greeting**

  - Screen: a text field for name, a "Greet" button, a label.
  - On click: the label shows `Hello, <name>!`
  - Components: `JTextField`, `JButton`, `JLabel`. Layout: `FlowLayout`.
  - Extra: if the name is empty, show a message using `JOptionPane`.

  **P2. Counter**

  - Screen: a label showing the number, and three buttons: `+`, `-`, `Reset`.
  - On click: `+` adds 1, `-` subtracts 1, `Reset` sets it to 0.
  - Hint: use `e.getSource()` to find the button. Keep the number in an `int` variable.

  **P3. Even or Odd**

  - Screen: a text field, a "Check" button, a label.
  - On click: show "Even" or "Odd".
  - Hint: convert the text with `Integer.parseInt`. Use `try/catch` for wrong input.

  **P4. Show / Hide text**

  - Screen: a label with some text, and a button "Hide/Show".
  - On click: the label becomes hidden, and on the next click visible again.
  - Hint: `label.setVisible(false)` and `label.setVisible(true)`. Use a `boolean` variable.

  ### Level 2: Medium

  **P5. Simple Interest Calculator**

  - Screen: three input fields (Principal, Rate, Time in years), a "Calculate" button, and a result label.
  - Formula: `SI = P × R × T / 100`.
  - Layout: `GridLayout(4, 2)` for the labels and fields, and the button and result below.
  - Extra: show an error if any value is negative.

  **P6. Marks and Grade**

  - Screen: three fields for marks (out of 100), a "Result" button, and a text area for the output.
  - Show total, percentage and grade (use the grade rules from question L9).
  - Extra: a "Clear" button.

  **P7. Text Case Converter**

  - Screen: a text area, and three buttons: "UPPER", "lower", "Clear".
  - On click: change the text in the text area.
  - Hint: `getText()`, `toUpperCase()`, `toLowerCase()`, `setText()`. Put the text area inside a `JScrollPane`.

  **P8. Choose your food order**

  - Screen: three checkboxes (Tea ₹10, Samosa ₹15, Sandwich ₹40), and a "Total" button.
  - On click: show the total of the ticked items in a label.
  - Hint: `isSelected()` on each checkbox.

  **P9. Gender and Course Survey**

  - Screen: name field, two radio buttons (Male, Female) in a `ButtonGroup`, a dropdown with 4 courses, a "Submit" button, and a text area.
  - On click: show all selected values in the text area.
  - Hint: this is the Student Registration Form (section 9.5), with different fields.

  ### Level 3: Challenging

  **P10. Calculator with keypad**

  - Screen: a text field at the top (NORTH), and a panel with `GridLayout(4, 4)` holding the buttons `7 8 9 /`, `4 5 6 *`, `1 2 3 -`, `0 C = +`.
  - Behaviour: digits are added to the display. After an operator, the next number is entered. `=` shows the result. `C` clears.
  - Hint: use `getActionCommand()` to read the button text, and variables for the first number and the operator.

  **P11. Number Guessing Game**

  - Screen: a label with instructions, a text field, a "Guess" button, a label for the hint.
  - The program picks a random number from 1 to 100 (use `Math.random()`).
  - After each guess, show "Too high", "Too low" or "Correct! You took N tries."
  - Extra: a "New Game" button.

  **P12. Mini ATM**

  - Make a `BankAccount` class with `deposit` and `withdraw`, like in section 9.6.
  - Add a PIN screen first: the user must enter the correct 4-digit PIN (use `JPasswordField`). After 3 wrong attempts, show a message and close the program.
  - After a correct PIN, open the account window.

  **P13. Mouse Painter**

  - Screen: a window with a white `JPanel`.
  - When the user clicks on the panel, a small coloured square should appear at that point.
  - Hint: use `MouseAdapter` and `mouseClicked`, and draw in `paintComponent`. Keep the clicked points in an array. (This one needs a little self-study: search for "Swing paintComponent".)

  ------

  ## 18. Applets (short overview)

  ### 18.1 What is an applet?

  An **applet** is a small Java program that runs **inside a web page** (in a browser) or in a tool called `appletviewer`. It has **no `main()` method**. A normal application starts itself. An applet does not.

  **Analogy: a guest performer at a function.** The browser is the host and the stage. The performer (applet) does not decide when to start. The host calls the performer: "come on stage" (`start`), "perform now" (`paint`), "leave the stage" (`stop`). The applet only fills in what to do at each call. This is the same "Java calls my method" idea as `actionPerformed`.

  **Important note for teaching:** applets are **outdated**. Browsers stopped supporting them, and the Applet API is deprecated for removal from Java 17. On JDK 11 and newer there is no `appletviewer`. Teach applets as theory and exam code. A live demo works only on an old JDK 8.

  ### 18.2 Applet classes

  ```
  Component → Container → Panel → Applet → JApplet (Swing version)
  ```

  - `java.applet.Applet` extends `Panel`, so an applet **is a Panel**. Its default layout is FlowLayout, and you can `add()` buttons and text fields to it like in a Frame.
  - `javax.swing.JApplet` is the Swing version.

  ### 18.3 Life cycle

  | Method              | When the browser calls it                                    | Typical use                         |
  | ------------------- | ------------------------------------------------------------ | ----------------------------------- |
  | `init()`            | Once, when the applet is loaded                              | Create components, set up variables |
  | `start()`           | After `init()`, and every time the page becomes visible again | Start animation or threads          |
  | `paint(Graphics g)` | Whenever the applet must be drawn                            | Draw text and shapes                |
  | `stop()`            | When the user leaves the page                                | Pause animation or threads          |
  | `destroy()`         | Once, when the applet is removed                             | Release resources                   |

  Order: `init → start → paint → (stop → start again) → stop → destroy`.

  ### 18.4 A simple applet

  ```java
  import java.applet.Applet;
  import java.awt.Graphics;
  
  /*
  <applet code="HelloApplet" width="300" height="150">
  </applet>
  */
  
  public class HelloApplet extends Applet {
  
      public void paint(Graphics g) {
          g.drawString("Hello, Applet!", 50, 60);   // text at x = 50, y = 60
          g.drawRect(30, 30, 150, 50);              // x, y, width, height
      }
  }
  ```

  The comment block with the `<applet>` tag lets `appletviewer` run the file directly.

  ### 18.5 How to run (needs JDK 8 or older)

  ```
  javac HelloApplet.java
  appletviewer HelloApplet.java
  ```

  Or write a small HTML file with the same `<applet code="HelloApplet" width="300" height="150"></applet>` tag and open it with `appletviewer file.html`.

  ### 18.6 Applet vs Application

  | Point           | Applet                        | Application                 |
  | --------------- | ----------------------------- | --------------------------- |
  | `main()` method | Not needed                    | Required                    |
  | Who starts it   | Browser or appletviewer       | `java ClassName`            |
  | Runs inside     | A web page                    | Its own window or console   |
  | Base class      | `Applet` or `JApplet`         | Any class                   |
  | File access     | Restricted (security sandbox) | Full access                 |
  | Drawing         | `paint(Graphics g)`           | Own windows (Frame, JFrame) |

  **Security restrictions (common exam point):** an applet cannot read or write files on the user's computer, cannot connect to any server except the one it came from, and cannot run local programs.

  ### 18.7 Questions on applets

  **Short (2 marks)**

  1. What is an applet?
  2. Name the five life cycle methods of an applet.
  3. Why does an applet not need a `main()` method?
  4. What is the use of `paint(Graphics g)`?
  5. Name two restrictions on applets.

  **Answers:** (1) A small Java program that runs inside a web page or `appletviewer`. (2) `init`, `start`, `paint`, `stop`, `destroy`. (3) The browser creates the applet and calls its life cycle methods. (4) It draws text and shapes on the applet. (5) Cannot access local files; can connect only to the host it came from.

  **Long (5 marks):** Explain the applet life cycle with a diagram. Write a simple applet that displays a message.

  **Long (5 marks):** Differentiate between an applet and an application.

  ------

  ## 19. Teaching notes

  - Spend the most time on the **doorbell analogy** and the idea that **nobody calls `actionPerformed`**. If this clicks, JDBC forms and later programs become easy.
  - Do not teach adapter classes and anonymous inner class syntax in depth. Teach the **reason** (pre-filled form) and give students the block to copy.
  - Teach AWT concepts once, then build all lab programs in Swing.
  - Applets are outdated and cannot run on modern JDKs. Teach them as theory for the exam (life cycle, applet vs application, restrictions).
  - The usual exam questions: Delegation Event Model, AWT vs Swing, layout managers, adapter classes, and "write a program for a button click, login form or calculator".
  - The Student Registration Form (section 9.5) is the base for the JDBC topic. There, Submit will save the data into a database instead of only showing it.