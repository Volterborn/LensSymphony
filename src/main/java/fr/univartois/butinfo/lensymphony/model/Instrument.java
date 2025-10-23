package fr.univartois.butinfo.lensymphony.model;

import fr.univartois.butinfo.lensymphony.synthesizer.HarmonicsSynthesizer;
import fr.univartois.butinfo.lensymphony.synthesizer.NoteSynthesizer;
import fr.univartois.butinfo.lensymphony.synthesizer.PureSoundGenerator;
import fr.univartois.butinfo.lensymphony.synthesizer.TriangleSynthesizer;

import fr.univartois.butinfo.lensymphony.synthesizer.ADSREnvelopeSynthesizer;
import fr.univartois.butinfo.lensymphony.synthesizer.ComplexHarmonicsSynthesizer;
import fr.univartois.butinfo.lensymphony.synthesizer.NoiseSynthesizer;
import fr.univartois.butinfo.lensymphony.synthesizer.VibratoSynthesizer;

/**
 * The Instrument enum represents a musical instrument that can be played.
 * Each instrument is associated with a {@link NoteSynthesizer} that produces its sound.
 *
 * @author Damien Chirez
 * @author Gauthier De Massary (pour les ajouts du Sprint 4)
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

    // --- AJOUTS DU SPRINT 4 ---

    /**
     * VIOLIN:
     * 1. 10 Harmonics
     * 2. ADSR (a=0.1, d=0.2, s=0.7, r=0.3)
     * 3. Vibrato (p=0.01, v=5)
     */
    VIOLIN(
            new VibratoSynthesizer( // 3. Vibrato
                    new ADSREnvelopeSynthesizer( // 2. ADSR
                            new HarmonicsSynthesizer( // 1. Harmonics
                                    PureSoundGenerator.instance,
                                    10), // 10 harmonics
                            0.1, 0.2, 0.7, 0.3), // a, d, s, r
                    0.01, 5.0) // p, v
    ),

    /**
     * GUITAR (Electric):
     * 1. Complex Harmonics (n=8, h(i)=i, a(i,t)=1.5/i)
     * 2. ADSR (a=0.008, d=0.05, s=0.2, r=2.5)
     * 3. Vibrato (p=0.02, v=3)
     */
    GUITAR(
            new VibratoSynthesizer( // 3. Vibrato
                    new ADSREnvelopeSynthesizer( // 2. ADSR
                            new ComplexHarmonicsSynthesizer( // 1. Complex Harmonics
                                    PureSoundGenerator.instance, // Base
                                    8, // n=8
                                    (i) -> i, // h(i) = i
                                    (i, t) -> 1.5 / i), // a(i,t) = 1.5 / i
                            0.008, 0.05, 0.2, 2.5), // a, d, s, r
                    0.02, 3.0) // p, v
    ),

    /**
     * PIANO:
     * 1. Complex Harmonics (n=10, h(i)=i, a(i,t)=exp(-2it)/i)
     * 2. ADSR (a=0.01, d=0.3, s=0.2, r=0.5)
     */
    PIANO(
            new ADSREnvelopeSynthesizer( // 2. ADSR
                    new ComplexHarmonicsSynthesizer( // 1. Complex Harmonics
                            PureSoundGenerator.instance, // Base
                            10, // n=10
                            (i) -> i, // h(i) = i
                            (i, t) -> Math.exp(-2.0 * i * t) / i), // a(i,t) = exp(-2*i*t) / i
                    0.01, 0.3, 0.2, 0.5) // a, d, s, r
    ),

    /**
     * FLUTE:
     * 1. Complex Harmonics (n=5, h(i)=2i-1, a(i,t)=1/3^(i-1))
     * 2. ADSR (a=0.09, d=0.0, s=1.0, r=0.3)
     * 3. Noise (b=0.003)
     * 4. Vibrato (p=0.01, v=5)
     */
    FLUTE(
            new VibratoSynthesizer( // 4. Vibrato
                    new NoiseSynthesizer( // 3. Noise
                            new ADSREnvelopeSynthesizer( // 2. ADSR
                                    new ComplexHarmonicsSynthesizer( // 1. Complex Harmonics
                                            PureSoundGenerator.instance, // Base
                                            5, // n=5
                                            (i) -> 2 * i - 1, // h(i) = 2i - 1 (odd)
                                            (i, t) -> 1.0 / Math.pow(3, i - 1)), // a(i,t)
                                    0.09, 0.0, 1.0, 0.3), // a, d, s, r
                            0.003), // b (noise)
                    0.01, 5.0) // p, v
    ),

    /**
     * A triangle synthesizer.
     * Uses the TriangleSynthesizer singleton.
     */
    TRIANGLE(TriangleSynthesizer.getInstance()); // <-- On utilise getInstance()

    // --- FIN DES AJOUTS ---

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