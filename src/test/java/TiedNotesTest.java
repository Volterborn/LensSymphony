import fr.univartois.butinfo.lensymphony.notes.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


/**
 * Unit test class for the {@link TiedNotes} composite.
 * Verifies the specified behaviors:
 * 1. The frequency is that of the first note.
 * 2. The duration is the sum of the durations of all notes.
 * 3. Construction fails if the list is empty or null.
 */
class TiedNotesTest {

    /**
     * The reference tempo for duration calculations.
     * 120 BPM = 1 beat (quarter note) per 500ms.
     */
    private final int tempo = 120;

    private Note note1; // Quarter note
    private Note note2; // Eighth note
    private Note rest;  // Quarter rest

    /**
     * Initializes the test notes before each test.
     */
    @BeforeEach
    void setUp() {
        // Create an A4 note (440Hz) as a Quarter note
        NotePitch pitchA4 = NotePitch.of(PitchClass.A, 4);
        NoteValue quarter = NoteValue.QUARTER;
        note1 = new NoteMusic(pitchA4, quarter); // Duration @ 120bpm = 500ms

        // Create a B4 note as an Eighth note
        NotePitch pitchB4 = NotePitch.of(PitchClass.B, 4);
        NoteValue eighth = NoteValue.EIGHTH;
        note2 = new NoteMusic(pitchB4, eighth); // Duration @ 120bpm = 250ms

        // Create a quarter rest
        rest = new Rest(quarter); // Duration @ 120bpm = 500ms
    }

    @Test
    @DisplayName("The frequency of a tie is the frequency of the first note")
    void testTiedNotesFrequencyIsFirstNote() {
        // Arrange: Create a tie of note1 and note2
        List<Note> notes = List.of(note1, note2);
        TiedNotes tied = new TiedNotes(notes);

        // Act & Assert
        // The frequency must be that of note1 (A4), not note2 (B4)
        assertEquals(note1.getFrequency(), tied.getFrequency());
        assertNotEquals(note2.getFrequency(), tied.getFrequency());
    }

    @Test
    @DisplayName("Get Notes from TiedNotes returns the original list")
    void testGetNotesReturnsOriginalList() {
        // Arrange: Create a tie of note1 and note2
        List<Note> notes = List.of(note1, note2);
        TiedNotes tied = new TiedNotes(notes);

        // Act: Retrieve the notes from the composite
        List<Note> retrievedNotes = tied.getNotes();

        // Assert: The retrieved list matches the original
        assertEquals(notes, retrievedNotes);
    }

    @Test
    @DisplayName("The duration of a tie is the sum of the notes' durations")
    void testTiedNotesDurationIsSum() {
        // Arrange: Create a tie of note1 (500ms) and note2 (250ms)
        List<Note> notes = List.of(note1, note2);
        TiedNotes tied = new TiedNotes(notes);

        // Calculate the expected duration
        int expectedDuration = note1.getDuration(tempo) + note2.getDuration(tempo); // 500 + 250 = 750

        // Act: Get the duration calculated by the composite
        int actualDuration = tied.getDuration(tempo);

        // Assert
        assertEquals(expectedDuration, actualDuration);
        assertEquals(750, actualDuration);
    }

    @Test
    @DisplayName("A tie with a single note has the duration and frequency of that note")
    void testTiedNotesWithSingleNote() {
        // Arrange: Create a tie with a single note
        List<Note> notes = List.of(note1);
        TiedNotes tied = new TiedNotes(notes);

        // Act & Assert
        assertEquals(note1.getFrequency(), tied.getFrequency());
        assertEquals(note1.getDuration(tempo), tied.getDuration(tempo));
        assertEquals(500, tied.getDuration(tempo));
    }

    @Test
    @DisplayName("A tie can contain a rest (duration is added)")
    void testTiedNotesWithRest() {
        // Arrange: Create a tie of note1 (500ms) and a rest (500ms)
        List<Note> notes = List.of(note1, rest);
        TiedNotes tied = new TiedNotes(notes);

        int expectedDuration = note1.getDuration(tempo) + rest.getDuration(tempo); // 500 + 500 = 1000

        // Act & Assert
        // The frequency is that of the first note (note1)
        assertEquals(note1.getFrequency(), tied.getFrequency());
        // The duration is the sum
        assertEquals(expectedDuration, tied.getDuration(tempo));
        assertEquals(1000, tied.getDuration(tempo));
    }

    @Test
    @DisplayName("Constructor throws an exception if the list is empty")
    void testConstructorWithEmptyList() {
        // Arrange: Create an empty list
        List<Note> emptyList = Collections.emptyList();

        // Act & Assert: Check that an exception is thrown
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new TiedNotes(emptyList);
        });

        assertEquals("The list of tied notes cannot be empty.", exception.getMessage());
    }

    @Test
    @DisplayName("Constructor throws an exception if the list is null")
    void testConstructorWithNullList() {
        // Act & Assert: Check that an exception is thrown
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new TiedNotes(null);
        });

        assertEquals("The list of tied notes cannot be empty.", exception.getMessage());
    }
}