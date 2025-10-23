package fr.univartois.butinfo.lensymphony.synthesizer;

import java.util.Arrays;

// Removed imports for Piece and Staff
import fr.univartois.butinfo.lensymphony.notes.Note;

/**
 * The SimpleMusicSynthesizer allows to synthesize a SINGLE sequence of notes
 * (like one staff) into an audio stream.
 * (Modified for Sprint 3 to handle only one voice).
 *
 * @author Romain Wallon
 * @version 0.1.2
 */
public final class SimpleMusicSynthesizer implements MusicSynthesizer {

    /**
     * The default volume level for the notes.
     */
    private static final double DEFAULT_VOLUME = 1.0;

    /**
     * The tempo for this specific voice.
     */
    private final int tempo;

    /**
     * The sequence of notes for this specific voice (e.g., a Staff).
     */
    private final Iterable<Note> notes;

    /**
     * The NoteSynthesizer (e.g., PureSoundGenerator) to use for this voice.
     */
    private final NoteSynthesizer synthesizer;

    /**
     * The synthesized audio samples as a double array.
     */
    private double[] samples;

    /**
     * Creates a new MusicSynthesizer for a single voice/staff.
     *
     * @param tempo The tempo in beats per minute (BPM).
     * @param notes The sequence of notes to synthesize.
     * @param synthesizer The NoteSynthesizer to use for this voice's instrument.
     */
    public SimpleMusicSynthesizer(int tempo, Iterable<Note> notes, NoteSynthesizer synthesizer) {
        this.tempo = tempo;
        this.notes = notes;
        this.synthesizer = synthesizer;
        this.samples = new double[0];
    }

    /**
     * Generates the audio samples for this single voice.
     * It iterates over the notes and uses the provided NoteSynthesizer.
     */
    @Override
    public void synthesize() {
        // Iterate over each note in this voice's sequence
        for (Note note : notes) {

            // Synthesize the sound for this note
            double[] noteSamples = synthesizer.synthesize(note, tempo, DEFAULT_VOLUME);

            // Append the note's samples to this voice's audio stream
            int previousLength = samples.length;
            samples = Arrays.copyOf(samples, samples.length + noteSamples.length);
            System.arraycopy(noteSamples, 0, samples, previousLength, noteSamples.length);
        }
    }

    /*
     * (non-Javadoc)
     *
     * @see fr.univartois.butinfo.lensymphony.synthesizer.IMusicSynthesizer#getSamples()
     */
    @Override
    public double[] getSamples() {
        return samples;
    }

}