
public class Main {
    public static void main(String[] args) {

        MovablePoint point = new MovablePoint(5, 10, 2, 3);

        point.moveUp();
        point.moveDown();
        point.moveLeft();
        point.moveRight();

        point.display();
    }
}