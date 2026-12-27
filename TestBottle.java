
import java.util.Scanner;

class Bottle {
    double length, width, height;
    String shape, material, colour;

    Bottle(double length, double width, double height,
           String shape, String material, String colour) {
        this.length = length;
        this.width = width;
        this.height = height;
        this.shape = shape;
        this.material = material;
        this.colour = colour;
    }

    double calculateCapacity() {
        // Capacity in cubic centimetres
        if (shape.equalsIgnoreCase("cylinder")) {
            double radius = width / 2;
            return Math.PI * radius * radius * height;
        }
        return length * width * height;
    }

    String weightCategory() {
        double volume = calculateCapacity();
        double density;

        if (material.equalsIgnoreCase("plastic"))
            density = 0.95;
        else if (material.equalsIgnoreCase("glass"))
            density = 2.5;
        else if (material.equalsIgnoreCase("steel"))
            density = 8.0;
        else
            density = 1.0;

        double weight = volume * density / 1000;

        if (weight < 0.5)
            return "Light";
        else if (weight < 2)
            return "Medium";
        else
            return "Heavy";
    }

    void display() {
        System.out.println("\n--- Bottle Details ---");
        System.out.println("Length: " + length);
        System.out.println("Width: " + width);
        System.out.println("Height: " + height);
        System.out.println("Shape: " + shape);
        System.out.println("Material: " + material);
        System.out.println("Colour: " + colour);
        System.out.printf("Capacity: %.2f ml%n", calculateCapacity());
        System.out.println("Weight Category: " + weightCategory());
    }
}

public class TestBottle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter length: ");
        double l = sc.nextDouble();

        System.out.print("Enter width/diameter: ");
        double w = sc.nextDouble();

        System.out.print("Enter height: ");
        double h = sc.nextDouble();

        sc.nextLine();

        System.out.print("Enter shape (cylinder/box): ");
        String shape = sc.nextLine();

        System.out.print("Enter material (plastic/glass/steel): ");
        String material = sc.nextLine();

        System.out.print("Enter colour: ");
        String colour = sc.nextLine();

        Bottle b = new Bottle(l, w, h, shape, material, colour);
        b.display();

        sc.close();
    }
}
