package task2.prototype;

public class Main {
    public static void main(String[] args) throws CloneNotSupportedException {
        Resume prototype = new Resume("Nick", "Senior Java dev");
        Resume junior = prototype.clone();
        junior.setName("Paul");
        Resume middle = prototype.clone();
        middle.setName("Ann");

        System.out.println(prototype);
        System.out.println(junior);
        System.out.println(middle);
    }
}
