import fr.univartois.butinfo.lensymphony.notes.Note;
import fr.univartois.butinfo.lensymphony.synthesizer.XylophoneSynthesizer;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class XylophoneSynthesizerTest {

    @Test
    @DisplayName("Singleton instance is not null and identical")
    void testSingletonInstance() {
        XylophoneSynthesizer first = XylophoneSynthesizer.getInstance();
        XylophoneSynthesizer second = XylophoneSynthesizer.getInstance();
        assertNotNull(first);
        assertSame(first, second);
    }

    @Test
    @DisplayName("synthesize produces samples for une note de fréquence non nulle")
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
        double[] samples = XylophoneSynthesizer.getInstance().synthesize(note, tempo, volume);

        assertNotNull(samples);
        assertTrue(samples.length > 0, "The sample array must not be empty.");

        boolean anyNonZero = false;
        for (double s : samples) {
            assertTrue(Math.abs(s) <= 1.0 + 1e-9, "The samples must be bounded by [-1,1].");
            if (Math.abs(s) > 1e-12) {
                anyNonZero = true;
            }
        }
        assertTrue(anyNonZero, "At least one sample must be non-zero for an audible note.");
    }

    @Test
    @DisplayName("synthesize returns silence when the frequency is zero")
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

        double[] samples = XylophoneSynthesizer.getInstance().synthesize(restLike, 100, 1.0);
        assertNotNull(samples);
        for (double s : samples) {
            assertEquals(0.0, s, 0.0);
        }
    }
}