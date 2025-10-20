package fr.univartois.butinfo.lensymphony.notes;

/**
 * The Rest class represents a silence in the music.
 * It implements the {@link Note} interface, providing a duration but no frequency.
 * This fulfills the requirement to represent silences.
 *
 * @author Romain Wallon
 *
 * @version 0.1.0
 */
public class Rest implements Note {

    /**
     * The rhythmic value of the rest (e.g., quarter, eighth).
     * This will be used to calculate the duration.
     */
    private final NoteValue value;

    /**
     * Creates a new Rest.
     *
     * @param value The rhythmic value (duration) of the rest.
     */
    public Rest(NoteValue value) {
        this.value = value;
    }

    /**
     * Gives the frequency of this note.
     * For a rest, the frequency is always 0.0, which results in silence.
     *
     * @return 0.0
     */
    @Override
    public double getFrequency() {
        return 0.0;
    }

    /**
     * Gives the duration of this rest in milliseconds, given a tempo in beats per
     * minute (BPM).
     * This delegates the calculation to the NoteValue enum.
     *
     * @param tempo The tempo in beats per minute (BPM).
     *
     * @return The duration of this rest, in milliseconds.
     * @see NoteValue#duration(int)
     */
    @Override
    public int getDuration(int tempo) {
        return value.duration(tempo);
    }

    /**
     * Gives the value of this rest.
     *
     * @return The {@link NoteValue} of this rest.
     */
    public NoteValue getValue() {
        return value;
    }

}