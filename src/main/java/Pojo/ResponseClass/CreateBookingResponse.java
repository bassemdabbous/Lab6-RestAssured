package Pojo.ResponseClass;

import Pojo.RequestClass.CreateBookingRequest;

/**
 * POJO class for CreateBooking API response
 * Contains the booking ID and the booking details
 */
public class CreateBookingResponse {
    private int bookingid;
    private CreateBookingRequest booking;

    /**
     * Default constructor for Jackson deserialization
     */
    public CreateBookingResponse() {
    }

    // ...existing code...
    public int getBookingid() {
        return bookingid;
    }

    public void setBookingid(int bookingid) {
        this.bookingid = bookingid;
    }

    public CreateBookingRequest getBooking() {
        return booking;
    }

    public void setBooking(CreateBookingRequest booking) {
        this.booking = booking;
    }
}
