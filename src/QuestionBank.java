// Programming Language Learning App - Quiz Module (TMF 2954 Project)
// Creator: Member 2 (Noami Anak Zainie, 100135)
// Tester : Member 3 (Vivian Ostavia, 101298)

import java.util.ArrayList;
import java.util.List;

/**
 * All quiz questions (programming language: Java).
 * To change the language, only the questions in this file need to be replaced.
 * 22 questions: 10 multiple choice, 6 true/false, 6 fill in the blank.
 */
public class QuestionBank {

    public static List<Question> getQuestions() {
        List<Question> q = new ArrayList<>();

        // ---------- Multiple choice (10) ----------
        q.add(new MultipleChoiceQuestion("Which keyword is used to create a new object?",
                new String[] {"new", "create", "make", "object"}, 0,
                "The new keyword creates an object, e.g. Car c = new Car();"));
        q.add(new MultipleChoiceQuestion("Which method is the starting point of a Java program?",
                new String[] {"start()", "main()", "run()", "init()"}, 1,
                "Execution begins in public static void main(String[] args)."));
        q.add(new MultipleChoiceQuestion("Which data type stores whole numbers?",
                new String[] {"String", "boolean", "int", "double"}, 2,
                "int stores whole numbers; double stores decimals."));
        q.add(new MultipleChoiceQuestion("Which operator checks if two values are equal?",
                new String[] {"=", "==", ":=", "=>"}, 1,
                "= assigns a value, == compares two values."));
        q.add(new MultipleChoiceQuestion("Which keyword makes a class inherit from another class?",
                new String[] {"implements", "inherits", "extends", "super"}, 2,
                "class Dog extends Animal makes Dog a child of Animal."));
        q.add(new MultipleChoiceQuestion("Which loop always runs its body at least once?",
                new String[] {"for", "while", "for-each", "do-while"}, 3,
                "do-while checks its condition after running the body."));
        q.add(new MultipleChoiceQuestion("What is the index of the first element of an array?",
                new String[] {"0", "1", "-1", "It depends on the array"}, 0,
                "Java arrays are indexed from 0 to length - 1."));
        q.add(new MultipleChoiceQuestion("Which exception is thrown when an array index is out of range?",
                new String[] {"NullPointerException", "ArithmeticException",
                        "ArrayIndexOutOfBoundsException", "NumberFormatException"}, 2,
                "Using an index below 0 or at/above length throws ArrayIndexOutOfBoundsException."));
        q.add(new MultipleChoiceQuestion("Which package contains the Scanner class?",
                new String[] {"java.lang", "java.util", "java.io", "javax.swing"}, 1,
                "Scanner is in java.util, so use import java.util.Scanner;"));
        q.add(new MultipleChoiceQuestion("Which access modifier allows access only inside the same class?",
                new String[] {"public", "protected", "static", "private"}, 3,
                "private members can only be used inside their own class."));

        // ---------- True / False (6) ----------
        q.add(new TrueFalseQuestion("A Java class can extend more than one class.", false,
                "Java supports single inheritance only. Use interfaces for the same effect."));
        q.add(new TrueFalseQuestion("String objects are immutable (they cannot be changed after creation).", true,
                "Methods such as toUpperCase() return a new String."));
        q.add(new TrueFalseQuestion("An abstract class can be instantiated with the new keyword.", false,
                "Abstract classes cannot be instantiated; only their subclasses can."));
        q.add(new TrueFalseQuestion("A method declared final cannot be overridden in a subclass.", true,
                "final on a method stops child classes from overriding it."));
        q.add(new TrueFalseQuestion("The size of a Java array can change after it is created.", false,
                "Array size is fixed. Use an ArrayList for a list that grows."));
        q.add(new TrueFalseQuestion("For Strings, == always compares the characters inside them.", false,
                "== compares references. Use equals() to compare the characters."));

        // ---------- Fill in the blank (6) ----------
        q.add(new FillInBlankQuestion("To print a line of text: System.out.______(\"Hello\");",
                "println", "println prints the text and moves to a new line."));
        q.add(new FillInBlankQuestion("A method that returns nothing has the return type ______.",
                "void", "void means the method returns no value."));
        q.add(new FillInBlankQuestion("A child constructor calls its parent constructor using the ______ keyword.",
                "super", "super(...) must be the first line of the child constructor."));
        q.add(new FillInBlankQuestion("Java source code is compiled with the ______ command.",
                "javac", "javac compiles .java files into .class files."));
        q.add(new FillInBlankQuestion("A class ______ an interface to provide the interface's methods.",
                "implements", "A class uses implements for interfaces and extends for classes."));
        q.add(new FillInBlankQuestion("The loop for (String s : names) is called a ______ loop.",
                "for-each|foreach|for each|enhanced for",
                "The for-each loop goes through every element of an array or list."));

        return q;
    }
}
