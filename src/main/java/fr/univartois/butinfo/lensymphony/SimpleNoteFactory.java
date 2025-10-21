/**
 * LenSymphony - A simple music synthesizer library developed in Lens, France.
 * Copyright (c) 2025 Romain Wallon - Université d'Artois.
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to
 * deal in the Software without restriction, including without limitation the
 * rights to use, copy, modify, merge, publish, distribute, sublicense, and/or
 * sell copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in
 * all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT.
 * IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM,
 * DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR
 * OTHERWISE, ARISING FROM, OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE
 * USE OR OTHER DEALINGS IN THE SOFTWARE.
 */


package fr.univartois.butinfo.lensymphony;

import fr.univartois.butinfo.lensymphony.notes.*;

import java.util.List;

public class SimpleNoteFactory implements AbstractNoteFactory {

    /**
     * The unique private instance of the factory.
     */
    private static final SimpleNoteFactory INSTANCE = new SimpleNoteFactory();

    /**
     * Private constructor to prevent direct instantiation
     * from outside (new SimpleNoteFactory()).
     */
    private SimpleNoteFactory() {
        super();
    }

    /**
     * Public static method to retrieve the single instance of the factory.
     * @return The unique instance of SimpleNoteFactory.
     */
    public static SimpleNoteFactory getInstance() {
        return INSTANCE;
    }

    /**
     * Creates a music note instance.
     * Calls the constructor of the NoteMusic class.
     */
    @Override
    public Note createNote(NotePitch pitch, NoteValue value) {
        return new NoteMusic(pitch, value);
    }

    /**
     * Creates a rest (silence) instance.
     * Calls the constructor of the Rest class.
     */
    @Override
    public Note createRest(NoteValue value) {
        return new Rest(value);
    }

    @Override
    public Note createDottedNote(Note note) {
        return new NoteDoted(note);
    }

    @Override
    public Note createFermataOn(Note note) { return new Fermata(note);}

    @Override
    public Note createTiedNotes(List<Note> notes) { return new TiedNotes(notes); }
}
