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

    // Method - prints the student's information
    public void printinfo() {
        System.out.println(this.name);  // Prints name of THIS student
        System.out.println(this.age);   // Prints age of THIS student
    }

    // ✅ PARAMETERIZED CONSTRUCTOR
    // This runs when object is created WITH values passed inside ()
    // 'name' and 'age' here are the values coming FROM main()
    Student(String name, int age) {
        this.name = name;  // Assigns the passed 'name' value → to THIS student's name
        this.age  = age;   // Assigns the passed 'age' value  → to THIS student's age
    }
}

// Main class - program starts running from here
public class OOPS4 {

    // main() method - Java runs this first
    public static void main(String args[]) {

        // Creating Student object s1 using PARAMETERIZED constructor
        // "Aman" → goes to 'name' parameter
        // 24     → goes to 'age' parameter
        // No need to set name and age separately like before!
        Student s1 = new Student("Aman", 24);

        s1.printinfo();  // Calls printinfo() → prints "Aman" and "24"
    }
}