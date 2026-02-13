package task2.abstractfactory;

public class AwsCompute implements ComputeInstance{
    @Override
    public void start() {
        System.out.println("AWS start");
    }
}
