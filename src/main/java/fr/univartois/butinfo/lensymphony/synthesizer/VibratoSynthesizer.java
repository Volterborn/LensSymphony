package fr.univartois.butinfo.lensymphony.synthesizer;

import fr.univartois.butinfo.lensymphony.notes.Note;

/**
 * A decorator for {@link NoteSynthesizer} that adds a vibrato effect
 * to the generated sound.
 *
 * Vibrato slightly changes the frequency of the sound over time,
 * creating a small "wobbling" or "vibrating" effect.
 *
 * The effect is controlled by two parameters:
 * - depth: how strong the vibration is.
 * - speed: how fast the vibration changes (in Hz).
 */
public class VibratoSynthesizer extends AbstractNoteSynthesizerDecorator {

    /**
     * How strong the vibrato is (amplitude).
     */
    private final double depth;

    /**
     * How fast the vibrato oscillates (in Hz).
     */
    private final double speed;

    /**
     * Creates a new VibratoSynthesizer.
     *
     * @param decoratedSynthesizer The base synthesizer to decorate.
     * @param depth The vibrato strength (amplitude).
     * @param speed The vibrato speed (frequency in Hz).
     */
    public VibratoSynthesizer(NoteSynthesizer decoratedSynthesizer, double depth, double speed) {
        super(decoratedSynthesizer);
        this.depth = depth;
        this.speed = speed;
    }

    /**
     * Generates sound samples for a note, then adds a vibrato effect.
     *
     * @param note The note to synthesize.
     * @param tempo The tempo in beats per minute (BPM).
     * @param volume The note volume (from 0.0 to 1.0).
     * @return The sound samples with vibrato applied.
     */
    @Override
    public double[] synthesize(Note note, int tempo, double volume) {
        double[] samples = decoratedSynthesizer.synthesize(note, tempo, volume);
        int numSamples = samples.length;

        for (int i = 0; i < numSamples; i++) {
            double t = i / (double) SAMPLE_RATE;

            // Calculate the vibrato value using a sine wave
            double vibratoValue = depth * Math.sin(2 * Math.PI * speed * t);

            // Add the vibrato to the original sample
            double newSample = samples[i] + vibratoValue;

            // Keep values within [-1.0, 1.0]
            if (newSample > 1.0) {
                newSample = 1.0;
            } else if (newSample < -1.0) {
                newSample = -1.0;
            }

            samples[i] = newSample;
        }
        return samples;
    }
}
