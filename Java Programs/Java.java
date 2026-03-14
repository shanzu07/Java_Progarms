class Pen{
    String color;
    String type;  //Ballpoint or Gel

    public void write(){
        System.out.println("Writing Something");
    }

}

public class Java{
    public static void main(String args[]) {
        Pen pen1 = new Pen();
        pen1.color = "Blue";
        pen1.type = "Gel";
        
        pen1.write();
    }

}