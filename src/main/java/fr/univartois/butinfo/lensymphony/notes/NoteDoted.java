package fr.univartois.butinfo.lensymphony.notes;

/**
 * A NoteDoted represents a musical note that has been modified to be dotted,
 * which increases its duration by 50%.
 */
public class NoteDoted implements Note {

    private final Note decoratedNote;

    /**
     * Creates a NoteDoted that decorates the given note.
     * @param decoratedNote : The note to be decorated as dotted.
     */
    public NoteDoted(Note decoratedNote) {
        this.decoratedNote = decoratedNote;
    }

    /**
     * Returns the frequency of the decorated note.
     * @return : The frequency of the decorated note in Hertz (Hz).
     */
    @Override
    public double getFrequency() {
        return decoratedNote.getFrequency();
    }

    /**
     * Returns the duration of the dotted note in milliseconds, given a tempo in
     * beats per minute (BPM). The duration is increased by 50% compared to the
     * original note.
     * @param tempo : The tempo in beats per minute (BPM).
     * @return : The duration of the dotted note in milliseconds.
     */
    @Override
    public int getDuration(int tempo) {
        return (int) (decoratedNote.getDuration(tempo) * 1.5);
    }
}
