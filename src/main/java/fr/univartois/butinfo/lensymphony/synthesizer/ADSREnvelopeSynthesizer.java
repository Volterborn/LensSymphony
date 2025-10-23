package fr.univartois.butinfo.lensymphony.synthesizer;

import fr.univartois.butinfo.lensymphony.notes.Note;

/**
 * A decorator for {@link NoteSynthesizer} that applies an ADSR (Attack, Decay,
 * Sustain, Release) envelope to the synthesized sound.
 *
 * This class modulates the volume of the sound samples over time to create a
 * [cite_start]more realistic instrument sound, as described in the project specification[cite: 79, 126].
 * The parameters for attack, decay, and release are given as percentages of the
 * [cite_start]total note duration, while sustain is a volume level (0.0 to 1.0)[cite: 428].
 *
 * @author Damien Chirez
 * @version 0.1.0
 */
public class ADSREnvelopeSynthesizer extends AbstractNoteSynthesizerDecorator {

    /**
     * The duration of the attack phase, as a percentage of the total note duration.
     * (e.g., 0.1 for 10%).
     */
    private final double attackTime;

    /**
     * The duration of the decay phase, as a percentage of the total note duration.
     * (e.g., 0.1 for 10%).
     */
    private final double decayTime;

    /**
     * The volume level of the sustain phase (0.0 to 1.0).
     */
    private final double sustainLevel;

    /**
     * The duration of the release phase, as a percentage of the total note duration.
     * (e.g., 0.1 for 10%).
     */
    private final double releaseTime;

    /**
     * Creates a new ADSREnvelopeSynthesizer decorator.
     *
     * @param decoratedSynthesizer The {@link NoteSynthesizer} to decorate.
     * @param attackTime   The attack time percentage (0.0 to 1.0).
     * @param decayTime    The decay time percentage (0.0 to 1.0).
     * @param sustainLevel The sustain volume level (0.0 to 1.0).
     * @param releaseTime  The release time percentage (0.0 to 1.0).
     */
    public ADSREnvelopeSynthesizer(NoteSynthesizer decoratedSynthesizer, double attackTime, double decayTime, double sustainLevel, double releaseTime) {
        super(decoratedSynthesizer);
        this.attackTime = attackTime;
        this.decayTime = decayTime;
        this.sustainLevel = sustainLevel;
        this.releaseTime = releaseTime;
    }

    /**
     * Synthesizes a note using the decorated synthesizer and then applies
     * the ADSR envelope to the resulting audio samples.
     *
     * @param note   The note to synthesize.
     * @param tempo  The tempo in beats per minute (BPM).
     * @param volume The maximum volume level for the note (0.0 to 1.0).
     * @return An array of audio samples representing the synthesized note with ADSR.
     */
    @Override
    public double[] synthesize(Note note, int tempo, double volume) {
        // 1. Get the "pure" sound from the decorated synthesizer
        double[] samples = super.synthesize(note, tempo, volume);
        int numSamples = samples.length;

        // 2. Get total duration in seconds
        double durationInSeconds = note.getDuration(tempo) / 1000.0;

        // Prevent division by zero if duration is somehow zero
        if (durationInSeconds == 0) {
            return samples;
        }

        // 3. Calculate the actual duration (in seconds) of each ADSR phase
        double attackDuration = attackTime * durationInSeconds;
        double decayDuration = decayTime * durationInSeconds;
        double releaseDuration = releaseTime * durationInSeconds;

        // 4. Calculate time boundaries for each phase
        double attackEnd = attackDuration;
        double decayEnd = attackDuration + decayDuration;
        double releaseStart = durationInSeconds - releaseDuration;

        // Ensure sustain phase is not negative if AD_R > TotalDuration
        // The release phase always takes precedence.
        if (decayEnd > releaseStart) {
            decayEnd = releaseStart;
            // Recalculate decay duration to avoid overlap
            decayDuration = decayEnd - attackDuration;
            if (decayDuration < 0) decayDuration = 0;
        }


        // 5. Apply the envelope V(t) to each sample s(t)
        // s'(t) = s(t) * V(t)
        for (int i = 0; i < numSamples; i++) {
            double t = i / (double) SAMPLE_RATE; // Current time in seconds
            double volumeMultiplier; // Will be assigned in one of the branches

            if (t < attackEnd) {
                if (attackDuration == 0) {
                    volumeMultiplier = 1.0; // Instantly at max volume
                } else {
                    volumeMultiplier = t / attackDuration;
                }

            } else if (t < decayEnd) {
                double t_decay = t - attackDuration;
                if (decayDuration == 0) {
                    volumeMultiplier = sustainLevel; // Instantly at sustain level
                } else {
                    volumeMultiplier = 1.0 - (t_decay / decayDuration) * (1.0 - sustainLevel);
                }

            } else if (t < releaseStart) {
                volumeMultiplier = sustainLevel;

            } else {
                double t_release = t - releaseStart;
                if (releaseDuration == 0) {
                    volumeMultiplier = 0.0; // Instantly at zero volume
                } else {
                    volumeMultiplier = sustainLevel * (1.0 - (t_release / releaseDuration));
                }
            }

            // Apply the calculated multiplier
            samples[i] = samples[i] * volumeMultiplier;
        }

        return samples;
    }
}