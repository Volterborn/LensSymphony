package fr.univartois.butinfo.lensymphony.synthesizer;

import fr.univartois.butinfo.lensymphony.notes.Note;

/**
 * This class is an implementation of the NoteSynthesizer
 * interface that produces a sound for a given note.
 * The sound is modeled by a sine wave.
 *
 */
public class PureSoundGenerator implements NoteSynthesizer {

    /**
     * Synthesizes a given Note into a pure sine sound.
     * 
     * @param note The note to synthesize.
     * @param tempo The tempo in beats per minute (BPM).
     * @param volume The volume level for the note (0.0 to 1.0).
     * @return The synthesized sound, as an array of samples.
     */
    @Override
    public double[] synthesize(Note note, int tempo, double volume) {
        double durationInSeconds = note.getDuration(tempo) / 1000.0; // Duration of the note in seconds

        // Determine the number of samples to generate based on the duration and sample rate.
        int numSamples = (int) (durationInSeconds * SAMPLE_RATE);
        double[] samples = new double[numSamples];

        // If Blank, return silence
        if (note.getFrequency() <= 0) {
            return samples;
        }

        double frequency = note.getFrequency();

        // Generate the samples for the sine wave
        for (int i = 0; i < numSamples; i++) {
            double t = i / (double) SAMPLE_RATE; // Time calculation
            samples[i] = volume * Math.sin(2 * Math.PI * frequency * t); // s(t) = V * sin(2 * PI * f * t)
        }

        return samples;
    }
}
