package Pojo.CommonClass;

/**
 * POJO class for booking dates
 * Contains check-in and check-out dates
 */
public class BookingDates {
    private String checkin;
    private String checkout;

    /**
     * Default constructor for Jackson deserialization
     */
    public BookingDates() {
    }

    // ...existing code...
    public String getCheckin() {
        return checkin;
    }

    public void setCheckin(String checkin) {
        this.checkin = checkin;
    }

    public String getCheckout() {
        return checkout;
    }

    public void setCheckout(String checkout) {
        this.checkout = checkout;
    }
}
