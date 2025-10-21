import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import fr.univartois.butinfo.lensymphony.notes.*;

public class NoteDotedTest {

    /**
     * Test method for getDuration() in NoteDoted class.
     */
    @Test
    public void testGetDuration() {
        NotePitch pitch = NotePitch.of(PitchClass.C, 4); // C4
        NoteValue value = NoteValue.QUARTER;
        NoteMusic baseNote = new NoteMusic(pitch, value);
        Note dottedNote = new NoteDoted(baseNote);
        int tempo = 120;

        int baseDuration = baseNote.getDuration(tempo);
        int expectedDottedDuration = (int) (baseDuration * 1.5);

        assertEquals(expectedDottedDuration, dottedNote.getDuration(tempo));
    }

    /**
     * Test method for getFrequency() in NoteDoted class.
     */
    @Test
    public void testGetFrequency() {
        NotePitch pitch = NotePitch.of(PitchClass.A, 4); // A4
        NoteValue value = NoteValue.HALF; // Half note
        NoteMusic baseNote = new NoteMusic(pitch, value);
        Note dottedNote = new NoteDoted(baseNote);

        assertEquals(baseNote.getFrequency(), dottedNote.getFrequency(), 0.01);
    }
}
