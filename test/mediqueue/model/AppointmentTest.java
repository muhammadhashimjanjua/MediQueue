package mediqueue.model;

import java.sql.Timestamp;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * JUnit 4 tests for Appointment.
 */
public class AppointmentTest {

    @Test
    public void testAppointmentGettersAndToString() {
        Timestamp now = new Timestamp(System.currentTimeMillis());
        Appointment appt = new Appointment(
                10, "Ali Khan", 1, "Dr. Hamza Malik",
                "2026-12-20", "10:00 AM", "SCHEDULED", "BOOKED", now);

        assertEquals(10, appt.getId());
        assertEquals("Ali Khan", appt.getPatientName());
        assertEquals("Dr. Hamza Malik", appt.getDoctorName());
        assertEquals("10:00 AM", appt.getTimeSlot());
        assertEquals("BOOKED", appt.getStatus());
        assertEquals("#10 - Ali Khan with Dr. Hamza Malik (2026-12-20 10:00 AM)", appt.toString());
    }
}
