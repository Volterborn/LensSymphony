package fr.univartois.butinfo.lensymphony.notes;

public class NoteMusic implements Note {

    /**
     * The pitch of this musical note, defining its frequency.
     */

    private final NotePitch pitch;
    /**
     * The rhytmic value of this musical note, defining its duration.
     */

    private final NoteValue value;

    /**
     * Creates a constructor for a musical note with the given pitch and value.
     * @param pitch : The pitch of the note
     * @param value : The rhythmic value of the note
     */

    public NoteMusic(NotePitch pitch, NoteValue value) {
        this.pitch = pitch;
        this.value = value;
    }




    /**
     * Returns the frequency of this musical note in Hertz (Hz).
     *
     * @return The frequency of the note in Hertz (Hz).
     */

    @Override
    public double getFrequency() {
        return pitch.frequency();
    }


    /**
     * Returns the duration of this musical note in milliseconds, given a tempo in
     * beats per minute (BPM).
     *
     * @param tempo The tempo in beats per minute (BPM).
     *
     * @return The duration of the note in milliseconds.
     */

    @Override
    public int getDuration(int tempo) {
        return value.duration(tempo);
    }

    /**
     * Returns the pitch of this musical note.
     *
     * @return The pitch of this musical note.
     */

    public NotePitch getPitch(){
        return pitch;
    }


    /**
     * Returns the rhythmic value of this musical note.
     *
     * @return The rhythmic value of this musical note.
     */

    public NoteValue getValue(){
        return value;
    }


}
