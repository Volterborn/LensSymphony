package fr.univartois.butinfo.lensymphony.synthesizer;

import java.util.Arrays;

import fr.univartois.butinfo.lensymphony.model.Piece;
import fr.univartois.butinfo.lensymphony.model.Staff;
import fr.univartois.butinfo.lensymphony.notes.Note;

/**
 * The SimpleMusicSynthesizer allows to synthesize a sequence of notes into an audio
 * stream.
 * The audio stream can be played or saved to a WAV file.
 *
 * @author Romain Wallon
 *
 * @version 0.1.1
 */
public final class SimpleMusicSynthesizer implements MusicSynthesizer {

    /**
     * The default volume level for the notes.
     */
    private static final double DEFAULT_VOLUME = 0.5;

    /**
     * The complete musical piece to be synthesized.
     */
    private final Piece piece;

    /**
     * The synthesized audio samples as a double array.
     */
    private double[] samples;

    /**
     * Creates a new MusicSynthesizer.
     *
     * @param piece The complete musical piece to synthesize.
     */
    public SimpleMusicSynthesizer(Piece piece) {
        this.piece = piece;
        this.samples = new double[0];
    }

    /**
     * Generates the audio samples for the entire piece.
     * It iterates over each Staff, gets its specific Instrument and
     * NoteSynthesizer, and synthesizes the notes for that staff.
     */
    @Override
    public void synthesize() {
        int tempo = (int) piece.getTempo();

        // Iterate over each staff in the piece
        for (Staff staff : piece) {

            // Get the specific synthesizer for this staff's instrument
            NoteSynthesizer synthesizer = staff.getInstrument().getSynthesizer();

            // Iterate over each note in the current staff
            for (Note note : staff) {

                // Synthesize the sound for this note
                double[] noteSamples = synthesizer.synthesize(note, tempo, DEFAULT_VOLUME);

                // Append the note's samples to the global audio stream
                int previousLength = samples.length;
                samples = Arrays.copyOf(samples, samples.length + noteSamples.length);
                System.arraycopy(noteSamples, 0, samples, previousLength, noteSamples.length);
            }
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