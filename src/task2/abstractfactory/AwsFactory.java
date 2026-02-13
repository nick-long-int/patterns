package task2.abstractfactory;

public class AwsFactory extends CloudFactory {
    @Override
    protected ComputeInstance createCompute() {
        return new AwsCompute();
    }

    @Override
    protected BlobStorage createBlobStorage() {
        return new AwsBlobStorage();
    }
}
