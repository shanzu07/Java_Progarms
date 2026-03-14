// Blueprint for creating a Pen object
class Pen {

    // Attributes (properties) of a Pen
    String color;  // Stores the color of the pen
    String type;   // Stores the type - Ballpoint or Gel

    // Method - action that a pen can do
    public void write() {
        System.out.println("Writing Something");  // Prints this message when called
    }

    // Method - prints the color of the pen
    public void printcolor() {
        System.out.println(this.color);  // 'this.color' means color of THIS pen object
    }
}

// Blueprint for creating a Student object
class Student {

    // Attributes (properties) of a Student
    String name;  // Stores the name of the student
    int age;      // Stores the age of the student

    // ✅ NON-PARAMETERIZED CONSTRUCTOR (No inputs needed)
    // This runs AUTOMATICALLY every time a Student object is created
    // Even if you don't write this, Java creates an empty one by default behind the scenes
    Student() {
        System.out.println("Constructor called");  // This line runs as soon as 'new Student()' is written
    }

    // ✅ PARAMETERIZED CONSTRUCTOR (Takes inputs)
    // This runs when you create a Student object AND pass name & age values
    // Example: new Student("Shradha", 24)
    Student(String name, int age) {
        this.name = name;  // 'this.name' = Student's name, 'name' = value passed in
        this.age  = age;   // 'this.age'  = Student's age,  'age'  = value passed in
    }

    // Method - prints the student's information
    public void printinfo() {
        System.out.println(this.name);  // Prints name of THIS student
        System.out.println(this.age);   // Prints age of THIS student
    }
}

// Main class - program starts running from here
public class OOPS3 {

    // main() method - Java runs this first
    public static void main(String args[]) {

        // Creates a Student object using NON-PARAMETERIZED constructor
        // → This will trigger "Constructor called" to print automatically
        Student s1 = new Student();

        s1.name = "Shradha";  // Manually setting name after object is created
        s1.age  = 24;         // Manually setting age after object is created

        s1.printinfo();  // Calls printinfo() → prints "Shradha" and "24"
    }
}