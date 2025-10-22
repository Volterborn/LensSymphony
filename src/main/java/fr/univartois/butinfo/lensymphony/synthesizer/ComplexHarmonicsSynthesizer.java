package fr.univartois.butinfo.lensymphony.synthesizer;

import fr.univartois.butinfo.lensymphony.notes.Note;
import java.util.function.BiFunction;
import java.util.function.IntUnaryOperator;


/**
 * @author Matheo Maroille
 * @version 0.1.0
 */

public class ComplexHarmonicsSynthesizer extends AbstractNoteSynthesizerDecorator {

    /**
     * The total number of harmonics to generate (n).
     */
    private final int n;

    /**
     * The function h(i) that determines the frequency of the i-th harmonic.
     * It takes 'i' (the harmonic index, 1-based) and returns the multiplier
     * for the fundamental frequency.
     * e.g., h = (i) -> i; [cite: 238]
     */
    private final IntUnaryOperator h;

    /**
     * The function a(i, t) that determines the amplitude of the i-th harmonic
     * at a given time t.
     * It takes 'i' (harmonic index) and 't' (time in seconds) and returns
     * the amplitude factor.
     * e.g., a = (i, t) -> 1.0 / Math.sqrt(i); [cite: 239]
     */
    private final BiFunction<Integer, Double, Double> a;

    /**
     * Creates a new ComplexHarmonicsSynthesizer.
     *
     * @param decoratedSynthesizer The NoteSynthesizer to decorate. This is mainly
     * used to handle silence (notes with 0 frequency).
     * @param n The total number of harmonics to sum (n > 0).
     * @param h The function to calculate the harmonic frequency multiplier h(i).
     * @param a The function to calculate the harmonic amplitude a(i, t).
     */
    public ComplexHarmonicsSynthesizer(NoteSynthesizer decoratedSynthesizer,int n,IntUnaryOperator h,BiFunction<Integer, Double, Double> a) {
        super(decoratedSynthesizer);
        if (n <= 0) {
            throw new IllegalArgumentException("Number of harmonics (n) must be positive.");
        }
        this.n = n;
        this.h = h;
        this.a = a;
    }

    /**
     * Synthesizes the sound for a note by generating complex harmonics,
     * replacing the sound from the decorated synthesizer.
     *
     * @param note The note to synthesize.
     * @param tempo The tempo in beats per minute (BPM).
     * @param volume The volume level for the note (V), from 0.0 to 1.0.
     * @return An array of audio samples representing the synthesized note.
     */
    @Override
    public double[] synthesize(Note note, int tempo, double volume) {
        double frequency = note.getFrequency();
        if (frequency == 0) {
            return super.synthesize(note, tempo, volume);
        }
        double durationMs = note.getDuration(tempo);
        double durationSec = durationMs / 1000.0;
        int numSamples = (int) (durationSec * SAMPLE_RATE);
        double[] samples = new double[numSamples];
        double twoPi = 2 * Math.PI;
        for (int j = 0; j < numSamples; j++) {
            double t = j / (double) SAMPLE_RATE;
            double sum = 0.0;
            for (int i = 1; i <= n; i++) {
                int h_i = h.applyAsInt(i);
                double a_it = a.apply(i, t);
                double sinWave = Math.sin(twoPi * h_i * frequency * t);
                sum += a_it * sinWave;
            }
            samples[j] = (volume / n) * sum;
        }
        return samples;
    }
}