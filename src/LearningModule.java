// Programming Language Learning App - Learning Module (TMF 2954 Project)
// Creator: YASHINII A/P SUKUMAR (102263)
// Purpose: Provides Java programming lessons through explanations, code examples,
// expected outputs, visual materials and lesson videos. It also tracks completed
// lessons and awards points through the Gamification module.
// Tester: Noami

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import uk.co.caprica.vlcj.player.component.EmbeddedMediaPlayerComponent;

public class LearningModule extends JFrame {

        // Colour palette
        private final Color PINK = Color.decode("#FB699F");
        private final Color SOFT_PINK = Color.decode("#FE9FC6");
        private final Color BLUSH = Color.decode("#FFE8F0");
        private final Color WHITE = Color.WHITE;
        private final Color DARK = Color.decode("#333333");
        private final Color GREEN = Color.decode("#4ADD82");

        // Lesson data
        private final String[] titles = {
                        "Introduction to Java",
                        "Java Variables",
                        "Java Data Types",
                        "Java Operators",
                        "Conditional Statements",
                        "Loops",
                        "Arrays",
                        "Methods",
                        "Classes and Objects",
                        "Inheritance"
        };
        // Video files for each lesson
        private final String[] videoFiles = {
                        "resources/Videos/Lesson 1.mp4",
                        "resources/Videos/lesson2.mp4",
                        "resources/Videos/lesson3.mp4",
                        "resources/Videos/lesson 4.mp4",
                        "resources/Videos/lesson 5.mp4",
                        "resources/Videos/lesson 6.mp4",
                        "resources/Videos/lesson7.mp4",
                        "resources/Videos/lesson 8.mp4",
                        "resources/Videos/lesson 9.mp4",
                        "resources/Videos/lesson10.mp4"
        };
        private final String[] explanations = {
                        "Java is a high-level, object-oriented programming language. " +
                                        "It is used to develop desktop, web and mobile applications. " +
                                        "Java programs run using the Java Virtual Machine (JVM).",

                        "A variable is a named storage location used to hold data. " +
                                        "In Java, variables must be declared with a data type and a name.",

                        "Java provides different data types to store information. " +
                                        "Common primitive types include int, double, char and boolean.",

                        "Operators are symbols used to perform operations on values. " +
                                        "Java supports arithmetic, comparison and logical operators.",

                        "Conditional statements allow a program to make decisions. " +
                                        "The if, else if and else statements execute code based on conditions.",

                        "Loops are used to repeat a block of code. " +
                                        "Java provides for, while and do-while loops.",

                        "An array stores multiple values of the same data type " +
                                        "in a single variable. Array elements are accessed using indexes.",

                        "A method is a reusable block of code that performs a task. " +
                                        "Methods can accept parameters and return values.",

                        "A class is a blueprint for creating objects. " +
                                        "An object is an instance of a class containing data and behaviour.",

                        "Inheritance allows one class to acquire the fields and methods " +
                                        "of another class. Java uses the extends keyword."
        };

