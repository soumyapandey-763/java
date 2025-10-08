class Pen {
    String color;
    String type; // ballpen, gel

    // Constructor to initialize pen properties
    Pen(String color, String type) {
        this.color = color;
        this.type = type;
    }

    public void write() {
        System.out.println("Writing with a " + color + " " + type + " pen.");
    }
}

public class OOPS {
    public static void main(String[] args) {
        Pen pen1 = new Pen("Blue", "Gel");
        pen1.write();
    }
}