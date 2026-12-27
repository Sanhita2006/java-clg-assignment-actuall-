
class Box {
    private double length, breadth, height;

    // No-argument constructor
    Box() {
        length = breadth = height = 0;
    }

    // Single-argument constructor
    Box(double side) {
        length = breadth = height = side;
    }

    // Three-argument constructor
    Box(double l, double b, double h) {
        length = l;
        breadth = b;
        height = h;
    }

    // Copy constructor
    Box(Box obj) {
        length = obj.length;
        breadth = obj.breadth;
        height = obj.height;
    }

    void display() {
        System.out.println("Length: " + length);
        System.out.println("Breadth: " + breadth);
        System.out.println("Height: " + height);
        System.out.println();
    }

    public static void main(String[] args) {
        Box b1 = new Box();
        Box b2 = new Box(5);
        Box b3 = new Box(5, 4, 3);
        Box b4 = new Box(b3);

        System.out.println("No-argument Constructor:");
        b1.display();

        System.out.println("Single-argument Constructor:");
        b2.display();

        System.out.println("Three-argument Constructor:");
        b3.display();

        System.out.println("Copy Constructor:");
        b4.display();
    }
}
