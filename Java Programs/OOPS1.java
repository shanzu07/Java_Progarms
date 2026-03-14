// Blueprint/template for creating a Pen object
class Pen {

    // These are attributes (properties) of a Pen
    String color;  // Stores the color of the pen (e.g., "Blue", "Black")
    String type;   // Stores the type of pen (e.g., "Ballpoint" or "Gel")

    // This is a method (action) - defines what a pen can do
    public void write() {
        System.out.println("Writing Something");  // Prints a message to the screen
    }

    // This method prints the color of whichever pen calls it
    public void printcolor() {
        System.out.println(this.color);  // 'this' refers to the current pen object
    }
}

public class OOPS1 {

    // main() is the starting point of the program - Java runs this first
    public static void main(String args[]) {

        // Creating the first Pen object called pen1 (like making a real pen from the blueprint)
        Pen pen1 = new Pen();
        pen1.color = "Blue";      // Setting pen1's color to Blue
        pen1.type  = "Gel";       // Setting pen1's type to Gel

        // Creating a second Pen object called pen2 (a separate, independent pen)
        Pen pen2 = new Pen();
        pen2.color = "Black";     // Setting pen2's color to Black
        pen2.type  = "BallPoint"; // Setting pen2's type to BallPoint

        pen1.printcolor();  // Calls printcolor() on pen1 → prints "Blue"
        pen2.printcolor();  // Calls printcolor() on pen2 → prints "Black"
    }
}