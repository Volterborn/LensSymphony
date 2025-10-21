package fr.univartois.butinfo.lensymphony.notes;

public class Fermata implements Note{

    /**
     * The note being decorated by this Fermata.
     */

    private final Note decoratedNote;

    /**
     * The fixed multiplier applied to the note's duration.
     * For simplicity, the duration is doubled.
     * You can adjust this value to change the length of the hold.
     */

    private static final double DURATION_MULTIPLIER = 2.0;


    public Fermata(Note decoratedNote) {
        this.decoratedNote = decoratedNote;
    }

    /**
     * Returns the frequency of the decorated note.
     * The fermata does not change the pitch.
     *
     * @return The frequency of the note in Hertz (Hz).
     */

    @Override
    public double getFrequency() {
        return decoratedNote.getFrequency();
    }

    /**
     * Returns the duration of the note extended with a fermata.
     * The duration is multiplied by the fixed DURATION_MULTIPLIER.
     *
     * @param tempo The tempo in beats per minute (BPM).
     * @return The extended duration of the note in milliseconds.
     */

    @Override
    public int getDuration(int tempo) {
        return (int) (decoratedNote.getDuration(tempo) * DURATION_MULTIPLIER);
    }
}
