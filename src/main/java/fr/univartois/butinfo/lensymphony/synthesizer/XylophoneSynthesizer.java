package fr.univartois.butinfo.lensymphony.synthesizer;

import fr.univartois.butinfo.lensymphony.notes.Note;

/**
 * A NoteSynthesizer strategy for simulating a xylophone sound.
 *
 * This class implements the Singleton pattern.
 * The sound is generated using the formula specified in Sprint 5:
 * s(t) = V * (exp(-3*t) / n) * sum_{i=0}^{n-1} [ exp(-2*i + 1) * sin(2*pi * 2^i * f * t) ]
 * where V is volume, f is frequency, t is time, and n is the number of harmonics (typically 5 ).
 *
 * This is a tonal instrument, so its synthesis depends on the
 * frequency of the note being played.
 *
 * @author Matheo Maroille
 * @version 0.5.1
 */
public final class XylophoneSynthesizer implements NoteSynthesizer {

    /**
     * The single instance of this class (Singleton pattern).
     */
    private static final XylophoneSynthesizer instance = new XylophoneSynthesizer();

    /**
     * The number of harmonics to sum (n in the formula).
     * Set to 5 as suggested by the specification.
     */
    private static final int numHarmonics = 5;

    /**
     * Pre-calculated constant 2 * PI for efficiency.
     */
    private static final double TWO_PI = 2 * Math.PI;

    /**
     * Private constructor to prevent instantiation (Singleton pattern).
     */
    private XylophoneSynthesizer() {
        // Private constructor
    }

    /**
     * Returns the single instance of the XylophoneSynthesizer.
     *
     * @return The singleton instance.
     */
    public static XylophoneSynthesizer getInstance() {
        return instance;
    }

    /**
     * Synthesizes the xylophone sound for a given note using the Sprint 5 formula.
     *
     * @param note The note to synthesize.
     * @param tempo The tempo in beats per minute (BPM).
     * @param volume The volume level (V), from 0.0 to 1.0.
     * @return An array of audio samples representing the synthesized note.
     */
    @Override
    public double[] synthesize(Note note, int tempo, double volume) {
        double durationMs = note.getDuration(tempo);
        if (durationMs <= 0) {
            return new double[0];
        }
        double durationInSeconds = durationMs / 1000.0;
        int numSamples = (int) (durationInSeconds * SAMPLE_RATE);
        if (numSamples < 0) {
            numSamples = 0;
        }
        double[] samples = new double[numSamples];

        double frequency = note.getFrequency();
        if (frequency <= 0 || numSamples == 0) {
            return samples;
        }


        double timeStep = 1.0 / SAMPLE_RATE;
        for (int k = 0; k < numSamples; k++) {
            double t = k * timeStep;
            double harmonicSum = 0.0;

            for (int i = 0; i < numHarmonics; i++) {
                double currentHarmonicFrequency = Math.pow(2, i) * frequency;
                double currentHarmonicAmplitude = Math.exp(-2.0 * i + 1.0);

                harmonicSum += currentHarmonicAmplitude * Math.sin(TWO_PI * currentHarmonicFrequency * t);
            }

            double decayFactor = Math.exp(-3.0 * t);

            samples[k] = volume * (decayFactor / numHarmonics) * harmonicSum;

            if (samples[k] > 1.0) {
                samples[k] = 1.0;
            } else if (samples[k] < -1.0) {
                samples[k] = -1.0;
            }
        }

        return samples;
    }
}