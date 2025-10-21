package fr.univartois.butinfo.lensymphony.synthesizer;

import java.util.Arrays;
import java.util.List;

/**
 * The CompositeMusicSynthesizer class implements the MusicSynthesizer interface to combine
 * multiple voices/synthesizers and play them simultaneously.
 *
 * @author Gauthier De Massary
 * @version 0.1.0
 */



public class CompositeMusicSynthesizer implements MusicSynthesizer {
    private final List<MusicSynthesizer> synthesizers;     //The list of synthesizers to be played together.
    private double[] samples;     // The combined audio samples from all synthesizers.


    /**
     * Creates a new CompositeMusicSynthesizer.
     *
     * @param synthesizers A list of MusicSynthesizer instances to combine.
     */
    public CompositeMusicSynthesizer(List<MusicSynthesizer> synthesizers) {
        this.synthesizers = synthesizers;
    }

    /**
     * Generates the audio samples for the composite synthesizer.
     * This method first triggers the synthesis for all underlying synthesizers.
     * Combines then the resulting audio samples by summing them up.
     * Finally, it divide the amplitud by the number of synthesizers
     * to prevent clipping and ensure the audio remains within the valid range.
     */
    @Override
    public void synthesize() {
        // Synthesize all underlying synthesizers first.
        for (int i = 0; i < synthesizers.size(); i++) {
            MusicSynthesizer synthesizer = synthesizers.get(i);
            synthesizer.synthesize();
        }

        // Find the length of the longest sample array.
        int maxLength = 0;
        for (int i = 0; i < synthesizers.size(); i++) {
            MusicSynthesizer synthesizer = synthesizers.get(i);
            if (synthesizer.getSamples().length > maxLength) {
                maxLength = synthesizer.getSamples().length;
            }
        }

        if (maxLength == 0) {
            this.samples = new double[0];
            return;
        }

        this.samples = new double[maxLength];   // Create the composite sample array.

        // Add the samples from each synthesizer.
        for (int i = 0; i < synthesizers.size(); i++) {
            MusicSynthesizer synthesizer = synthesizers.get(i);
            double[] currentSamples = synthesizer.getSamples();
            for (int j = 0; j < currentSamples.length; j++) {
                this.samples[j] += currentSamples[j];
            }
        }

        // Normalize the amplitude if there are multiple synthesizers.
        if (synthesizers.size() > 1) {
            for (int i = 0; i < this.samples.length; i++) {
                this.samples[i] /= synthesizers.size();
            }
        }
    }


    /**
     * Returns the synthesized audio samples as a double array.
     * If the audio stream has not been synthesized yet, this method returns an empty array.
     *
     * @return A copy of the synthesized audio samples.
     */
    @Override
    public double[] getSamples() {
        if (samples == null) {
            return new double[0];
        }
        return samples.clone();
    }
}