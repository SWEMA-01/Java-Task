
public class Main {
    public static void main(String[] args) {
        Circle circleOne = new Circle(7.2);
        Rectangle rectangleOne = new Rectangle(3.4, 4.2);
        Triangle triangleOne = new Triangle(5.4, 4.4);

        System.out.println("===== Circle =====");
        System.out.println("Radius: " + circleOne.getRadius());
        System.out.printf("Area: %.2f%n", circleOne.calculateArea());
        System.out.printf("Circumference: %.2f%n", circleOne.calculateCircumference());

        System.out.println("\n===== Rectangle =====");
        System.out.println("Height: " + rectangleOne.getHeight());
        System.out.println("Width: " + rectangleOne.getWidth());
        System.out.printf("Area: %.2f%n", rectangleOne.calculateArea());
        System.out.printf("Circumference: %.2f%n", rectangleOne.calculateCircumference());

        System.out.println("\n===== Triangle =====");
        System.out.println("Height: " + triangleOne.getHeight());
        System.out.println("Base: " + triangleOne.getBase());
        System.out.printf("Area: %.2f%n", triangleOne.calculateArea());
        System.out.printf("Circumference: %.2f%n", triangleOne.calculateCircumference());
    }
}