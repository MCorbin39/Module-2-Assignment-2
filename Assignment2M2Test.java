import java.util.Scanner;

public class TestTriangle {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Prompt for triangle sides
        System.out.print("Enter side1: ");
        double s1 = input.nextDouble();

        System.out.print("Enter side2: ");
        double s2 = input.nextDouble();

        System.out.print("Enter side3: ");
        double s3 = input.nextDouble();

        // Prompt for color
        System.out.print("Enter color: ");
        String color = input.next();

        // Prompt for filled
        System.out.print("Is the triangle filled (true/false)? ");
        boolean filled = input.nextBoolean();

        // Create triangle object
        Triangle triangle = new Triangle(s1, s2, s3);
        triangle.setColor(color);
        triangle.setFilled(filled);

        // Display properties
        System.out.println("\nTriangle Details:");
        System.out.println(triangle.toString());
        System.out.println("Area: " + triangle.getArea());
        System.out.println("Perimeter: " + triangle.getPerimeter());
        System.out.println("Color: " + triangle.getColor());
        System.out.println("Filled: " + triangle.isFilled());

        input.close();
    }
}