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

    @Test
    void testCreateDottedNote() {
        var pitch = fr.univartois.butinfo.lensymphony.notes.NotePitch.of(fr.univartois.butinfo.lensymphony.notes.PitchClass.C, 4);
        var base = factory.createNote(pitch, fr.univartois.butinfo.lensymphony.notes.NoteValue.QUARTER);
        var dotted = factory.createDottedNote(base);
        assertNotNull(dotted);
        assertTrue(dotted instanceof fr.univartois.butinfo.lensymphony.notes.NoteDoted);
    }

    @Test
    void testCreateTiedNotes() {
        var p1 = fr.univartois.butinfo.lensymphony.notes.NotePitch.of(fr.univartois.butinfo.lensymphony.notes.PitchClass.E, 4);
        var n1 = factory.createNote(p1, fr.univartois.butinfo.lensymphony.notes.NoteValue.QUARTER);
        var p2 = fr.univartois.butinfo.lensymphony.notes.NotePitch.of(fr.univartois.butinfo.lensymphony.notes.PitchClass.F, 4);
        var n2 = factory.createNote(p2, fr.univartois.butinfo.lensymphony.notes.NoteValue.QUARTER);
        var tied = factory.createTiedNotes(java.util.Arrays.asList(n1, n2));
        assertNotNull(tied);
        assertTrue(tied instanceof fr.univartois.butinfo.lensymphony.notes.TiedNotes);
    }


}
