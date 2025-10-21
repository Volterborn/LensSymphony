import fr.univartois.butinfo.lensymphony.synthesizer.CompositeMusicSynthesizer;
import fr.univartois.butinfo.lensymphony.synthesizer.MusicSynthesizer;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Collections;
import java.util.List;

/**
 * Test class for the {@link CompositeMusicSynthesizer} class.
 * This is a simplified version focusing on core functionality.
 *
 * @author Gauthier De Massary
 * @version 0.1.0
 */
class CompositeMusicSynthesizerTest {

    /**
     * A fake implementation of MusicSynthesizer for testing purposes.
     * It returns a predefined array of samples.
     */
    private static class FakeMusicSynthesizer implements MusicSynthesizer {
        private final double[] samples;

        FakeMusicSynthesizer(double[] samples) {
            this.samples = samples;
        }

        @Override
        public void synthesize() {
            // In this fake implementation, synthesis does nothing.
        }

        @Override
        public double[] getSamples() {
            return samples;
        }
    }

    /**
     * Tests the main logic: combining two synthesizers and normalizing the result.
     */
    @Test
    void testCompositeSynthesis() {
        // Arrange: Create two fake synthesizers with simple audio samples.
        MusicSynthesizer synth1 = new FakeMusicSynthesizer(new double[]{0.5, 0.5});
        MusicSynthesizer synth2 = new FakeMusicSynthesizer(new double[]{0.3, -0.1});

        // Act: Create a composite with these two synthesizers and synthesize.
        CompositeMusicSynthesizer composite = new CompositeMusicSynthesizer(List.of(synth1, synth2));
        composite.synthesize();

        // Assert: Check if the resulting samples are the normalized sum of the inputs.
        double[] expectedSamples = {
            (0.5 + 0.3) / 2,  // Expected: 0.4
            (0.5 - 0.1) / 2   // Expected: 0.2
        };

        assertArrayEquals(expectedSamples, composite.getSamples(), 0.001);
    }

    /**
     * Tests that synthesizing an empty list of synthesizers results in empty audio.
     */
    @Test
    void testEmptyListSynthesis() {
        // Arrange: Create a composite with no synthesizers.
        CompositeMusicSynthesizer composite = new CompositeMusicSynthesizer(Collections.emptyList());

        // Act: Synthesize.
        composite.synthesize();

        // Assert: The result should be an empty array of samples.
        assertEquals(0, composite.getSamples().length);
    }
}
