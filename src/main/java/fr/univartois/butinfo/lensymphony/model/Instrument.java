package fr.univartois.butinfo.lensymphony.model;

import fr.univartois.butinfo.lensymphony.synthesizer.NoteSynthesizer;
import fr.univartois.butinfo.lensymphony.synthesizer.PureSoundGenerator;

/**
 * The Instrument enum represents a musical instrument that can be played.
 * Each instrument is associated with a {@link NoteSynthesizer} that produces its sound.
 *
 * @author Gauthier De Massary
 * @version 0.1.0
 */
public enum Instrument {

    /**
     * A default piano instrument using a pure sound generator.
     */
    PIANO(PureSoundGenerator.instance);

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