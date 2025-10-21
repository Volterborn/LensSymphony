import fr.univartois.butinfo.lensymphony.synthesizer.PureSoundGenerator;
import fr.univartois.butinfo.lensymphony.synthesizer.NoteSynthesizer;
import fr.univartois.butinfo.lensymphony.notes.Note;
import fr.univartois.butinfo.lensymphony.notes.NoteMusic;
import fr.univartois.butinfo.lensymphony.notes.NotePitch;
import fr.univartois.butinfo.lensymphony.notes.NoteValue;
import fr.univartois.butinfo.lensymphony.notes.PitchClass;
import fr.univartois.butinfo.lensymphony.notes.Rest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test class for the {@link PureSoundGenerator} singleton.
 * Verifies the singleton pattern and the synthesize method.
 */
class PureSoundGeneratorTest {

    private final int tempo = 120;
    private final double volume = 1.0;

    @Test
    @DisplayName("Test that the singleton instance is not null")
    void testSingletonInstanceNotNull() {
        assertNotNull(PureSoundGenerator.instance);
    }

    @Test
    @DisplayName("Test that multiple calls return the same singleton instance")
    void testSingletonUniqueness() {
        NoteSynthesizer instance1 = PureSoundGenerator.instance;
        NoteSynthesizer instance2 = PureSoundGenerator.instance;
        // Use assertSame to check for object identity (same memory address)
        assertSame(instance1, instance2);
    }

    @Test
    @DisplayName("Test synthesize returns silence for a Rest")
    void testSynthesizeRest() {
        // Arrange
        Note rest = new Rest(NoteValue.QUARTER); // 500ms at 120bpm
        int expectedSamples = (int) ((rest.getDuration(tempo) / 1000.0) * NoteSynthesizer.SAMPLE_RATE);

        // Act
        double[] samples = PureSoundGenerator.instance.synthesize(rest, tempo, volume);

        // Assert
        assertEquals(expectedSamples, samples.length);
        // Check that all samples are 0.0 (silence)
        assertTrue(Arrays.stream(samples).allMatch(s -> s == 0.0));
    }

    @Test
    @DisplayName("Test synthesize returns sound for a NoteMusic")
    void testSynthesizeNoteMusic() {
        // Arrange
        NotePitch pitch = NotePitch.of(PitchClass.A, 4); // 440 Hz
        Note note = new NoteMusic(pitch, NoteValue.QUARTER); // 500ms at 120bpm
        int expectedSamples = (int) ((note.getDuration(tempo) / 1000.0) * NoteSynthesizer.SAMPLE_RATE);

        // Act
        double[] samples = PureSoundGenerator.instance.synthesize(note, tempo, volume);

        // Assert
        assertEquals(expectedSamples, samples.length);
        // Check that at least one sample is not 0.0 (sound is produced)
        assertTrue(Arrays.stream(samples).anyMatch(s -> s != 0.0));
    }
}