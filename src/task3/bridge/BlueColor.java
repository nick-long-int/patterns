package task3.bridge;

public class BlueColor implements Color{
    @Override
    public void apply(Shape shape) {
        System.out.println("Blue " + shape.getName());
    }
}
