package task2.abstractfactory;

public class AwsBlobStorage implements BlobStorage{
    @Override
    public void save(String name) {
        System.out.println("Save AWS blob storage, name: " + name);
    }
}
