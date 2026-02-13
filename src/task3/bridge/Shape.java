package task3.bridge;

public abstract class Shape {
    private final String name;
    private final Color color;

    public Shape(Color color, String name) {
        this.color = color;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void draw(){
        color.apply(this);
    }
}
