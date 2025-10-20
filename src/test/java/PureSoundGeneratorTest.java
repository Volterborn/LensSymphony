package Java;

import fr.univartois.butinfo.lensymphony.notes.Note;
import fr.univartois.butinfo.lensymphony.synthesizer.NoteSynthesizer;
import fr.univartois.butinfo.lensymphony.synthesizer.PureSoundGenerator;
import fr.univartois.butinfo.lensymphony.synthesizer.PureSoundGenerator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PureSoundGeneratorTest {

    private PureSoundGenerator synthesizer;

    @BeforeEach
    void setUp() {
        synthesizer = new PureSoundGenerator();
    }

    private static class TestNote implements Note {
        private final double frequency;
        private final int duration; // duration in ms

        public TestNote(double frequency, int duration) {
            this.frequency = frequency;
            this.duration = duration;
        }

        @Override
        public double getFrequency() {
            return frequency;
        }

        @Override
        public int getDuration(int tempo) {
            return duration;
        }
    }

    @Test
    void testSynthesizeRegularNote() {
        double frequency = 440.0; // A4 note
        int durationMs = 1000; // 1 second
        Note note = new TestNote(frequency, durationMs);
        int tempo = 60;
        double volume = 0.8;

        double[] samples = synthesizer.synthesize(note, tempo, volume);

        assertNotNull(samples);        // Check if the array is not null


        // Check if the number of samples is correct for a 1-second duration
        int expectedNumSamples = (int) (durationMs / 1000.0 * NoteSynthesizer.SAMPLE_RATE);
        assertEquals(expectedNumSamples, samples.length);

        // t=0, sin(0) = 0 --> 0
        assertEquals(0.0, samples[0], 1e-9);

        // At t = 1 / (4 * f), sin(2 * pi * f * t) = sin(pi/2) = 1. Sample should be equalds to 'volume'.
        int quarterPeriodIndex = (int) (NoteSynthesizer.SAMPLE_RATE / (4 * frequency));
        double t = quarterPeriodIndex / (double) NoteSynthesizer.SAMPLE_RATE;
        double expectedValue = volume * Math.sin(2 * Math.PI * frequency * t);
        assertEquals(expectedValue, samples[quarterPeriodIndex], 1e-9);
    }

    @Test
    void testSynthesizeRestNote() {
        Note rest = new TestNote(0, 1000); // 1-second rest
        int tempo = 60;
        double volume = 1.0;

        double[] samples = synthesizer.synthesize(rest, tempo, volume);

        assertNotNull(samples);
        int expectedNumSamples = (int) (1000 / 1000.0 * NoteSynthesizer.SAMPLE_RATE);
        assertEquals(expectedNumSamples, samples.length);

        // All samples should be 0 for a rest
        for (double sample : samples) {
            assertEquals(0.0, sample, 1e-9);
        }
    }

    @Test
    void testSynthesizeWithZeroVolume() {
        Note note = new TestNote(440.0, 1000);
        int tempo = 60;
        double volume = 0.0;

        double[] samples = synthesizer.synthesize(note, tempo, volume);

        assertNotNull(samples);
        int expectedNumSamples = (int) (1000 / 1000.0 * NoteSynthesizer.SAMPLE_RATE);
        assertEquals(expectedNumSamples, samples.length);

        // samples should be equals to 0 if volume is 0
        for (double sample : samples) {
            assertEquals(0.0, sample, 1e-9);
        }
    }
}
