import fr.univartois.butinfo.lensymphony.notes.Note;
import fr.univartois.butinfo.lensymphony.synthesizer.ComplexHarmonicsSynthesizer;
import fr.univartois.butinfo.lensymphony.synthesizer.NoteSynthesizer;
import org.junit.jupiter.api.Test;

import java.util.function.BiFunction;
import java.util.function.IntUnaryOperator;

import static org.junit.jupiter.api.Assertions.*;

class ComplexHarmonicsSynthesizerTest {

    private static class FakeNote implements Note {
        private final double frequency;
        private final int duration;

        FakeNote(double frequency, int duration) {
            this.frequency = frequency;
            this.duration = duration;
        }

        @Override
        public double getFrequency() {
            return this.frequency;
        }

        @Override
        public int getDuration(int tempo) {
            return this.duration;
        }
    }

    private static class FakeDecoratedSynthesizer implements NoteSynthesizer {
        private final double[] samplesToReturn;
        private boolean wasCalled = false;
        FakeDecoratedSynthesizer(double[] samplesToReturn) {
            this.samplesToReturn = samplesToReturn;
        }
        @Override
        public double[] synthesize(Note note, int tempo, double volume) {
            this.wasCalled = true;
            return this.samplesToReturn;
        }
    }

    private final int tempo = 120;
    private final double volume = 1.0;
    private final IntUnaryOperator h_identity = i -> i;
    private final BiFunction<Integer, Double, Double> a_constant = (i, t) -> 1.0;
    private final NoteSynthesizer dummyDecorator = new FakeDecoratedSynthesizer(null);

    @Test
    void testConstructorThrowsExceptionForNonPositiveN() {
        assertThrows(IllegalArgumentException.class, () ->
                        new ComplexHarmonicsSynthesizer(dummyDecorator, 0, h_identity, a_constant)
                , "Constructor should throw for n = 0");
        assertThrows(IllegalArgumentException.class, () ->
                        new ComplexHarmonicsSynthesizer(dummyDecorator, -1, h_identity, a_constant)
                , "Constructor should throw for n < 0");
    }

    @Test
    void testSynthesizeDelegatesToDecoratedForRest() {
        double[] expectedSilence = new double[100];
        FakeDecoratedSynthesizer fakeDecorator = new FakeDecoratedSynthesizer(expectedSilence);
        Note restNote = new FakeNote(0.0, 500);
        ComplexHarmonicsSynthesizer synthesizer = new ComplexHarmonicsSynthesizer(
                fakeDecorator, 5, h_identity, a_constant
        );
        double[] actualSamples = synthesizer.synthesize(restNote, tempo, volume);
        assertSame(expectedSilence, actualSamples, "Should return the decorated synthesizer's array for a rest");
        assertTrue(fakeDecorator.wasCalled, "Decorated synthesizer should have been called for a rest");
    }

    @Test
    void testSynthesizeReturnsCorrectNumberOfSamples() {
        double durationMs = 500;
        double expectedDurationSec = durationMs / 1000.0;
        int expectedSamples = (int) (expectedDurationSec * NoteSynthesizer.SAMPLE_RATE); // 0.5 * 44100 = 22050

        Note testNote = new FakeNote(440.0, (int) durationMs);

        ComplexHarmonicsSynthesizer synthesizer = new ComplexHarmonicsSynthesizer(
                dummyDecorator, 5, h_identity, a_constant
        );

        double[] actualSamples = synthesizer.synthesize(testNote, tempo, volume);

        assertEquals(expectedSamples, actualSamples.length, "Number of samples should match duration * sample rate");
    }

    @Test
    void testSynthesizeCalculatesCorrectValuesForSimpleCase() {
        double frequency = 1.0;
        int durationMs = 1000;
        int numSamples = (int) ((durationMs / 1000.0) * NoteSynthesizer.SAMPLE_RATE); // 44100

        Note testNote = new FakeNote(frequency, durationMs);

        ComplexHarmonicsSynthesizer synthesizer = new ComplexHarmonicsSynthesizer(
                dummyDecorator,
                1,
                i -> 1,
                (i, t) -> 1.0
        );

        double[] samples = synthesizer.synthesize(testNote, tempo, volume);

        assertEquals(numSamples, samples.length, "Should have 1 second worth of samples");

        double delta = 0.00001;
        double twoPi = 2 * Math.PI;

        assertEquals(0.0, samples[0], delta, "Sample at t=0 should be 0");

        int quarterIndex = NoteSynthesizer.SAMPLE_RATE / 4;
        double expectedAtQuarter = Math.sin(twoPi * (quarterIndex / (double) NoteSynthesizer.SAMPLE_RATE));
        assertEquals(1.0, samples[quarterIndex], delta, "Sample at t=0.25 should be 1.0");
        assertEquals(expectedAtQuarter, samples[quarterIndex], delta);

        int halfIndex = NoteSynthesizer.SAMPLE_RATE / 2;
        double expectedAtHalf = Math.sin(twoPi * (halfIndex / (double) NoteSynthesizer.SAMPLE_RATE));
        assertEquals(0.0, samples[halfIndex], delta, "Sample at t=0.5 should be 0.0");
        assertEquals(expectedAtHalf, samples[halfIndex], delta);

        int threeQuarterIndex = (NoteSynthesizer.SAMPLE_RATE * 3) / 4;
        double expectedAtThreeQuarter = Math.sin(twoPi * (threeQuarterIndex / (double) NoteSynthesizer.SAMPLE_RATE));
        assertEquals(-1.0, samples[threeQuarterIndex], delta, "Sample at t=0.75 should be -1.0");
        assertEquals(expectedAtThreeQuarter, samples[threeQuarterIndex], delta);
    }
}