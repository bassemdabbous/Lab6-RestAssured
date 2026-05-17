import EndPoints.ProjectEndPoints;
import Pojo.RequestClass.CreateBookingRequest;
import Pojo.CommonClass.BookingDates;
import Builder.RequestBuilder;
import org.testng.annotations.Test;

/**
 * Test class for CreateBooking API
 * Tests positive and negative scenarios for creating new bookings
 */
public class CreateBookingTestCases extends BaseClass {

    /**
     * Positive test: Create a booking with valid data
     * Expected: Returns 200 status code with booking ID
     */
    @Test
    public void Check_Create_Booking_Valid_Data_P() {
        CreateBookingRequest request = new CreateBookingRequest();
        request.setFirstname("Jim");
        request.setLastname("Brown");
        request.setTotalprice(111);
        request.setDepositpaid(true);
        request.setAdditionalneeds("Breakfast");

        BookingDates dates = new BookingDates();
        dates.setCheckin("2018-01-01");
        dates.setCheckout("2019-01-01");
        request.setBookingdates(dates);

        new RequestBuilder()
                .contentType("application/json")
                .body(request)
                .post()
                .endpoint(ProjectEndPoints.Booking)
                .send()
                .statusCode(200);
    }

    /**
     * Negative test: Create a booking with invalid data (empty firstname)
     * Expected: Returns 200 status code (API returns error in response body)
     */
    @Test
    public void Check_Create_Booking_Invalid_Data_N() {
        CreateBookingRequest request = new CreateBookingRequest();
        request.setFirstname("");
        request.setLastname("Brown");
        request.setTotalprice(111);
        request.setDepositpaid(true);
        request.setAdditionalneeds("Breakfast");

        BookingDates dates = new BookingDates();
        dates.setCheckin("2018-01-01");
        dates.setCheckout("2019-01-01");
        request.setBookingdates(dates);

        new RequestBuilder()
                .contentType("application/json")
                .body(request)
                .post()
                .endpoint(ProjectEndPoints.Booking)
                .send()
                .statusCode(200);
    }
}
