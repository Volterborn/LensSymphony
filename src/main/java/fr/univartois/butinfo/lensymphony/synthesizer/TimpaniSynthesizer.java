package fr.univartois.butinfo.lensymphony.synthesizer;

import fr.univartois.butinfo.lensymphony.notes.Note;

/**
 * A NoteSynthesizer strategy for simulating a timpani sound.
 *
 * This class implements the Singleton pattern.
 * The sound is a sine wave with a downward-sweeping frequency
 * (based on the note's pitch) and exponential decay,
 * as defined in Sprint 5.
 *
 * This is a tonal instrument.
 *
 * @author Damien Chirez
 * @version 0.5.0
 */
public final class TimpaniSynthesizer implements NoteSynthesizer {

    /**
     * The single instance of this class (Singleton pattern).
     */
    private static final TimpaniSynthesizer INSTANCE = new TimpaniSynthesizer();

    /**
     * Private constructor to prevent instantiation (Singleton pattern).
     */
    private TimpaniSynthesizer() {
    }

    /**
     * Returns the single instance of the TimpaniSynthesizer.
     *
     * @return The singleton instance.
     */
    public static TimpaniSynthesizer getInstance() {
        return INSTANCE;
    }

    /**
     * Synthesizes the sound for a given note.
     *
     * @param note The note to synthesize.
     * @param tempo The tempo in beats per minute (BPM).
     * @param volume The volume level (0.0 to 1.0).
     * @return An array of audio samples representing the synthesized note.
     */
    @Override
    public double[] synthesize(Note note, int tempo, double volume) {
        double durationInSeconds = note.getDuration(tempo) / 1000.0;
        int numSamples = (int) (durationInSeconds * SAMPLERATE);
        double[] samples = new double[numSamples];

        double baseFrequency = note.getFrequency();
        if (baseFrequency <= 0) {
            return samples;
        }

        double fstart = baseFrequency;
        double fend = 0.6 * baseFrequency;

        for (int i = 0; i < numSamples; i++) {
            double t = i / (double) SAMPLERATE;


            double freqt = fstart + (t * (fend - fstart) / durationInSeconds);


            double envelope = Math.exp(-5 * t);
            samples[i] = volume * envelope * Math.sin(2 * Math.PI * freqt * t);
        }

        return samples;
    }
}