class Pen{
    String color;
    String type;  //Ballpoint or Gel

    public void write(){
        System.out.println("Writing Something");
    }

    public void printcolor(){
        System.out.println(this.color);
    }

}

class Student{
    String name;
    int age;

    public void printinfo(){
        System.out.println(this.name);
        System.out.println(this.age);
    }

    // Student(){   // Non-Parametarized Constructor.
    //     System.out.println("Constructor called");   Runs even if this constructor isn't made "BY DEFAULT"
    // }

    // Student(String name, int age){   // Parametarized Constructor.
    //     this.name = name;
    //     this.age = age;
    // }

    Student(Student s2){
        this.name = s2.name;
        this.age = s2.age;

    }

    Student(){
        
    }




}

// public class OOPS{
//     public static void main(String args[]) {
//         Pen pen1 = new Pen();
//         pen1.color = "Blue";    
//         pen1.type = "Gel";
        
//         Pen pen2 = new Pen();
//         pen2.color = "Black";
//         pen2.type = "BallPoint";
        

//         pen1.printcolor();
//         pen2.printcolor();
//     }

// }

// public class OOPS{
//     public static void main(String args[]){
//         Student s1 = new Student("Aman", 24);
//         // s1.name= "Aman";
//         // s1.age = 24;

//         s1.printinfo();
        
//     }
// }


public class OOPS{
    public static void main(String args[]){
        Student s1 = new Student();
        s1.name= "Aman";
        s1.age = 24;

        Student s2 = new Student(s1);

        s2.printinfo();
        
    }
}