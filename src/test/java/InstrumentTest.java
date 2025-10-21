
import fr.univartois.butinfo.lensymphony.model.Instrument;
import fr.univartois.butinfo.lensymphony.synthesizer.NoteSynthesizer;
import fr.univartois.butinfo.lensymphony.synthesizer.PureSoundGenerator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test class for the {@link Instrument} enum.
 * Verifies the correct association with its NoteSynthesizer.
 */
class InstrumentTest {

    @Test
    @DisplayName("Test that PIANO instrument is not null")
    void testPianoInstrumentExists() {
        assertNotNull(Instrument.PURE_SOUND);
    }

    @Test
    @DisplayName("Test that PIANO instrument uses the PureSoundGenerator singleton")
    void testPianoSynthesizerAssociation() {
        // Arrange
        NoteSynthesizer expectedSynthesizer = PureSoundGenerator.instance;

        // Act
        NoteSynthesizer actualSynthesizer = Instrument.PURE_SOUND.getSynthesizer();

        // Assert
        assertNotNull(actualSynthesizer);
        // Check that it's the exact same instance
        assertSame(expectedSynthesizer, actualSynthesizer);
    }
}