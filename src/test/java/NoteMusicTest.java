import fr.univartois.butinfo.lensymphony.notes.NoteMusic;
import fr.univartois.butinfo.lensymphony.notes.NotePitch;
import fr.univartois.butinfo.lensymphony.notes.NoteValue;
import fr.univartois.butinfo.lensymphony.notes.PitchClass;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class NoteMusicTest {


    /**
     * Test method for getFrequency()
     */
    @Test
    public void testGetFrequency() {
        NotePitch pitch = NotePitch.of(PitchClass.A, 4); // A4
        NoteValue value = NoteValue.QUARTER; // Quarter note
        NoteMusic note = new NoteMusic(pitch, value);
        assertEquals(440.0, note.getFrequency(), 0.01);
    }


    /**
     * Test method for getDuration
     */
    @Test
    public void testGetDuration() {
        NotePitch pitch = NotePitch.of(PitchClass.C, 4); // C4
        NoteValue value = NoteValue.HALF; // Half note
        NoteMusic note = new NoteMusic(pitch, value);
        int tempo = 120; // 120 BPM
        assertEquals(1000, note.getDuration(tempo)); // Half note at 120 BPM is 1000 ms
    }

    /**
     * Test method for getPitch()
     */
    @Test
    public void testGetPitch() {
        NotePitch pitch = NotePitch.of(PitchClass.E, 5); // E5
        NoteValue value = NoteValue.WHOLE; // Whole note
        NoteMusic note = new NoteMusic(pitch, value);
        assertEquals(pitch, note.getPitch());
    }

    /**
     * Test method for getValue()
     */
    @Test
    public void testGetValue() {
        NotePitch pitch = NotePitch.of(PitchClass.G, 3); // G3
        NoteValue value = NoteValue.EIGHTH; // Eighth note
        NoteMusic note = new NoteMusic(pitch, value);
        assertEquals(value, note.getValue());
    }

}
