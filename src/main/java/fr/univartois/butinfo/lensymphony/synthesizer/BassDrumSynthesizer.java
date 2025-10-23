package fr.univartois.butinfo.lensymphony.synthesizer;

import fr.univartois.butinfo.lensymphony.notes.Note;
import fr.univartois.butinfo.lensymphony.notes.Rest;

/**
 * A NoteSynthesizer strategy for simulating a bass drum sound.
 *
 * This class implements the Singleton pattern.
 * The sound is a sine wave with a downward-sweeping frequency and exponential decay,
 * as defined in Sprint 5[cite: 279, 280, 289].
 *
 * As an atonal instrument, it produces silence when a Rest is provided.
 *
 * @author [Ton Nom / Nom du Groupe]
 * @version 0.5.0
 */
public final class BassDrumSynthesizer implements NoteSynthesizer {

    /**
     * The single instance of this class (Singleton pattern).
     */
    private static final BassDrumSynthesizer INSTANCE = new BassDrumSynthesizer();

    /**
     * The starting frequency of the sweep (f_start).
     */
    private static final double START_FREQ = 60.0; // 60 Hz

    /**
     * The ending frequency of the sweep (f_end).
     */
    private static final double END_FREQ = 40.0; // 40 Hz

    /**
     * Private constructor to prevent instantiation (Singleton pattern).
     */
    private BassDrumSynthesizer() {
        // Private constructor
    }

    /**
     * Returns the single instance of the BassDrumSynthesizer.
     *
     * @return The singleton instance.
     */
    public static BassDrumSynthesizer getInstance() {
        return INSTANCE;
    }

    /**
     * Synthesizes the sound for a given note.
     * If the note is a Rest, this method returns an array of silence.
     *
     * @param note The note to synthesize.
     * @param tempo The tempo in beats per minute (BPM).
     * @param volume The volume level (0.0 to 1.0).
     * @return An array of audio samples representing the synthesized note.
     */
    @Override
    public double[] synthesize(Note note, int tempo, double volume) {
        double durationInSeconds = note.getDuration(tempo) / 1000.0;
        int numSamples = (int) (durationInSeconds * SAMPLE_RATE);
        double[] samples = new double[numSamples];
        if (note instanceof Rest) {
            return samples;
        }
        for (int i = 0; i < numSamples; i++) {
            double t = i / (double) SAMPLE_RATE;
            double freqt = START_FREQ + (t * (END_FREQ - START_FREQ) / durationInSeconds);
            double envelope = Math.exp(-5 * t);
            samples[i] = volume * envelope * Math.sin(2 * Math.PI * freqt * t);
        }
        return samples;
    }
}