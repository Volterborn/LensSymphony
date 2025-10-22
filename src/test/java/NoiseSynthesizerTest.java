import fr.univartois.butinfo.lensymphony.synthesizer.*;

import fr.univartois.butinfo.lensymphony.notes.Note;
import fr.univartois.butinfo.lensymphony.notes.NoteMusic;
import fr.univartois.butinfo.lensymphony.notes.NoteValue;
import fr.univartois.butinfo.lensymphony.notes.PitchClass;
import fr.univartois.butinfo.lensymphony.notes.NotePitch;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;

/**
 * Unit tests for the {@link NoiseSynthesizer} class.
 *
 * @author Gauthier De Massary
 * @version 0.1.0
 */
public class NoiseSynthesizerTest {

    /**
     * A simple mock NoteSynthesizer that returns a constant array of samples.
     */
    private static class MockNoteSynthesizer implements NoteSynthesizer {
        @Override
        public double[] synthesize(Note note, int tempo, double volume) {
            // Returns a simple array of 100 samples with a constant value.
            double[] samples = new double[100];
            Arrays.fill(samples, 0.5);
            return samples;
        }
    }

    /**
     * Tests that the NoiseSynthesizer adds noise to the samples.
     */
    @Test
    void testSynthesizeAddsNoise() {
        // Given
        NoteSynthesizer mockSynthesizer = new MockNoteSynthesizer();
        NoteSynthesizer noiseSynthesizer = new NoiseSynthesizer(mockSynthesizer, 0.1);
        Note note = new NoteMusic(NotePitch.of(PitchClass.C, 4), NoteValue.QUARTER);

        // When
        double[] originalSamples = mockSynthesizer.synthesize(note, 120, 1.0);
        double[] noisySamples = noiseSynthesizer.synthesize(note, 120, 1.0);

        // Then
        assertEquals(originalSamples.length, noisySamples.length, "The number of samples should not change.");
        assertFalse(Arrays.equals(originalSamples, noisySamples), "The samples should have noise added and not be equal to the original.");
    }

    /**
     * Tests that if the noise intensity is zero, the samples are unchanged.
     */
    @Test
    void testSynthesizeWithZeroNoise() {
        // Given
        NoteSynthesizer mockSynthesizer = new MockNoteSynthesizer();
        NoteSynthesizer noiseSynthesizer = new NoiseSynthesizer(mockSynthesizer, 0.0);
        Note note = new NoteMusic(NotePitch.of(PitchClass.C, 4), NoteValue.QUARTER);

        // When
        double[] originalSamples = mockSynthesizer.synthesize(note, 120, 1.0);
        double[] noisySamples = noiseSynthesizer.synthesize(note, 120, 1.0);

        // Then
        assertArrayEquals(originalSamples, noisySamples, "With zero noise intensity, the samples should be identical.");
    }
}