import fr.univartois.butinfo.lensymphony.synthesizer.HarmonicsSynthesizer;
import fr.univartois.butinfo.lensymphony.synthesizer.NoteSynthesizer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import fr.univartois.butinfo.lensymphony.SimpleNoteFactory;
import fr.univartois.butinfo.lensymphony.notes.Note;
import fr.univartois.butinfo.lensymphony.notes.NotePitch;
import fr.univartois.butinfo.lensymphony.notes.PitchClass;
import fr.univartois.butinfo.lensymphony.notes.NoteValue;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class HarmonicsSynthesizerTest {

    SimpleNoteFactory factory;
    double[] baseSamples;

    @BeforeEach
    void setUp() {
        factory = SimpleNoteFactory.getInstance();
        baseSamples = new double[] { 0.5, -0.25, 0.0, 0.125 };
    }

    @Test
    void testNumHarmonicsOne_noChange() {
        NoteSynthesizer decorated = new NoteSynthesizer() {
            @Override
            public double[] synthesize(Note note, int tempo, double volume) {
                return baseSamples.clone();
            }
        };

        HarmonicsSynthesizer hs = new HarmonicsSynthesizer(decorated, 1);
        var pitch = NotePitch.of(PitchClass.A, 4);
        Note note = factory.createNote(pitch, NoteValue.QUARTER);

        double[] out = hs.synthesize(note, 120, 1.0);

        assertArrayEquals(baseSamples, out, 1e-9);
    }

    @Test
    void testHarmonicsAdded_whenNumGreaterThanOne() {
        double[] zeros = new double[] { 0.0, 0.0, 0.0, 0.0 };
        NoteSynthesizer decorated = new NoteSynthesizer() {
            @Override
            public double[] synthesize(Note note, int tempo, double volume) {
                return zeros.clone();
            }
        };

        HarmonicsSynthesizer hs = new HarmonicsSynthesizer(decorated, 3);
        var pitch = NotePitch.of(PitchClass.C, 4);
        Note note = factory.createNote(pitch, NoteValue.QUARTER);

        double[] out = hs.synthesize(note, 120, 1.0);

        assertEquals(zeros.length, out.length);
        assertTrue(Arrays.stream(out).anyMatch(v -> Math.abs(v) > 1e-9), "The harmonics must modify the samples");
        assertFalse(Arrays.equals(zeros, out));
    }

    @Test
    void testRest_returnsBaseSamples() {
        NoteSynthesizer decorated = new NoteSynthesizer() {
            @Override
            public double[] synthesize(Note note, int tempo, double volume) {
                return baseSamples.clone();
            }
        };

        HarmonicsSynthesizer hs = new HarmonicsSynthesizer(decorated, 5);
        Note rest = factory.createRest(NoteValue.QUARTER);

        double[] out = hs.synthesize(rest, 120, 1.0);

        assertArrayEquals(baseSamples, out, 1e-9);
    }
}