package task3.bridge;

public class GreenColor implements Color{
    @Override
    public void apply(Shape shape) {
        System.out.println("Green " + shape.getName());
    }
}
