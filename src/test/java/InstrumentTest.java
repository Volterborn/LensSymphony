package fr.univartois.butinfo.lensymphony.model; // Assure-toi que c'est le bon package

import fr.univartois.butinfo.lensymphony.model.Instrument;
import fr.univartois.butinfo.lensymphony.synthesizer.ADSREnvelopeSynthesizer;
import fr.univartois.butinfo.lensymphony.synthesizer.HarmonicsSynthesizer;
import fr.univartois.butinfo.lensymphony.synthesizer.NoteSynthesizer;
import fr.univartois.butinfo.lensymphony.synthesizer.PureSoundGenerator;
import fr.univartois.butinfo.lensymphony.synthesizer.VibratoSynthesizer;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test class for the {@link Instrument} enum.
 * Verifies the correct association with its NoteSynthesizer.
 */
class InstrumentTest {

    @Test
    @DisplayName("Test that PURE_SOUND instrument is not null")
    void testPureSoundInstrumentExists() {
        assertNotNull(Instrument.PURE_SOUND);
    }

    @Test
    @DisplayName("Test that PURE_SOUND instrument uses the PureSoundGenerator singleton")
    void testPureSoundSynthesizerAssociation() {
        // Arrange
        NoteSynthesizer expectedSynthesizer = PureSoundGenerator.instance;

        // Act
        NoteSynthesizer actualSynthesizer = Instrument.PURE_SOUND.getSynthesizer();

        // Assert
        assertNotNull(actualSynthesizer);
        // Check that it's the exact same instance
        assertSame(expectedSynthesizer, actualSynthesizer, "PURE_SOUND should use the PureSoundGenerator singleton instance.");
    }

    // --- AJOUTS DES NOUVEAUX TESTS POUR LE SPRINT 4 ---

    @Test
    @DisplayName("Test that RICH_SYNTH synthesizer is not null")
    void testRichSynthSynthesizerIsCorrect() {
        NoteSynthesizer synth = Instrument.RICH_SYNTH.getSynthesizer();
        assertNotNull(synth, "RICH_SYNTH synthesizer should not be null.");
        assertTrue(synth instanceof HarmonicsSynthesizer, "RICH_SYNTH should be wrapped in HarmonicsSynthesizer.");
    }

    @Test
    @DisplayName("Test that VIOLIN synthesizer is not null and correctly wrapped")
    void testViolinSynthesizerIsCorrect() {
        NoteSynthesizer synth = Instrument.VIOLIN.getSynthesizer();
        assertNotNull(synth, "VIOLIN synthesizer should not be null.");
        // We check the outermost decorator
        assertTrue(synth instanceof VibratoSynthesizer, "VIOLIN should be wrapped in VibratoSynthesizer.");
    }

    @Test
    @DisplayName("Test that GUITAR synthesizer is not null and correctly wrapped")
    void testGuitarSynthesizerIsCorrect() {
        NoteSynthesizer synth = Instrument.GUITAR.getSynthesizer();
        assertNotNull(synth, "GUITAR synthesizer should not be null.");
        // We check the outermost decorator
        assertTrue(synth instanceof VibratoSynthesizer, "GUITAR should be wrapped in VibratoSynthesizer.");
    }

    @Test
    @DisplayName("Test that PIANO synthesizer is not null and correctly wrapped")
    void testPianoSynthesizerIsCorrect() {
        NoteSynthesizer synth = Instrument.PIANO.getSynthesizer();
        assertNotNull(synth, "PIANO synthesizer should not be null.");
        // We check the outermost decorator
        assertTrue(synth instanceof ADSREnvelopeSynthesizer, "PIANO should be wrapped in ADSREnvelopeSynthesizer.");
    }

    @Test
    @DisplayName("Test that FLUTE synthesizer is not null and correctly wrapped")
    void testFluteSynthesizerIsCorrect() {
        NoteSynthesizer synth = Instrument.FLUTE.getSynthesizer();
        assertNotNull(synth, "FLUTE synthesizer should not be null.");
        // We check the outermost decorator
        assertTrue(synth instanceof VibratoSynthesizer, "FLUTE should be wrapped in VibratoSynthesizer.");
    }
}