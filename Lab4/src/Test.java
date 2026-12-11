
public class Test {
    public static void main(String[] args) {
        Circle circle = new Circle(5.5);
        Rectangle rectangle = new Rectangle(4.4, 4.0);
        Triangle triangle = new Triangle(5.0, 4.2);

        System.out.println("===== Circle Tests =====");
        System.out.println("Radius: " + circle.getRadius());
        System.out.printf("Circle Area: %.2f%n", circle.calculateArea());
        System.out.printf("Circle Circumference: %.2f%n", circle.calculateCircumference());

        System.out.println("\n===== Rectangle Tests =====");
        System.out.println("Height: " + rectangle.getHeight());
        System.out.println("Width: " + rectangle.getWidth());
        System.out.printf("Rectangle Area: %.2f%n", rectangle.calculateArea());
        System.out.printf("Rectangle Circumference: %.2f%n", rectangle.calculateCircumference());

        System.out.println("\n===== Triangle Tests =====");
        System.out.println("Height: " + triangle.getHeight());
        System.out.println("Base: " + triangle.getBase());
        System.out.printf("Triangle Area: %.2f%n", triangle.calculateArea());
        System.out.printf("Triangle Circumference: %.2f%n", triangle.calculateCircumference());

        System.out.println("\n===== Testing Setters =====");
        circle.setRadius(6.0);

        rectangle.setHeight(7.2);
        rectangle.setWidth(7.3);

        triangle.setHeight(6.2);
        triangle.setBase(5.0);

        System.out.println("\n===== Testing Getters After Updating Values =====");
        System.out.println("New Circle Radius: " + circle.getRadius());
        System.out.println("New Rectangle Height: " + rectangle.getHeight());
        System.out.println("New Rectangle Width: " + rectangle.getWidth());
        System.out.println("New Triangle Height: " + triangle.getHeight());
        System.out.println("New Triangle Base: " + triangle.getBase());

        System.out.println("\n===== Updated Areas and Circumferences =====");
        System.out.printf("Circle Area: %.2f%n", circle.calculateArea());
        System.out.printf("Circle Circumference: %.2f%n", circle.calculateCircumference());
        System.out.printf("Rectangle Area: %.2f%n", rectangle.calculateArea());
        System.out.printf("Rectangle Circumference: %.2f%n", rectangle.calculateCircumference());
        System.out.printf("Triangle Area: %.2f%n", triangle.calculateArea());
        System.out.printf("Triangle Circumference: %.2f%n", triangle.calculateCircumference());
    }
}