// Blueprint for creating a Pen object
class Pen {

    // Attributes (properties) of a Pen
    String color;  // Stores the color of the pen
    String type;   // Stores the type - Ballpoint or Gel

    // Method - action that a pen can do (write)
    public void write() {
        System.out.println("Writing Something");  // Prints this message when called
    }

    // Method - prints the color of the pen that calls this method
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
        System.out.println(this.name);  // Prints name of THIS student object
        System.out.println(this.age);   // Prints age of THIS student object
    }
}

// Main class - program starts running from here
public class OOPS2 {

    // main() method - Java runs this first
    public static void main(String args[]) {

        // Creating a new Student object called s1
        // (like filling out a student form for one student)
        Student s1 = new Student();

        s1.name = "Shradha";  // Setting the name of s1 to "Shradha"
        s1.age  = 24;         // Setting the age of s1 to 24

        s1.printinfo();  // Calling printinfo() → prints "Shradha" and "24"
    }
}