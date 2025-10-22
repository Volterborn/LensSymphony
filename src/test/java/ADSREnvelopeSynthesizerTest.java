
import fr.univartois.butinfo.lensymphony.notes.Note;
import fr.univartois.butinfo.lensymphony.notes.NoteMusic;
import fr.univartois.butinfo.lensymphony.notes.NotePitch;
import fr.univartois.butinfo.lensymphony.notes.NoteValue;
import fr.univartois.butinfo.lensymphony.notes.PitchClass;
import fr.univartois.butinfo.lensymphony.synthesizer.ADSREnvelopeSynthesizer;
import fr.univartois.butinfo.lensymphony.synthesizer.NoteSynthesizer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Test class for the {@link ADSREnvelopeSynthesizer} decorator.
 *
 * This class verifies that the ADSR envelope is correctly applied to
 * the audio samples.
 *
 * @author Your Name
 * @version 0.1.0
 */
class ADSREnvelopeSynthesizerTest {

    /**
     * A mock NoteSynthesizer that produces a constant signal of 1.0.
     * This allows testing the envelope multiplier directly.
     */
    private NoteSynthesizer constantOneSynthesizer;

    /**
     * A test note. With tempo 60, a QUARTER note lasts exactly 1 second (1000 ms).
     */
    private Note testNote;

    /**
     * The tempo (60 BPM) to make a quarter note last exactly 1 second.
     */
    private final int tempo = 60;

    /**
     * The audio sample rate (standard).
     */
    private final int sampleRate = NoteSynthesizer.SAMPLE_RATE; // 44100 Hz

    /**
     * Tolerance for double comparison.
     */
    private final double DELTA = 0.001;

    /**
     * Sets up the test fixtures.
     */
    @BeforeEach
    void setUp() {
        // A quarter note at 60 BPM lasts 1000 ms (1 second).
        testNote = new NoteMusic(NotePitch.of(PitchClass.A, 4), NoteValue.QUARTER);

        // This mock synthesizer generates a constant signal of 1.0.
        // Its output will be an array of 44100 samples, all set to 1.0.
        constantOneSynthesizer = (note, tempo, volume) -> {
            int numSamples = (int) ((note.getDuration(tempo) / 1000.0) * sampleRate);
            double[] samples = new double[numSamples];
            // Fill with 1.0 (multiplied by volume)
            for (int i = 0; i < numSamples; i++) {
                samples[i] = 1.0 * volume;
            }
            return samples;
        };
    }

    /**
     * Converts a time in seconds to its corresponding sample index.
     * @param timeInSeconds The time to convert.
     * @return The sample index.
     */
    private int timeToSampleIndex(double timeInSeconds) {
        return (int) (timeInSeconds * sampleRate);
    }

    /**
     * Tests the ADSR envelope at various key points in time.
     */
    @Test
    void testADSREnvelopeValues() {
        // --- Parameters ---
        // Note duration is 1.0s
        // Attack: 10% (0.1s)
        // Decay: 20% (0.2s)
        // Sustain: 0.5 (level)
        // Release: 30% (0.3s)
        double attackTime = 0.1;
        double decayTime = 0.2;
        double sustainLevel = 0.5;
        double releaseTime = 0.3;

        ADSREnvelopeSynthesizer adsrSynth = new ADSREnvelopeSynthesizer(
                constantOneSynthesizer,
                attackTime,
                decayTime,
                sustainLevel,
                releaseTime
        );

        // Synthesize the note. The result should be the envelope values.
        double[] samples = adsrSynth.synthesize(testNote, tempo, 1.0); // Use max volume 1.0

        // --- Verification ---
        // Boundaries (T=1.0s):
        // Attack: 0.0s -> 0.1s
        // Decay: 0.1s -> 0.3s
        // Sustain: 0.3s -> 0.7s
        // Release: 0.7s -> 1.0s

        // 1. Mid-Attack (t = 0.05s). V(t) = t/a = 0.05 / 0.1 = 0.5
        int indexAttack = timeToSampleIndex(0.05);
        assertEquals(0.5, samples[indexAttack], DELTA, "Mid-Attack value incorrect");

        // 2. End-Attack / Start-Decay (t = 0.1s). V(t) = 1.0
        int indexDecayStart = timeToSampleIndex(0.1);
        assertEquals(1.0, samples[indexDecayStart], DELTA, "End-Attack value incorrect");

        // 3. Mid-Decay (t = 0.2s). t_decay = 0.1s.
        // V(t) = 1 - (t_decay/d) * (1-s) = 1 - (0.1/0.2) * (1-0.5) = 1 - 0.5 * 0.5 = 0.75
        int indexDecayMid = timeToSampleIndex(0.2);
        assertEquals(0.75, samples[indexDecayMid], DELTA, "Mid-Decay value incorrect");

        // 4. End-Decay / Start-Sustain (t = 0.3s). V(t) = s = 0.5
        int indexSustainStart = timeToSampleIndex(0.3);
        assertEquals(sustainLevel, samples[indexSustainStart], DELTA, "Start-Sustain value incorrect");

        // 5. Mid-Sustain (t = 0.5s). V(t) = s = 0.5
        int indexSustainMid = timeToSampleIndex(0.5);
        assertEquals(sustainLevel, samples[indexSustainMid], DELTA, "Mid-Sustain value incorrect");

        // 6. End-Sustain / Start-Release (t = 0.7s). V(t) = s = 0.5
        int indexReleaseStart = timeToSampleIndex(0.7);
        assertEquals(sustainLevel, samples[indexReleaseStart], DELTA, "Start-Release value incorrect");

        // 7. Mid-Release (t = 0.85s). t_release = 0.15s.
        // V(t) = s * (1 - t_release/r) = 0.5 * (1 - 0.15/0.3) = 0.5 * (1 - 0.5) = 0.25
        int indexReleaseMid = timeToSampleIndex(0.85);
        assertEquals(0.25, samples[indexReleaseMid], DELTA, "Mid-Release value incorrect");

        // 8. End-Release (t = 0.999s... almost 1.0s). Should be near 0.
        int indexEnd = samples.length - 1; // Last sample
        assertEquals(0.0, samples[indexEnd], DELTA, "End-Release value incorrect");
    }
}