        private final String[] examples = {
                        "public class Main {\n" +
                                        "    public static void main(String[] args) {\n" +
                                        "        System.out.println(\"Hello, Java!\");\n" +
                                        "    }\n" +
                                        "}",

                        "public class Main {\n" +
                                        "    public static void main(String[] args) {\n" +
                                        "        String name = \"Yash\";\n" +
                                        "        int age = 20;\n" +
                                        "        System.out.println(name);\n" +
                                        "        System.out.println(age);\n" +
                                        "    }\n" +
                                        "}",

                        "public class Main {\n" +
                                        "    public static void main(String[] args) {\n" +
                                        "        int age = 20;\n" +
                                        "        double price = 12.50;\n" +
                                        "        char grade = 'A';\n" +
                                        "        boolean passed = true;\n" +
                                        "    }\n" +
                                        "}",

                        "public class Main {\n" +
                                        "    public static void main(String[] args) {\n" +
                                        "        int a = 10;\n" +
                                        "        int b = 5;\n" +
                                        "        System.out.println(a + b);\n" +
                                        "        System.out.println(a - b);\n" +
                                        "        System.out.println(a * b);\n" +
                                        "    }\n" +
                                        "}",

                        "public class Main {\n" +
                                        "    public static void main(String[] args) {\n" +
                                        "        int mark = 80;\n" +
                                        "        if (mark >= 50) {\n" +
                                        "            System.out.println(\"Pass\");\n" +
                                        "        } else {\n" +
                                        "            System.out.println(\"Fail\");\n" +
                                        "        }\n" +
                                        "    }\n" +
                                        "}",

                        "public class Main {\n" +
                                        "    public static void main(String[] args) {\n" +
                                        "        for (int i = 1; i <= 5; i++) {\n" +
                                        "            System.out.println(i);\n" +
                                        "        }\n" +
                                        "    }\n" +
                                        "}",

                        "public class Main {\n" +
                                        "    public static void main(String[] args) {\n" +
                                        "        int[] numbers = {10, 20, 30};\n" +
                                        "        System.out.println(numbers[0]);\n" +
                                        "        System.out.println(numbers[1]);\n" +
                                        "    }\n" +
                                        "}",

                        "public class Main {\n" +
                                        "    static int add(int a, int b) {\n" +
                                        "        return a + b;\n" +
                                        "    }\n" +
                                        "    public static void main(String[] args) {\n" +
                                        "        System.out.println(add(5, 3));\n" +
                                        "    }\n" +
                                        "}",

                        "class Student {\n" +
                                        "    String name;\n" +
                                        "    void study() {\n" +
                                        "        System.out.println(\"Studying Java\");\n" +
                                        "    }\n" +
                                        "}\n" +
                                        "public class Main {\n" +
                                        "    public static void main(String[] args) {\n" +
                                        "        Student s = new Student();\n" +
                                        "        s.name = \"Yash\";\n" +
                                        "        s.study();\n" +
                                        "    }\n" +
                                        "}",

                        "class Animal {\n" +
                                        "    void eat() {\n" +
                                        "        System.out.println(\"Eating\");\n" +
                                        "    }\n" +
                                        "}\n" +
                                        "class Dog extends Animal {\n" +
                                        "    void bark() {\n" +
                                        "        System.out.println(\"Barking\");\n" +
                                        "    }\n" +
                                        "}\n" +
                                        "public class Main {\n" +
                                        "    public static void main(String[] args) {\n" +
                                        "        Dog dog = new Dog();\n" +
                                        "        dog.eat();\n" +
                                        "        dog.bark();\n" +
                                        "    }\n" +
                                        "}"
        };

        private final String[] outputs = {
                        "Hello, Java!",
                        "Yash\n20",
                        "age = 20\nprice = 12.5\ngrade = A\npassed = true",
                        "15\n5\n50",
                        "Pass",
                        "1\n2\n3\n4\n5",
                        "10\n20",
                        "8",
                        "Studying Java",
                        "Eating\nBarking"
        };

        private int currentLesson = 0;
        private final Gamification gamification;

        private JLabel lessonTitle;
        private JLabel progressLabel;
        private JProgressBar progressBar;
        private JTextArea explanationArea;
        private JTextArea codeArea;
        private JTextArea outputArea;
        private JButton previousButton;
        private JButton nextButton;
        private JButton playVideoButton;
        private JButton pauseVideoButton;
        private JButton stopVideoButton;
        private EmbeddedMediaPlayerComponent mediaPlayerComponent;
        private JPanel videoPanel;
        private JPanel visualPanel;

        // Default constructor for independent testing
        public LearningModule() {
                this(new Gamification("default"));
        }

        // Constructor using the logged-in user's Gamification object
        public LearningModule(Gamification gamification) {

                if (gamification == null) {
                        throw new IllegalArgumentException(
                                        "Gamification cannot be null.");
                }

                this.gamification = gamification;

                mediaPlayerComponent = new EmbeddedMediaPlayerComponent();

                setTitle("Java Learning Module");
                setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                setLayout(new BorderLayout(15, 15));
                getContentPane().setBackground(BLUSH);

                AppConfig.applyWindowSettings(this);

                addWindowListener(new WindowAdapter() {
                        @Override
                        public void windowClosed(WindowEvent e) {
                                mediaPlayerComponent.release();
                        }
                });

                add(createHeader(), BorderLayout.NORTH);
                add(createLessonContent(), BorderLayout.CENTER);
                add(createNavigation(), BorderLayout.SOUTH);

                displayLesson();
        }

        // Record completion of the current lesson
        private void completeCurrentLesson() {

                String lessonId = "Lesson-" + (currentLesson + 1);

                gamification.completeLesson(lessonId);

                updateProgressDisplay();
        }

        // Update lesson completion progress
        private void updateProgressDisplay() {

                int completed = Math.min(gamification.getCompletedLessons(), titles.length);
                int percentage = (completed * 100) / titles.length;

                progressLabel.setText(
                                "Lesson " + (currentLesson + 1) + " of " + titles.length
                                                + " | Completed: " + completed);

                progressBar.setValue(completed);

                progressBar.setString(
                                completed + " / " + titles.length + " Lessons (" + percentage + "%)");
        }

