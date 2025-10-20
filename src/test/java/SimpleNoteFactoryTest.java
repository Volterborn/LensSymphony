import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import fr.univartois.butinfo.lensymphony.SimpleNoteFactory;

class SimpleNoteFactoryTest{
    SimpleNoteFactory factory;

    @BeforeEach
    void setUp() {
        factory = SimpleNoteFactory.getInstance();
    }

    @Test
    void testCreateRest() {
        var rest = factory.createRest(fr.univartois.butinfo.lensymphony.notes.NoteValue.QUARTER);
        assertNotNull(rest);
        assertTrue(rest instanceof fr.univartois.butinfo.lensymphony.notes.Rest);
    }

    @Test
    void testCreateNote() {
        var pitch = fr.univartois.butinfo.lensymphony.notes.NotePitch.of(fr.univartois.butinfo.lensymphony.notes.PitchClass.C, 4);
        var note = factory.createNote(pitch, fr.univartois.butinfo.lensymphony.notes.NoteValue.WHOLE);
        assertNotNull(note);
        assertTrue(note instanceof fr.univartois.butinfo.lensymphony.notes.NoteMusic);
        var music = (fr.univartois.butinfo.lensymphony.notes.NoteMusic) note;
        assertEquals(pitch, music.getPitch());
        assertEquals(fr.univartois.butinfo.lensymphony.notes.NoteValue.WHOLE, music.getValue());
    }

}
