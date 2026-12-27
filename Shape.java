
class Shape {

    // Circle area
    void area(double radius) {
        System.out.println("Area of Circle: " +
                           (Math.PI * radius * radius));
    }

    // Rectangle area
    void area(double length, double breadth) {
        System.out.println("Area of Rectangle: " +
                           (length * breadth));
    }

    // Triangle area
    void area(double base, double height, int type) {
        System.out.println("Area of Triangle: " +
                           (0.5 * base * height));
    }

    public static void main(String[] args) {
        Shape s = new Shape();

        s.area(5);
        s.area(10, 5);
        s.area(8, 6, 1);
    }
}
