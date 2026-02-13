package task3.facade;

public class CarRental implements Rent{
    @Override
    public void book() {
        System.out.println("Car is booked");
    }

    @Override
    public void cancel() {
        System.out.println("Car is cancelled");
    }
}
