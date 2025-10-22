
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
     * Tests that the NoiseSynthesizer adds noise to the samples within the correct bounds.
     */
    @Test
    void testSynthesizeAddsNoiseWithinBounds() {
        // Given
        double noiseIntensity = 0.1;
        NoteSynthesizer mockSynthesizer = new MockNoteSynthesizer();
        NoteSynthesizer noiseSynthesizer = new NoiseSynthesizer(mockSynthesizer, noiseIntensity);
        Note note = new NoteMusic(NotePitch.of(PitchClass.C, 4), NoteValue.QUARTER);

        // When
        double[] originalSamples = mockSynthesizer.synthesize(note, 120, 1.0);
        double[] noisySamples = noiseSynthesizer.synthesize(note, 120, 1.0);

        // Then
        assertEquals(originalSamples.length, noisySamples.length, "The number of samples should not change.");
        assertFalse(Arrays.equals(originalSamples, noisySamples), "The samples should have noise added.");

        // Check that the noise is within the expected bounds for each sample.
        for (int i = 0; i < originalSamples.length; i++) {
            double noise = noisySamples[i] - originalSamples[i];
            assertTrue(noise >= -noiseIntensity && noise < noiseIntensity, 
                "Noise should be within [-intensity, +intensity)");
        }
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
