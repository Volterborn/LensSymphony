package fr.univartois.butinfo.lensymphony.model;

import fr.univartois.butinfo.lensymphony.synthesizer.*;

/**
 * The Instrument enum represents a musical instrument that can be played.
 * Each instrument is associated with a {@link NoteSynthesizer} that produces its sound.
 *
 * @author Damien Chirez
 * @author Gauthier De Massary (pour les ajouts du Sprint 4)
 * @author Matheo Maroille
 * @author Alexy Ringard
 * @version 0.1.0
 */
public enum Instrument {

    /**
     * A default piano instrument using a pure sound generator.
     */
    PURE_SOUND(PureSoundGenerator.instance),

    /**
     * AJOUT : A rich synthesizer instrument using 20 harmonics.
     * It decorates the PureSoundGenerator with the HarmonicsSynthesizer.
     */
    RICH_SYNTH(new HarmonicsSynthesizer(PureSoundGenerator.instance, 20)),

    /**
     * VIOLIN:
     * 1. 10 Harmonics
     * 2. ADSR (a=0.1, d=0.2, s=0.7, r=0.3)
     * 3. Vibrato (p=0.01, v=5)
     */
    VIOLIN(
            new VibratoSynthesizer(
                    new ADSREnvelopeSynthesizer(
                            new HarmonicsSynthesizer(
                                    PureSoundGenerator.instance,
                                    10),
                            0.1, 0.2, 0.7, 0.3),
                    0.01, 5.0)
    ),

    /**
     * GUITAR (Electric):
     * 1. Complex Harmonics (n=8, h(i)=i, a(i,t)=1.5/i)
     * 2. ADSR (a=0.008, d=0.05, s=0.2, r=2.5)
     * 3. Vibrato (p=0.02, v=3)
     */
    GUITAR(
            new VibratoSynthesizer(
                    new ADSREnvelopeSynthesizer(
                            new ComplexHarmonicsSynthesizer(
                                    PureSoundGenerator.instance,
                                    8,
                                    i -> i,
                                    (i, t) -> 1.5 / i),
                            0.008, 0.05, 0.2, 2.5),
                    0.02, 3.0)
    ),

    /**
     * PIANO:
     * 1. Complex Harmonics (n=10, h(i)=i, a(i,t)=exp(-2it)/i)
     * 2. ADSR (a=0.01, d=0.3, s=0.2, r=0.5)
     */
    PIANO(
            new ADSREnvelopeSynthesizer(
                    new ComplexHarmonicsSynthesizer(
                            PureSoundGenerator.instance,
                            10,
                            i -> i,
                            (i, t) -> Math.exp(-2.0 * i * t) / i),
                    0.01, 0.3, 0.2, 0.5)
    ),

    /**
     * FLUTE:
     * 1. Complex Harmonics (n=5, h(i)=2i-1, a(i,t)=1/3^(i-1))
     * 2. ADSR (a=0.09, d=0.0, s=1.0, r=0.3)
     * 3. Noise (b=0.003)
     * 4. Vibrato (p=0.01, v=5)
     */
    FLUTE(
            new VibratoSynthesizer(
                    new NoiseSynthesizer(
                            new ADSREnvelopeSynthesizer(
                                    new ComplexHarmonicsSynthesizer(
                                            PureSoundGenerator.instance,
                                            5,
                                            i -> 2 * i - 1,
                                            (i, t) -> 1.0 / Math.pow(3, i - 1)),
                                    0.09, 0.0, 1.0, 0.3),
                            0.003),
                    0.01, 5.0)
    ),

    CYMBAL(CymbalSynthesizer.getInstance()),

    /**
     * A triangle synthesizer.
     * Uses the TriangleSynthesizer singleton.
     */
    TRIANGLE(TriangleSynthesizer.getInstance()),

    /**
     * A snare drum synthesizer.
     * Uses the SnareDrumSynthesizer singleton.
     */
    SNARE_DRUM(SnareDrumSynthesizer.getInstance()),

    /**
     * A bass drum synthesizer.
     * Uses the BassDrumSynthesizer singleton.
     */
    BASS_DRUM(BassDrumSynthesizer.getInstance()),

    /**
     * A xylophone synthesizer.
     * Uses the XylophoneSynthesizer singleton.
     */
    XYLOPHONE(XylophoneSynthesizer.getInstance()),

    TIMPANI(TimpaniSynthesizer.getInstance());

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
     * Finds an Instrument by its name (case-insensitive).
     * If the name is null, empty, or not found, it returns a default instrument (PIANO).
     * This method is crucial for parsing the -v/--voice command-line option.
     *
     * @param name The name of the instrument to find (e.g., "PIANO", "flute").
     * @return The corresponding Instrument enum, or PIANO as a default.
     */
    public static Instrument findByName(String name) {
        Instrument defaultInstrument = Instrument.PIANO;

        if (name == null || name.trim().isEmpty()) {
            return defaultInstrument;
        }

        String nameUpper = name.trim().toUpperCase();

        try {
            return Instrument.valueOf(nameUpper);
        } catch (IllegalArgumentException e) {
            System.err.println(
                    "Warning: The instrument '" + name + "' is not recognized."
                            + " Using default instrument (PIANO).");
            return defaultInstrument;
        }
    }

    /**
     * Returns the note synthesizer for this instrument.
     * @return The note synthesizer.
     */
    public NoteSynthesizer getSynthesizer() {
        return synthesizer;
    }
}