import fr.univartois.butinfo.lensymphony.notes.Note;
import fr.univartois.butinfo.lensymphony.synthesizer.BassDrumSynthesizer;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BassDrumSynthesizerTest {

    @Test
    @DisplayName("Singleton instance is not null and identical")
    void testSingletonInstance() {
        BassDrumSynthesizer first = BassDrumSynthesizer.getInstance();
        BassDrumSynthesizer second = BassDrumSynthesizer.getInstance();
        assertNotNull(first);
        assertSame(first, second);
    }

    @Test
    @DisplayName("synthesize produces samples for a non-zero frequency note")
    void testSynthesizeProducesSamplesForNote() {
        Note note = new Note() {
            @Override
            public double getFrequency() {
                return 440.0;
            }

            @Override
            public int getDuration(int tempo) {
                return 1000; // 1000 ms = 1s
            }
        };

        int tempo = 120;
        double volume = 0.8;
        double[] samples = BassDrumSynthesizer.getInstance().synthesize(note, tempo, volume);

        assertNotNull(samples);
        assertTrue(samples.length > 0, "The sample array must not be empty.");

        boolean anyNonZero = false;
        for (double s : samples) {
            assertTrue(Math.abs(s) <= volume + 1e-9, "Samples must be bounded by volume.");
            if (Math.abs(s) > 1e-12) {
                anyNonZero = true;
            }
        }
        assertTrue(anyNonZero, "At least one sample must be non-zero for an audible note.");
    }

    @Test
    @DisplayName("synthesize returns silence when frequency is zero")
    void testSynthesizeReturnsSilenceForZeroFrequency() {
        Note restLike = new Note() {
            @Override
            public double getFrequency() {
                return 0.0;
            }

            @Override
            public int getDuration(int tempo) {
                return 500;
            }
        };

        double[] samples = BassDrumSynthesizer.getInstance().synthesize(restLike, 100, 1.0);
        assertNotNull(samples);
        for (double s : samples) {
            assertEquals(0.0, s, 0.0);
        }
    }
}