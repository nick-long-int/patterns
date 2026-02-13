package task3.composite;

import java.util.ArrayList;
import java.util.List;

public class Menu implements MenuComponent {
    private final String name;
    private final List<MenuComponent> childrens = new ArrayList<>();

    public Menu(String name) {
        this.name = name;
    }

    public void addChildren(MenuComponent children){
        childrens.add(children);
    }

    @Override
    public void print(String indent) {
        System.out.println(indent + name);
        int total = 0;
        for (MenuComponent c : childrens) {
            total++;
            c.print(indent + "  ");
        }
        System.out.println(indent + "Total components: " + total);
    }
}
