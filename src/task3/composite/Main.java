package task3.composite;

public class Main {
    public static void main(String[] args) {
        Menu main = new Menu("Main");
        Menu file = new Menu("File");
        Menu edit = new Menu("Edit");

        MenuItem newFile = new MenuItem("New");
        MenuItem openFile = new MenuItem("Open");
        MenuItem exitFile = new MenuItem("Exit");

        MenuItem copy = new MenuItem("Copy");
        MenuItem paste = new MenuItem("Paste");

        file.addChildren(newFile);
        file.addChildren(openFile);
        file.addChildren(exitFile);

        edit.addChildren(copy);
        edit.addChildren(paste);

        main.addChildren(file);
        main.addChildren(edit);
        main.print("");

    }
}
