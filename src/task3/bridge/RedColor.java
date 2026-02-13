package task3.bridge;

public class RedColor implements Color{
    @Override
    public void apply(Shape shape) {
        System.out.println("Red " + shape.getName());
    }
}
