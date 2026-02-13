package task3.facade;

public class Main {
    public static void main(String[] args) {
        TravelFacade facade = new TravelFacade(
                new FlightBooking(),
                new HotelBooking(),
                new CarRental()
        );
        facade.planTrip();
        facade.cancelTrip();
    }
}
