package fr.univartois.butinfo.lensymphony.model;

import fr.univartois.butinfo.lensymphony.synthesizer.HarmonicsSynthesizer;
import fr.univartois.butinfo.lensymphony.synthesizer.NoteSynthesizer;
import fr.univartois.butinfo.lensymphony.synthesizer.PureSoundGenerator;

/**
 * The Instrument enum represents a musical instrument that can be played.
 * Each instrument is associated with a {@link NoteSynthesizer} that produces its sound.
 *
 * @author Damien Chirez
 * @version 0.1.0
 */
public enum Instrument {

    /**
     * A default piano instrument using a pure sound generator.
     */
    PURE_SOUND(PureSoundGenerator.instance), // <-- CORRECTION : ' ; ' remplacé par ' , '

    /**
     * AJOUT : A rich synthesizer instrument using 20 harmonics.
     * It decorates the PureSoundGenerator with the HarmonicsSynthesizer.
     */
    RICH_SYNTH(new HarmonicsSynthesizer(PureSoundGenerator.instance, 20)); // <-- Le ';' est correct ici

    /**
     * The note synthesizer used by this instrument.
     */
    private final NoteSynthesizer synthesizer;

    /**
     * Creates a new Instrument.
     *
     * @param synthesizer The note synthesizer for this instrument.
     */
    Instrument(NoteSynthesizer synthesizer) {
        this.synthesizer = synthesizer;
    }

    /**
     * Returns the note synthesizer for this instrument.
     *
     * @return The note synthesizer.
     */
    public NoteSynthesizer getSynthesizer() {
        return synthesizer;
    }
}