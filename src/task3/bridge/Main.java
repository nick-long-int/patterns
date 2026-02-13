package task3.bridge;

public class Main {
    public static void main(String[] args) {
        Circle circle = new Circle(new BlueColor());
        Circle circle1 = new Circle(new GreenColor());

        Square square = new Square(new RedColor());
        Square square1 = new Square(new GreenColor());

        circle.draw();
        circle1.draw();

        square.draw();
        square1.draw();
    }
}
