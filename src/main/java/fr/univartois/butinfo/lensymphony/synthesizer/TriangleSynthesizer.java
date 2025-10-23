package fr.univartois.butinfo.lensymphony.synthesizer;

import fr.univartois.butinfo.lensymphony.notes.Note;

/**
 * A synthesizer that generates the sound of a triangle.
 * The sound is a set of inharmonic frequencies with exponential decay,
 * and it does not depend on the note's pitch.
 *
 * @author Gauthier De Massary
 * @version 0.1.0
 */
public class TriangleSynthesizer implements NoteSynthesizer {


    private static final int N = 5;     // The number of frequencies to sum for the triangle sound.


    public static NoteSynthesizer getInstance() {
        return new TriangleSynthesizer();
    }

    @Override
    public double[] synthesize(Note note, int tempo, double volume) {
        double durationMs = note.getDuration(tempo);
        if (durationMs == 0) {
            return new double[0];
        }

        double durationSec = durationMs / 1000.0;
        int numSamples = (int) (durationSec * SAMPLE_RATE);
        double[] samples = new double[numSamples];

        for (int t_idx = 0; t_idx < numSamples; t_idx++) {
            double t = (double) t_idx / SAMPLE_RATE;
            double sampleValue = 0;

            for (int i = 1; i <= N; i++) {
                // Formula: s(t) = exp(-5*(0.5 + 0.3*i)*t) * sin(4*pi*(2000 + 800*i)*t)
                // The frequency f --> 2*pi*f*t = 4*pi*(2000 + 800*i)*t
                // => f = 2 * (2000 + 800*i)
                double frequency = 2 * (2000 + 800 * i);
                double amplitude = Math.exp(-5 * (0.5 + 0.3 * i) * t);
                sampleValue += amplitude * Math.sin(2 * Math.PI * frequency * t);
            }
            // Normalize by N to avoid clipping, and apply volume
            samples[t_idx] = volume * sampleValue / N;
        }

        return samples;
    }
}
