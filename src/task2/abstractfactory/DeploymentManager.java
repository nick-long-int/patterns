package task2.abstractfactory;

public class DeploymentManager {
    private final ComputeInstance instance;
    private final BlobStorage storage;

    public DeploymentManager(CloudFactory factory) {
        instance = factory.createCompute();
        storage = factory.createBlobStorage();

        instance.start();
        storage.save("test-save");
    }
}
