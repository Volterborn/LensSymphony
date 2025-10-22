import static org.junit.jupiter.api.Assertions.*;

import fr.univartois.butinfo.lensymphony.synthesizer.NoteSynthesizer;
import fr.univartois.butinfo.lensymphony.synthesizer.VibratoSynthesizer;
import org.junit.jupiter.api.Test;

import fr.univartois.butinfo.lensymphony.notes.*;

/**
 * Simple test class for {@link VibratoSynthesizer}.
 */
public class VibratoSynthesizerTest {

    /**
     * Tests that the vibrato actually modifies the generated samples.
     */
    @Test
    public void testSynthesizeWithVibrato() {
        // Create a simple note (A4)
        NotePitch pitch = NotePitch.of(PitchClass.A, 4);
        Note note = new NoteMusic(pitch, NoteValue.QUARTER);

        // Base synthesizer that always produces a constant sample value (0.5)
        NoteSynthesizer baseSynth = new NoteSynthesizer() {
            @Override
            public double[] synthesize(Note note, int tempo, double volume) {
                double[] samples = new double[100];
                for (int i = 0; i < samples.length; i++) {
                    samples[i] = 0.5;
                }
                return samples;
            }
        };

        // Create the VibratoSynthesizer with depth and speed parameters
        VibratoSynthesizer vibrato = new VibratoSynthesizer(baseSynth, 0.1, 5.0);

        double[] result = vibrato.synthesize(note, 120, 1.0);

        // Check that the output array has the same length
        assertEquals(100, result.length);

        // Check that at least one value has changed (vibrato was applied)
        boolean different = false;
        for (int i = 0; i < result.length; i++) {
            if (result[i] != 0.5) {
                different = true;
                break;
            }
        }

        assertTrue(different, "The vibrato should modify the audio samples");
    }
}
