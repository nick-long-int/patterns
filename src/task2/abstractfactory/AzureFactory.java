package task2.abstractfactory;

public class AzureFactory extends CloudFactory {
    @Override
    protected ComputeInstance createCompute() {
        return new AzureCompute();
    }

    @Override
    protected BlobStorage createBlobStorage() {
        return new AzureBlobStorage();
    }
}
