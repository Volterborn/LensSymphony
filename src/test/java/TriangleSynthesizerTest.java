import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import fr.univartois.butinfo.lensymphony.notes.Note;
import fr.univartois.butinfo.lensymphony.notes.NoteValue;
import fr.univartois.butinfo.lensymphony.notes.NotePitch;
import fr.univartois.butinfo.lensymphony.notes.PitchClass;
import fr.univartois.butinfo.lensymphony.SimpleNoteFactory;
import fr.univartois.butinfo.lensymphony.synthesizer.NoteSynthesizer;
import fr.univartois.butinfo.lensymphony.synthesizer.TriangleSynthesizer;

/**
 * Simplified test class for the TriangleSynthesizer class.
 *
 * @author Gauthier De Massary
 * @version 0.1.1
 */
class TriangleSynthesizerTest {

    private final NoteSynthesizer synthesizer = TriangleSynthesizer.getInstance();

    @Test
    void testSynthesizeNoteProducesSound() {
        Note note = SimpleNoteFactory.getInstance().createNote(NotePitch.of(PitchClass.C, 4), NoteValue.QUARTER);
        int tempo = 120;
        double[] samples = synthesizer.synthesize(note, tempo, 1.0);

        // Check that the number of samples is correct for the duration
        double durationInSeconds = note.getDuration(tempo) / 1000.0;
        int expectedSamples = (int) (durationInSeconds * NoteSynthesizer.SAMPLE_RATE);
        assertEquals(expectedSamples, samples.length, "A note should produce samples with its duration");

        // Check that the sound is not silent by checking its energy
        double energy = 0.0;
        for (double sample : samples) {
            energy += sample * sample;
        }
        assertTrue(energy > 0, "The synthesized sound should not b silent.");
    }

    @Test
    void testSynthesizeRestProducesSilence() {
        Note rest = new Note() {
            @Override
            public int getDuration(int tempo) {
                return 0;
            }

            @Override
            public double getFrequency() {
                return 0;
            }
        };

        double[] samples = synthesizer.synthesize(rest, 120, 1.0);

        assertEquals(0, samples.length, "A rest should be produced.");
    }
}