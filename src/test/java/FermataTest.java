import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import fr.univartois.butinfo.lensymphony.notes.*;

import java.lang.reflect.Field;

public class FermataTest {

    /**
     * Utility method to retrieve the value of the DURATION_MULTIPLIER constant
     * via reflection (to avoid duplicating the value in the tests).
     */
    private double getDurationMultiplier() {
        try {
            Field field = Fermata.class.getDeclaredField("DURATION_MULTIPLIER");
            field.setAccessible(true);
            return field.getDouble(null);
        } catch (Exception e) {
            fail("Unable to access DURATION_MULTIPLIER: " + e.getMessage());
            return 0.0; // Will never be reached if the test fails
        }
    }

    /**
     * Test that the duration of a note with a fermata is correctly multiplied
     * by the defined constant.
     */
    @Test
    public void testGetDuration() {
        double multiplier = getDurationMultiplier();
        NotePitch pitch = NotePitch.of(PitchClass.C, 4);
        NoteValue value = NoteValue.QUARTER;
        NoteMusic baseNote = new NoteMusic(pitch, value);
        Note fermataNote = new Fermata(baseNote);
        int tempo = 120;

        int baseDuration = baseNote.getDuration(tempo);
        int expectedFermataDuration = (int) (baseDuration * multiplier);

        assertEquals(expectedFermataDuration, fermataNote.getDuration(tempo),
                "The duration of a note with Fermata should be multiplied by " + multiplier);
    }

    /**
     * Test that the frequency remains the same for the decorated note.
     */
    @Test
    public void testGetFrequency() {
        NotePitch pitch = NotePitch.of(PitchClass.A, 4);
        NoteValue value = NoteValue.HALF;
        NoteMusic baseNote = new NoteMusic(pitch, value);
        Note fermataNote = new Fermata(baseNote);

        assertEquals(baseNote.getFrequency(), fermataNote.getFrequency(), 0.0001,
                "The frequency should not be altered by Fermata.");
    }

    /**
     * Test combination: apply Fermata on a dotted note.
     * Ensures that decorators can be stacked and work together.
     */
    @Test
    public void testCombinedDecorators() {
        double multiplier = getDurationMultiplier();
        NotePitch pitch = NotePitch.of(PitchClass.F, 4);
        NoteValue value = NoteValue.EIGHTH;
        Note baseNote = new NoteMusic(pitch, value);
        Note dotted = new NoteDoted(baseNote);
        Note fermataOnDotted = new Fermata(dotted);
        int tempo = 100;

        int baseDuration = baseNote.getDuration(tempo);
        int expectedDuration = (int) (baseDuration * 1.5 * multiplier);

        assertEquals(expectedDuration, fermataOnDotted.getDuration(tempo),
                "The duration of a dotted note with Fermata should be 1.5 × " + multiplier);
    }

    /**
     * Test with a different tempo to ensure the behavior is consistent
     * regardless of the tempo.
     */
    @Test
    public void testDifferentTempo() {
        double multiplier = getDurationMultiplier();
        NotePitch pitch = NotePitch.of(PitchClass.G, 3);
        NoteValue value = NoteValue.HALF;
        Note baseNote = new NoteMusic(pitch, value);
        Note fermata = new Fermata(baseNote);
        int tempo = 60;

        int baseDuration = baseNote.getDuration(tempo);
        int expectedDuration = (int) (baseDuration * multiplier);

        assertEquals(expectedDuration, fermata.getDuration(tempo),
                "The duration multiplier should remain constant regardless of the tempo.");
    }
}
