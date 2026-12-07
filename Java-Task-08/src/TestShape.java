public class TestShape {
    public static void main(String[] args) {

        Shape shape = new Shape();

        System.out.println("Color: " + shape.getColor());
        System.out.println("Filled: " + shape.isFilled());

        shape.setColor("Red");
        shape.setFilled(false);

        System.out.println("New Color: " + shape.getColor());
        System.out.println("New Filled: " + shape.isFilled());

        System.out.println(shape.toString());
    }
}