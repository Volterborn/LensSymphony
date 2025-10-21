package fr.univartois.butinfo.lensymphony.model;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import fr.univartois.butinfo.lensymphony.notes.Note;

/**
 * The Staff class represents a musical staff, which is a sequence of notes
 * played by a specific instrument.
 * It is iterable, allowing to traverse the notes it contains.
 *
 * @author Damien Chirez
 * @version 0.1.0
 */
public class Staff implements Iterable<Note> {

    /**
     * The list of notes on this staff.
     */
    private final List<Note> notes;

    /**
     * The instrument that plays the notes on this staff.
     */
    private final Instrument instrument;

    /**
     * Creates a new Staff.
     *
     * @param instrument The instrument.
     */
    public Staff(Instrument instrument) {
        if (instrument == null) {
            throw new NullPointerException("Instrument cannot be null");
        }
        this.notes = new ArrayList<>();
        this.instrument = instrument;
    }

    /**
     * Returns the instrument for this staff.
     *
     * @return The instrument.
     */
    public Instrument getInstrument() {
        return instrument;
    }

    /**
     * Adds a note to this staff.
     *
     * @param note The note to add.
     * @throws NullPointerException if the note is null.
     */
    public void addNote(Note note) {
        if (note == null) {
            throw new NullPointerException("Note cannot be null");
        }
        notes.add(note);
    }

    /**
     * Returns an iterator over the notes of this staff.
     *
     * @return An iterator.
     */
    @Override
    public Iterator<Note> iterator() {
        return notes.iterator();
    }
}