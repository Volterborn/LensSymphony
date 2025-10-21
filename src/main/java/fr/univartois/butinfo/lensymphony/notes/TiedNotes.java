package fr.univartois.butinfo.lensymphony.notes;

import java.util.List;

public class TiedNotes implements Note {

    /**
     * The list of notes that make up the tie.
     */
    private final List<Note> notes;

    /**
     * Creates a new composite of tied notes.
     *
     * @param notes The list of notes to tie.
     */
    public TiedNotes(List<Note> notes) {
        if (notes == null || notes.isEmpty()) {
            throw new IllegalArgumentException("The list of tied notes cannot be empty.");
        }
        this.notes = notes;
    }

    /**
     * Gets the frequency of the first note in the tie.
     *
     * @return The frequency of the first note.
     */
    @Override
    public double getFrequency() {
        // The pitch is that of the first note in the series.
        return notes.get(0).getFrequency();
    }

    /**
     * Gets the total duration of the tied notes.
     * The duration is the sum of the durations of all notes in the composite.
     *
     * @param tempo The tempo in beats per minute (BPM).
     *
     * @return The total duration in milliseconds.
     */
    @Override
    public int getDuration(int tempo) {
        // Adds the durations of the notes it contains
        int totalDuration = 0;
        for (Note note : notes) {
            totalDuration += note.getDuration(tempo);
        }
        return totalDuration;
    }

    /**
     * Gets the list of notes composing the tie.
     *
     * @return The list of notes.
     */
    public List<Note> getNotes() {
        return List.copyOf(notes);
    }
}