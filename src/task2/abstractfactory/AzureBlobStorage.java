package task2.abstractfactory;

public class AzureBlobStorage implements BlobStorage{
    @Override
    public void save(String name) {
        System.out.println("Azure save blob storage, name: " + name);
    }
}