        private JPanel createHeader() {

                JPanel header = new JPanel();
                header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
                header.setBackground(PINK);
                header.setBorder(
                                BorderFactory.createEmptyBorder(10, 12, 10, 12));

                JLabel heading = new JLabel("Java Learning Centre");
                heading.setFont(new Font("Arial", Font.BOLD, 18));
                heading.setForeground(WHITE);
                heading.setAlignmentX(Component.CENTER_ALIGNMENT);

                progressLabel = new JLabel();
                progressLabel.setForeground(WHITE);
                progressLabel.setFont(new Font("Arial", Font.BOLD, 12));
                progressLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

                header.add(heading);
                header.add(Box.createVerticalStrut(5));
                header.add(progressLabel);

                return header;
        }

        private JPanel createLessonContent() {

                JPanel content = new JPanel();
                content.setBackground(BLUSH);
                content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
                content.setBorder(
                                BorderFactory.createEmptyBorder(10, 12, 10, 12));

                lessonTitle = new JLabel();
                lessonTitle.setFont(new Font("Arial", Font.BOLD, 17));
                lessonTitle.setForeground(DARK);
                lessonTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

                progressBar = new JProgressBar(0, 10);
                progressBar.setForeground(GREEN);
                progressBar.setStringPainted(true);
                progressBar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 18));
                progressBar.setAlignmentX(Component.LEFT_ALIGNMENT);

                content.add(lessonTitle);
                content.add(Box.createVerticalStrut(12));
                content.add(progressBar);
                content.add(Box.createVerticalStrut(15));

                // Explanation
                content.add(createSectionTitle("Lesson Explanation"));

                explanationArea = createTextArea(4);
                explanationArea.setLineWrap(true);
                explanationArea.setWrapStyleWord(true);
                explanationArea.setFont(new Font("Arial", Font.PLAIN, 12));

                content.add(createTextPanel(explanationArea, 100));
                content.add(Box.createVerticalStrut(12));

                // Visual learning illustration
                content.add(createSectionTitle("Visual Learning"));

                visualPanel = new JPanel(new BorderLayout());
                visualPanel.setBackground(WHITE);
                visualPanel.setBorder(BorderFactory.createLineBorder(SOFT_PINK, 1));
                visualPanel.setPreferredSize(new Dimension(310, 130));
                visualPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 130));
                visualPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

                content.add(visualPanel);
                content.add(Box.createVerticalStrut(12));

                // Lesson Video Section
                content.add(createSectionTitle("Lesson Video"));
                videoPanel = new JPanel(new BorderLayout());
                videoPanel.setBackground(Color.BLACK);
                videoPanel.setPreferredSize(new Dimension(310, 180));
                videoPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 180));
                videoPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

                // Add video screen
                videoPanel.add(mediaPlayerComponent, BorderLayout.CENTER);

                // Video controls at the bottom
                JPanel videoControls = new JPanel(
                                new FlowLayout(FlowLayout.CENTER, 15, 8));
                videoControls.setBackground(Color.BLACK);

                // Play button
                playVideoButton = new JButton("\u25B6 Play");
                styleButton(playVideoButton);
                playVideoButton.setFont(new Font("Segoe UI Symbol", Font.PLAIN, 12));
                playVideoButton.addActionListener(e -> playLessonVideo());

                // Pause button
                pauseVideoButton = new JButton("\u23F8 Pause");
                styleButton(pauseVideoButton);
                pauseVideoButton.setFont(new Font("Segoe UI Symbol", Font.PLAIN, 12));
                pauseVideoButton.addActionListener(e -> mediaPlayerComponent.mediaPlayer().controls().pause());

                // Stop button
                stopVideoButton = new JButton("\u25A0 Stop");
                styleButton(stopVideoButton);
                stopVideoButton.setFont(new Font("Segoe UI Symbol", Font.PLAIN, 12));
                stopVideoButton.addActionListener(e -> mediaPlayerComponent.mediaPlayer().controls().stop());

                // Add buttons
                videoControls.add(playVideoButton);
                videoControls.add(pauseVideoButton);
                videoControls.add(stopVideoButton);

                // Place controls inside video panel
                videoPanel.add(videoControls, BorderLayout.SOUTH);

                content.add(videoPanel);
                content.add(Box.createVerticalStrut(15));

                // Java code
                content.add(createSectionTitle("Java Code Example"));

                codeArea = createTextArea(8);
                codeArea.setFont(new Font("Consolas", Font.PLAIN, 11));
                codeArea.setBackground(Color.decode("#282A36"));
                codeArea.setForeground(Color.decode("#F8F8F2"));

                content.add(createTextPanel(codeArea, 175));
                content.add(Box.createVerticalStrut(12));

                // Expected output
                content.add(createSectionTitle("Expected Output"));

                outputArea = createTextArea(2);
                outputArea.setFont(new Font("Consolas", Font.PLAIN, 11));
                outputArea.setBackground(Color.decode("#F0FFF5"));

                content.add(createTextPanel(outputArea, 65));

                JScrollPane scroll = new JScrollPane(content);
                scroll.setBorder(null);
                scroll.getVerticalScrollBar().setUnitIncrement(15);

                JPanel wrapper = new JPanel(new BorderLayout());
                wrapper.setBackground(BLUSH);
                wrapper.add(scroll, BorderLayout.CENTER);

                return wrapper;
        }

        private JLabel createSectionTitle(String text) {

                JLabel label = new JLabel(text);
                label.setFont(new Font("Arial", Font.BOLD, 16));
                label.setForeground(PINK);
                label.setAlignmentX(Component.LEFT_ALIGNMENT);

                return label;
        }

        private JTextArea createTextArea(int rows) {

                JTextArea area = new JTextArea(rows, 25);
                area.setEditable(false);
                area.setLineWrap(true);
                area.setWrapStyleWord(true);
                area.setMargin(new Insets(10, 10, 10, 10));

                return area;
        }

        private JPanel createTextPanel(JTextArea area, int height) {

                JScrollPane scroll = new JScrollPane(area);
                scroll.setPreferredSize(new Dimension(310, height));
                scroll.setMaximumSize(
                                new Dimension(Integer.MAX_VALUE, height));
                scroll.setAlignmentX(Component.LEFT_ALIGNMENT);

                JPanel panel = new JPanel(new BorderLayout());
                panel.setBackground(WHITE);
                panel.setBorder(
                                BorderFactory.createLineBorder(SOFT_PINK, 1));
                panel.add(scroll, BorderLayout.CENTER);
                panel.setAlignmentX(Component.LEFT_ALIGNMENT);

                return panel;
        }

        // Visual diagram for each lesson
        private void drawLessonVisual(Graphics g, int lesson) {

                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(
                                RenderingHints.KEY_ANTIALIASING,
                                RenderingHints.VALUE_ANTIALIAS_ON);

                int width = visualPanel.getWidth();

                String[] visuals = {
                                "Java Source Code  →  Compiler  →  JVM  →  Output",
                                "Variable Name  →  Data Type  →  Stored Value",
                                "int  |  double  |  char  |  boolean",
                                "Addition (+)  |  Subtraction (-)  |  Multiplication (*)",
                                "Condition  →  TRUE / FALSE  →  Action",
                                "Start  →  Condition  →  Repeat  →  End",
                                "Index 0  →  10     Index 1  →  20     Index 2  →  30",
                                "Method Call  →  Parameters  →  Result",
                                "Class Blueprint  →  Object Instance",
                                "Parent Class  →  Child Class"
                };

                g2.setColor(PINK);
                g2.setFont(new Font("Arial", Font.BOLD, 17));

                FontMetrics fm = g2.getFontMetrics();
                String text = visuals[lesson];

                int x = Math.max(10, (width - fm.stringWidth(text)) / 2);

                g2.drawRoundRect(10, 18, width - 20, 52, 15, 15);
                g2.drawString(text, x, 49);

                g2.dispose();
        }

        private JPanel createNavigation() {

                JPanel navigation = new JPanel(
                                new BorderLayout(15, 10));

                navigation.setBackground(WHITE);
                navigation.setBorder(
                                BorderFactory.createEmptyBorder(8, 12, 8, 12));

                previousButton = new JButton("← Previous");
                nextButton = new JButton("Next →");

                styleButton(previousButton);
                styleButton(nextButton);

                previousButton.addActionListener(e -> {
                        if (currentLesson > 0) {
                                currentLesson--;
                                displayLesson();
                        }
                });

                nextButton.addActionListener(e -> {

                        // Record the current lesson as completed
                        completeCurrentLesson();
                        if (currentLesson < titles.length - 1) {

                                currentLesson++;
                                displayLesson();

                        } else {
                                AppMessage.show(
                                                this,
                                                "Congratulations! You have completed all lessons!",
                                                "Learning Completed");

                                // Stop the video
                                mediaPlayerComponent.mediaPlayer().controls().stop();
                                // Close Learning Module
                                dispose();
                        }
                });

                navigation.add(previousButton, BorderLayout.WEST);
                navigation.add(nextButton, BorderLayout.EAST);

                return navigation;
        }

        private void styleButton(JButton button) {

                button.setBackground(WHITE);
                button.setForeground(PINK);
                button.setFont(new Font("Arial", Font.BOLD, 11));

                button.setFocusPainted(false);
                button.setCursor(new Cursor(Cursor.HAND_CURSOR));
                button.setOpaque(true);
                button.setBorderPainted(true);

                button.setBorder(BorderFactory.createCompoundBorder(
                                BorderFactory.createLineBorder(PINK, 1),
                                BorderFactory.createEmptyBorder(7, 12, 7, 12)));

                // Hover effect
                button.addMouseListener(new MouseAdapter() {
                        @Override
                        public void mouseEntered(MouseEvent e) {
                                button.setBackground(PINK);
                                button.setForeground(WHITE);
                        }

                        @Override
                        public void mouseExited(MouseEvent e) {
                                button.setBackground(WHITE);
                                button.setForeground(PINK);
                        }
                });
        }

        // Display selected lesson
        private void displayLesson() {
                if (mediaPlayerComponent != null) {
                        mediaPlayerComponent.mediaPlayer().controls().stop();
                }

                lessonTitle.setText(
                                "Lesson " + (currentLesson + 1) + ": " +
                                                titles[currentLesson]);

                explanationArea.setText(explanations[currentLesson]);
                codeArea.setText(examples[currentLesson]);
                outputArea.setText(outputs[currentLesson]);

                progressLabel.setText(
                                "Lesson " + (currentLesson + 1) + " of 10");

                progressBar.setValue(currentLesson + 1);
                progressBar.setString(
                                (currentLesson + 1) + " / 10 Lessons");

                previousButton.setEnabled(currentLesson > 0);

                nextButton.setText(
                                currentLesson == titles.length - 1
                                                ? "Finish ✓"
                                                : "Next →");

                updateLessonImage();
        }

        // Load the matching educational illustration for the current lesson.
        private void updateLessonImage() {
                visualPanel.removeAll();

                String imagePath = "resources/images/lesson" + (currentLesson + 1) + ".png";
                ImageIcon originalIcon = new ImageIcon(imagePath);

                if (originalIcon.getIconWidth() > 0) {
                        Image scaledImage = originalIcon.getImage().getScaledInstance(
                                        300, 120, Image.SCALE_SMOOTH);
                        JLabel imageLabel = new JLabel(new ImageIcon(scaledImage));
                        imageLabel.setHorizontalAlignment(SwingConstants.CENTER);
                        visualPanel.add(imageLabel, BorderLayout.CENTER);
                } else {
                        JLabel fallback = new JLabel(
                                        "Image not found: " + imagePath,
                                        SwingConstants.CENTER);
                        fallback.setForeground(DARK);
                        visualPanel.add(fallback, BorderLayout.CENTER);
                }

                visualPanel.revalidate();
                visualPanel.repaint();
        }

        // Play the video for the selected lesson
        private void playLessonVideo() {

                try {
                        // Get the video for the selected lesson
                        File video = new File(videoFiles[currentLesson]);

                        // Check whether the video exists
                        if (!video.exists()) {
                                JOptionPane.showMessageDialog(
                                                this,
                                                "Video not found:\n" + video.getAbsolutePath(),
                                                "Video Error",
                                                JOptionPane.ERROR_MESSAGE);
                                return;
                        }

                        // Stop the previous video
                        mediaPlayerComponent.mediaPlayer().controls().stop();

                        // Play the selected lesson video
                        mediaPlayerComponent.mediaPlayer().media().play(
                                        video.getAbsolutePath());

                        System.out.println(
                                        "Playing Lesson " + (currentLesson + 1) +
                                                        ": " + video.getAbsolutePath());

                } catch (Exception ex) {
                        JOptionPane.showMessageDialog(
                                        this,
                                        "Unable to play video: " + ex.getMessage(),
                                        "Playback Error",
                                        JOptionPane.ERROR_MESSAGE);
                }
        }

        // Run Learning Module independently for testing
        public static void main(String[] args) {

                SwingUtilities.invokeLater(() -> {
                        LearningModule module = new LearningModule();
                        module.setVisible(true);
                });
        }
}