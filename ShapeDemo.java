
import java.util.Scanner;

class Point {
    double x, y;

    Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    double distance(Point p) {
        double dx = x - p.x;
        double dy = y - p.y;

        return Math.sqrt(dx * dx + dy * dy);
    }
}

abstract class Shape {
    abstract double area();
}

class Circle extends Shape {
    Point center, circumference;

    Circle(Point c, Point p) {
        center = c;
        circumference = p;
    }

    double area() {
        double r = center.distance(circumference);
        return Math.PI * r * r;
    }
}

class Rectangle extends Shape {
    Point p1, p2;

    Rectangle(Point p1, Point p2) {
        this.p1 = p1;
        this.p2 = p2;
    }

    double area() {
        double length = Math.abs(p2.x - p1.x);
        double breadth = Math.abs(p2.y - p1.y);

        return length * breadth;
    }
}

class Triangle extends Shape {
    Point p1, p2, p3;

    Triangle(Point p1, Point p2, Point p3) {
        this.p1 = p1;
        this.p2 = p2;
        this.p3 = p3;
    }

    double area() {
        double a = p1.distance(p2);
        double b = p2.distance(p3);
        double c = p3.distance(p1);

        double s = (a + b + c) / 2;

        return Math.sqrt(s * (s-a) * (s-b) * (s-c));
    }
}

public class ShapeDemo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Circle Center:");
        Point c = new Point(sc.nextDouble(), sc.nextDouble());

        System.out.println("Enter Point on Circumference:");
        Point cp = new Point(sc.nextDouble(), sc.nextDouble());

        System.out.println("Enter Rectangle First Corner:");
        Point r1 = new Point(sc.nextDouble(), sc.nextDouble());

        System.out.println("Enter Rectangle Opposite Corner:");
        Point r2 = new Point(sc.nextDouble(), sc.nextDouble());

        System.out.println("Enter Triangle Three Points:");
        Point t1 = new Point(sc.nextDouble(), sc.nextDouble());
        Point t2 = new Point(sc.nextDouble(), sc.nextDouble());
        Point t3 = new Point(sc.nextDouble(), sc.nextDouble());

        // Dynamic Method Dispatch
        Shape s;

        s = new Circle(c, cp);
        System.out.println("Circle Area: " + s.area());

        s = new Rectangle(r1, r2);
        System.out.println("Rectangle Area: " + s.area());

        s = new Triangle(t1, t2, t3);
        System.out.println("Triangle Area: " + s.area());

        sc.close();
    }
}
