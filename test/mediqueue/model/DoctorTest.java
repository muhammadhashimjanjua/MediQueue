package mediqueue.model;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * JUnit 4 tests for Doctor.
 */
public class DoctorTest {

    @Test
    public void testDoctorGettersAndToString() {
        Doctor doctor = new Doctor(1, "Dr. Hamza Malik", "Cardiology", "Room 101", true);

        assertEquals(1, doctor.getId());
        assertEquals("Dr. Hamza Malik", doctor.getName());
        assertEquals("Cardiology", doctor.getSpecialization());
        assertEquals("Room 101", doctor.getRoomNo());
        assertTrue(doctor.isAvailable());
        assertEquals("Dr. Hamza Malik (Cardiology - Room 101)", doctor.toString());
    }
}
