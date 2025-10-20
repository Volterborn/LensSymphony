import fr.univartois.butinfo.lensymphony.notes.NoteValue;
import fr.univartois.butinfo.lensymphony.notes.Rest;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Test class for the {@link Rest} class.
 * This class verifies that a Rest correctly implements the Note interface,
 * always providing a frequency of 0.0 and the correct duration.
 *
 * @author [Your Name]
 *
 * @version 0.1.0
 */
class RestTest {

    /**
     * Tests that the {@link Rest#getFrequency()} method always returns 0.0,
     * regardless of the rest's duration.
     */
    @Test
    @DisplayName("Test getFrequency() should always return 0.0")
    void testRestFrequencyIsAlwaysZero() {
        // Arrange
        Rest quarterRest = new Rest(NoteValue.QUARTER);
        Rest halfRest = new Rest(NoteValue.HALF);

        // Act & Assert
        // A rest must always have a frequency of 0.0 to produce silence.
        assertEquals(0.0, quarterRest.getFrequency(), "Frequency of a quarter rest should be 0.0");
        assertEquals(0.0, halfRest.getFrequency(), "Frequency of a half rest should be 0.0");
    }

    /**
     * Tests that the {@link Rest#getDuration(int)} method calculates the correct
     * duration for a standard tempo (60 BPM).
     *
     * Based on the formula: wholeNoteDuration = 60000 * 4 / tempo
     * At 60 BPM: wholeNoteDuration = 60000 * 4 / 60 = 4000 ms.
     */
    @Test
    @DisplayName("Test getDuration() calculates correct duration at 60 BPM")
    void testRestDurationAt60BPM() {
        // Arrange
        // At 60 BPM, a whole note is 4000ms.
        Rest quarterRest = new Rest(NoteValue.QUARTER); // 4000 * 0.25 = 1000 ms
        Rest halfRest = new Rest(NoteValue.HALF);       // 4000 * 0.5  = 2000 ms

        // Act
        int quarterDuration = quarterRest.getDuration(60);
        int halfDuration = halfRest.getDuration(60);

        // Assert
        assertEquals(1000, quarterDuration, "A quarter rest at 60 BPM should be 1000ms");
        assertEquals(2000, halfDuration, "A half rest at 60 BPM should be 2000ms");
    }

    /**
     * Tests that the {@link Rest#getDuration(int)} method calculates the correct
     * duration for a faster tempo (120 BPM).
     *
     * Based on the formula: wholeNoteDuration = 60000 * 4 / tempo
     * At 120 BPM: wholeNoteDuration = 60000 * 4 / 120 = 2000 ms.
     */
    @Test
    @DisplayName("Test getDuration() calculates correct duration at 120 BPM")
    void testRestDurationAt120BPM() {
        // Arrange
        // At 120 BPM, a whole note is 2000ms.
        Rest quarterRest = new Rest(NoteValue.QUARTER); // 2000 * 0.25  = 500 ms
        Rest eighthRest = new Rest(NoteValue.EIGHTH);   // 2000 * 0.125 = 250 ms

        // Act
        int quarterDuration = quarterRest.getDuration(120);
        int eighthDuration = eighthRest.getDuration(120);

        // Assert
        assertEquals(500, quarterDuration, "A quarter rest at 120 BPM should be 500ms");
        assertEquals(250, eighthDuration, "An eighth rest at 120 BPM should be 250ms");
    }

    /**
     * Tests that the {@link Rest#getValue()} method correctly returns the
     * {@link NoteValue} that was provided in the constructor.
     */
    @Test
    @DisplayName("Test getValue() returns the correct NoteValue")
    void testGetValue() {
        // Arrange
        NoteValue expectedValue = NoteValue.SIXTEENTH;
        Rest rest = new Rest(expectedValue);

        // Act
        NoteValue actualValue = rest.getValue();

        // Assert
        assertEquals(expectedValue, actualValue, "The getValue() method should return the NoteValue set in the constructor");
    }

}