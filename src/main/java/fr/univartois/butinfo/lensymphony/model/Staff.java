package fr.univartois.butinfo.lensymphony.model;

import java.util.Iterator;
import java.util.List;
import fr.univartois.butinfo.lensymphony.notes.Note;

/**
 * The Staff class represents a musical staff, which is a sequence of notes
 * played by a specific instrument.
 * It is iterable, allowing to traverse the notes it contains.
 *
 * @author Gauthier De Massary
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
     * @param notes The list of notes.
     * @param instrument The instrument.
     */
    public Staff(List<Note> notes, Instrument instrument) {
        this.notes = notes;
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
     * Returns an iterator over the notes of this staff.
     *
     * @return An iterator.
     */
    @Override
    public Iterator<Note> iterator() {
        return notes.iterator();
    }
}