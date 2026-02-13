package task3.facade;

public class TravelFacade {

    private final FlightBooking flight;
    private final HotelBooking hotel;
    private final CarRental car;

    public TravelFacade(FlightBooking flight, HotelBooking hotel, CarRental car) {
        this.flight = flight;
        this.hotel = hotel;
        this.car = car;
    }

    void planTrip(){
        flight.book();
        hotel.book();
        car.book();
    }
    void cancelTrip(){
        flight.cancel();
        hotel.cancel();
        car.cancel();
    }

}
