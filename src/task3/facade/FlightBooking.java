package task3.facade;

public class FlightBooking implements Rent{
    @Override
    public void book() {
        System.out.println("Flight is booked");
    }

    @Override
    public void cancel() {
        System.out.println("Flight is canceled");
    }
}
