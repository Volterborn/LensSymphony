package fr.univartois.butinfo.lensymphony.synthesizer;

import fr.univartois.butinfo.lensymphony.notes.Note;

/**
 * An abstract base class for NoteSynthesizer decorators,
 * as suggested by the project specification[cite: 768].
 *
 * This class implements the Decorator pattern by holding a reference
 * to another NoteSynthesizer and delegating the synthesize call to it.
 * Concrete decorators will extend this class to add functionality.
 *
 * @author Matheo maroille
 * @version 0.1.0
 */
public abstract class AbstractNoteSynthesizerDecorator implements NoteSynthesizer {

    /**
     * The NoteSynthesizer instance being decorated.
     */
    protected final NoteSynthesizer decoratedSynthesizer;

    /**
     * Creates a new decorator.
     *
     * @param decoratedSynthesizer The NoteSynthesizer to decorate.
     */
    protected AbstractNoteSynthesizerDecorator(NoteSynthesizer decoratedSynthesizer) {
        this.decoratedSynthesizer = decoratedSynthesizer;
    }

    /**
     * Delegates the synthesis task to the decorated synthesizer.
     * Concrete decorators will override this method to modify the behavior.
     *
     * @param note The note to synthesize.
     * @param tempo The tempo in beats per minute (BPM).
     * @param volume The volume level (0.0 to 1.0).
     * @return The synthesized sound samples from the decorated instance.
     */
    @Override
    public double[] synthesize(Note note, int tempo, double volume) {
        return decoratedSynthesizer.synthesize(note, tempo, volume);
    }
}