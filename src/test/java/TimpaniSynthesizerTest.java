import fr.univartois.butinfo.lensymphony.notes.Note;
import fr.univartois.butinfo.lensymphony.synthesizer.TimpaniSynthesizer;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TimpaniSynthesizerTest {

    @Test
    @DisplayName("The singleton instance is not null and is the same")
    void testSingletonInstance() {
        TimpaniSynthesizer first = TimpaniSynthesizer.getInstance();
        TimpaniSynthesizer second = TimpaniSynthesizer.getInstance();
        assertNotNull(first);
        assertSame(first, second);
    }

    @Test
    @DisplayName("Synthesis produces samples for a note with non-zero frequency")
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
        double[] samples = TimpaniSynthesizer.getInstance().synthesize(note, tempo, volume);

        assertNotNull(samples);
        assertTrue(samples.length > 0, "The sample array should not be empty.");

        boolean anyNonZero = false;
        for (double s : samples) {
            assertTrue(Math.abs(s) <= 1.0 + 1e-9, "Samples must be bounded by [-1,1].");
            if (Math.abs(s) > 1e-12) {
                anyNonZero = true;
            }
        }
        assertTrue(anyNonZero, "At least one sample must be non-zero for an audible note.");
    }

    @Test
    @DisplayName("Synthesis returns silence when frequency is zero")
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

        double[] samples = TimpaniSynthesizer.getInstance().synthesize(restLike, 100, 1.0);
        assertNotNull(samples);
        for (double s : samples) {
            assertEquals(0.0, s, 0.0);
        }
    }
}