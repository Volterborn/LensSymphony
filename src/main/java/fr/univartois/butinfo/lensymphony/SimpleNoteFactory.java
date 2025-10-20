package fr.univartois.butinfo.lensymphony;

import fr.univartois.butinfo.lensymphony.notes.*;

import java.util.List;

public class SimpleNoteFactory implements AbstractNoteFactory {

    /**
     * The unique private instance of the factory.
     */
    private static final SimpleNoteFactory instance = new SimpleNoteFactory();

    /**
     * Private constructor to prevent direct instantiation
     * from outside (new SimpleNoteFactory()).
     */
    public SimpleNoteFactory() {
        super();
    }

    /**
     * Public static method to retrieve the single instance of the factory.
     * @return The unique instance of SimpleNoteFactory.
     */
    public static SimpleNoteFactory getInstance() {
        return instance;
    }

    /**
     * Creates a music note instance.
     * Calls the constructor of the NoteMusic class.
     */
    @Override
    public Note createNote(NotePitch pitch, NoteValue value) {
        return new NoteMusic(pitch, value);
    }

    /**
     * Creates a rest (silence) instance.
     * Calls the constructor of the Rest class.
     */
    @Override
    public Note createRest(NoteValue value) {
        return new Rest(value);
    }

    public Note createDottedNote(Note note, int dots) {
        return null;
    }

    public Note createTiedNote(Note... notes) {
        return null;
    }

    @Override
    public Note createDottedNote(Note note) {
        return null;
    }

    @Override
    public Note createFermataOn(Note note) {
        return null;
    }

    @Override
    public Note createTiedNotes(List<Note> notes) {
        return null;
    }
}
