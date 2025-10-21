import fr.univartois.butinfo.lensymphony.model.Instrument;
import fr.univartois.butinfo.lensymphony.model.Staff;
import fr.univartois.butinfo.lensymphony.notes.Note;
import fr.univartois.butinfo.lensymphony.notes.NoteMusic;
import fr.univartois.butinfo.lensymphony.notes.NotePitch;
import fr.univartois.butinfo.lensymphony.notes.NoteValue;
import fr.univartois.butinfo.lensymphony.notes.PitchClass;
import fr.univartois.butinfo.lensymphony.notes.Rest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test class for the {@link Staff} class.
 * Verifies the constructor, getters, and the Iterable<Note> implementation.
 */
class StaffTest {

    private Note note1;
    private Note note2;
    private Note rest;
    private List<Note> noteList;
    private final Instrument instrument = Instrument.PIANO;

    @BeforeEach
    void setUp() {
        note1 = new NoteMusic(NotePitch.of(PitchClass.C, 4), NoteValue.QUARTER);
        note2 = new NoteMusic(NotePitch.of(PitchClass.E, 4), NoteValue.QUARTER);
        rest = new Rest(NoteValue.HALF);

        noteList = List.of(note1, note2, rest);
    }

    @Test
    @DisplayName("Test constructor and getInstrument getter")
    void testStaffConstructorAndGetter() {
        // Arrange
        Staff staff = new Staff(noteList, instrument);

        // Act
        Instrument actualInstrument = staff.getInstrument();

        // Assert
        assertSame(instrument, actualInstrument);
    }

    @Test
    @DisplayName("Test the iterator provides all notes in order")
    void testStaffIterator() {
        // Arrange
        Staff staff = new Staff(noteList, instrument);
        List<Note> iteratedNotes = new ArrayList<>();

        // Act
        // Use the Iterable interface (for-each loop)
        for (Note note : staff) {
            iteratedNotes.add(note);
        }

        // Assert
        assertEquals(noteList.size(), iteratedNotes.size());
        // Check that the iterated list is identical to the original list
        assertEquals(noteList, iteratedNotes);
    }

    @Test
    @DisplayName("Test the iterator with an empty staff")
    void testEmptyStaffIterator() {
        // Arrange
        Staff emptyStaff = new Staff(Collections.emptyList(), instrument);

        // Act
        Iterator<Note> iterator = emptyStaff.iterator();

        // Assert
        // The iterator should not have a next element
        assertFalse(iterator.hasNext());
    }

    @Test
    @DisplayName("Test that the iterator() method is not null")
    void testIteratorIsNotNull() {
        Staff staff = new Staff(noteList, instrument);
        assertNotNull(staff.iterator());
    }
}