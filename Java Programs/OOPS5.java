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

    // ✅ COPY CONSTRUCTOR
    // Instead of passing name & age directly, we pass an entire Student object
    // It then COPIES all the values from that object into the new object
    Student(Student s2) {
        this.name = s2.name;  // Copy name from s2 → into this new student's name
        this.age  = s2.age;   // Copy age  from s2 → into this new student's age
    }

    // ✅ NON-PARAMETERIZED CONSTRUCTOR (Empty constructor)
    // Allows creating a Student object with no values
    // We use this to create s1 first, then set values manually
    Student() {
        // Empty - no code needed here
    }
}

// Main class - program starts running from here
public class OOPS5 {

    // main() method - Java runs this first
    public static void main(String args[]) {

        // Step 1 - Create an empty Student object s1 using empty constructor
        Student s1 = new Student();
        s1.name = "Aman";  // Manually setting name
        s1.age  = 24;      // Manually setting age

        // Step 2 - Create s2 by COPYING all values from s1
        // Copy Constructor is called here - s1 is passed as argument
        Student s2 = new Student(s1);  // s2 is now an exact copy of s1

        // Printing both to prove they have same values
        System.out.println("S1 info:");
        s1.printinfo();  // prints "Aman" and "24"

        System.out.println("S2 info (copied from S1):");
        s2.printinfo();  // also prints "Aman" and "24"
    }
}