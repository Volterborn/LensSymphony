package fr.univartois.butinfo.lensymphony.synthesizer;

import fr.univartois.butinfo.lensymphony.notes.Note;

/**
 * Decorator for adding harmonics to a base sound.
 *
 * This class extends the abstract decorator and implements the Sprint 3
 * requirement to *add* harmonics (from i=2 to n) to the *already produced*
 * sound of the decorated synthesizer.
 *
 * @author Matheo maroille
 * @version 0.1.1
 */
public class HarmonicsSynthesizer extends AbstractNoteSynthesizerDecorator {

    /**
     * The total number of harmonics to generate (n).
     * This 'n' is used for the formula's amplitude normalization (V/n)[cite: 765].
     */
    private final int numHarmonics;

    /**
     * Creates a new HarmonicsSynthesizer decorator.
     *
     * @param decoratedSynthesizer The base synthesizer (which provides the i=1 sound).
     * @param numHarmonics The total number (n) of harmonics, e.g., 20.
     */
    public HarmonicsSynthesizer(NoteSynthesizer decoratedSynthesizer, int numHarmonics) {
        super(decoratedSynthesizer);
        this.numHarmonics = Math.max(1, numHarmonics);
    }

    /**
     * Synthesizes a given Note by adding harmonics to the base sound.
     *
     * @param note The note to synthesize.
     * @param tempo The tempo in beats per minute (BPM).
     * @param volume The volume level (V).
     * @return The synthesized sound, as an array of samples.
     */
    @Override
    public double[] synthesize(Note note, int tempo, double volume) {

        double[] baseSamples = super.synthesize(note, tempo, volume);

        double frequency = note.getFrequency(); // f
        if (frequency <= 0) {
            return baseSamples;
        }

        int numSamples = baseSamples.length;

        for (int k = 0; k < numSamples; k++) {
            double t = (double) k / SAMPLE_RATE;
            double harmonicsSum = 0.0;

            for (int i = 2; i <= this.numHarmonics; i++) {
                harmonicsSum += Math.sin(2 * Math.PI * i * frequency * t) / Math.sqrt(i);
            }

            double harmonicsValue = (volume / this.numHarmonics) * harmonicsSum;

            if (this.numHarmonics > 1) {
                baseSamples[k] = (baseSamples[k] / this.numHarmonics);
                baseSamples[k] += harmonicsValue;
            }
        }

        return baseSamples;
    }
}