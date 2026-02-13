package task2.abstractfactory;

public abstract class CloudFactory {
    protected abstract ComputeInstance createCompute();
    protected abstract BlobStorage createBlobStorage();
}
