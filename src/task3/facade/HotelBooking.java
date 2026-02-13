package task3.facade;

public class HotelBooking implements Rent{
    @Override
    public void book() {
        System.out.println("Hotel is booked");
    }

    @Override
    public void cancel() {
        System.out.println("Hotel is cancelled");
    }
}
