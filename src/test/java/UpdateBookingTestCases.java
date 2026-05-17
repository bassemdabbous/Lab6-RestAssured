import EndPoints.ProjectEndPoints;
import Pojo.RequestClass.UpdateBookingRequest;
import Pojo.CommonClass.BookingDates;
import Pojo.ResponseClass.UpdateBookingResponse;
import Builder.RequestBuilder;
import org.testng.annotations.Test;

/**
 * Test class for UpdateBooking API
 * Tests positive and negative scenarios for updating existing bookings
 */
public class UpdateBookingTestCases extends BaseClass {

    /**
     * Positive test: Update a booking with valid data and authentication
     * Expected: Returns 200 status code with updated booking details
     */
    @Test
    public void Check_Update_Booking_Valid_Data_P() {
        // Build update booking request
        UpdateBookingRequest request = new UpdateBookingRequest();
        request.setFirstname("James");
        request.setLastname("Brown");
        request.setTotalprice(111);
        request.setDepositpaid(true);
        request.setAdditionalneeds("Breakfast");

        BookingDates dates = new BookingDates();
        dates.setCheckin("2018-01-01");
        dates.setCheckout("2019-01-01");
        request.setBookingdates(dates);

        // Execute update request with authentication
        UpdateBookingResponse response = new RequestBuilder()
                .contentType("application/json")
                .accept("application/json")
                .authorization("Basic YWRtaW46cGFzc3dvcmQxMjM=")
                .body(request)
                .put()
                .endpoint(ProjectEndPoints.Booking + "/1")
                .send()
                .statusCode(200)
                .extractAs(UpdateBookingResponse.class);

        // Verify response
        assert response.getFirstname().equals("James") : "Firstname should be updated to James";
    }

    /**
     * Negative test: Update a booking without authentication
     * Expected: Returns 403 Forbidden status code
     */
    @Test
    public void Check_Update_Booking_Invalid_Data_N() {
        UpdateBookingRequest request = new UpdateBookingRequest();
        request.setFirstname("James");
        request.setLastname("Brown");
        request.setTotalprice(111);
        request.setDepositpaid(true);
        request.setAdditionalneeds("Breakfast");

        BookingDates dates = new BookingDates();
        dates.setCheckin("2018-01-01");
        dates.setCheckout("2019-01-01");
        request.setBookingdates(dates);

        // Execute update request without authentication
        new RequestBuilder()
                .contentType("application/json")
                .accept("application/json")
                .body(request)
                .put()
                .endpoint(ProjectEndPoints.Booking + "/1")
                .send()
                .statusCode(403);
    }
}
