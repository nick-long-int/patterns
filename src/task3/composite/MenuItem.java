package task3.composite;

public class MenuItem implements MenuComponent {
    private String name;

    public MenuItem(String name) {
        this.name = name;
    }

    @Override
    public void print(String indent) {
        System.out.println(indent + name);
    }
}
