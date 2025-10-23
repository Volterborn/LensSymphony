package fr.univartois.butinfo.lensymphony.synthesizer;

import fr.univartois.butinfo.lensymphony.notes.Note;
import fr.univartois.butinfo.lensymphony.notes.Rest;
import java.util.Random;

/**
 * A NoteSynthesizer strategy for simulating a cymbal sound.
 * This class implements the Singleton pattern.
 * The sound is generated using high-frequency noise with an exponential envelope,
 * as defined in Sprint 5
 * As an atonal instrument, it produces silence when a Rest is provided.
 */
public final class CymbalSynthesizer implements NoteSynthesizer {

    /**
     * The single instance of this class (Singleton pattern).
     */
    private static final CymbalSynthesizer INSTANCE = new CymbalSynthesizer();

    /**
     * The duration of the attack phase in seconds ('a').
     */
    private static final double ATTACK_DURATION = 0.01; // 10ms

    /**
     * The duration of the decay phase in seconds ('d').
     * This controls how long the cymbal rings out.
     */
    private static final double DECAY_DURATION = 1.5; // 1.5 seconds

    /**
     * A shared random number generator for the noise.
     */
    private final Random random = new Random();

    /**
     * Private constructor to prevent instantiation (Singleton pattern).
     */
    private CymbalSynthesizer() {
        // Private constructor
    }

    /**
     * Returns the single instance of the CymbalSynthesizer.
     *
     * @return The singleton instance.
     */
    public static CymbalSynthesizer getInstance() {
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
        // 1. Calculate duration and number of samples
        double durationInSeconds = note.getDuration(tempo) / 1000.0;
        int numSamples = (int) (durationInSeconds * SAMPLE_RATE);
        double[] samples = new double[numSamples];


        if (note.getFrequency() == 0 ) {
            return samples;
        }

        for (int i = 0; i < numSamples; i++) {
            double t = i / (double) SAMPLE_RATE;
            double envelope;
            if (t < ATTACK_DURATION) {
                envelope = t / ATTACK_DURATION;
            } else {
                envelope = Math.exp((ATTACK_DURATION - t) / (DECAY_DURATION/6));
            }
            double noise = (this.random.nextDouble() * 2.0) - 1.0;
            double highFreqTone = Math.sin(4000 * Math.PI * t); // 2000 Hz wave
            samples[i] = volume * envelope * noise * highFreqTone;
        }
        return samples;
    }
}
