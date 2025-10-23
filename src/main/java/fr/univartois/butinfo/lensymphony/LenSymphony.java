package fr.univartois.butinfo.lensymphony;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;

import fr.univartois.butinfo.lensymphony.model.Instrument;
import fr.univartois.butinfo.lensymphony.model.Piece;
import fr.univartois.butinfo.lensymphony.model.Staff;
import fr.univartois.butinfo.lensymphony.musicxml.MusicXMLSaxParser;
import fr.univartois.butinfo.lensymphony.notes.AbstractNoteFactory;
import fr.univartois.butinfo.lensymphony.notes.Note;
import fr.univartois.butinfo.lensymphony.synthesizer.MusicSynthesizer;
import fr.univartois.butinfo.lensymphony.synthesizer.SimpleMusicSynthesizer;
import fr.univartois.butinfo.lensymphony.synthesizer.CompositeMusicSynthesizer;

/**
 * The LenSymphony class provides a simple application to synthesize and play music from a
 * MusicXML file.
 * This file must be provided as a command line argument to the application.
 *
 * @author Romain Wallon
 * @version 0.1.1 // (Tu devrais peut-être mettre à jour la version)
 */
public final class LenSymphony {

    /**
     * The note factory used to create notes.
     * This is set to the SimpleNoteFactory singleton.
     */
    private static final AbstractNoteFactory noteFactory = SimpleNoteFactory.getInstance();

    /**
     * Disables instantiation.
     */
    private LenSymphony() {
        throw new AssertionError("No LenSymphony instances for you!");
    }

    /**
     * The main method of the application.
     *
     * @param args The command line arguments, which must contain exactly the path to the
     * MusicXML file to play.
     *
     * @throws Exception If any error occurs.
     */
    public static void main(String[] args) throws Exception {
        if (args.length != 1) {
            throw new IllegalArgumentException("MusicXML file is required as single argument");
        }

        SAXParserFactory factory = SAXParserFactory.newInstance();
        SAXParser saxParser = factory.newSAXParser();
        MusicXMLSaxParser handler = new MusicXMLSaxParser(noteFactory);
        saxParser.parse(new File(args[0]), handler);

        int tempo = handler.getTempo();
        Map<String, List<Note>> parts = handler.getParts();
        List<Staff> staves = new ArrayList<>();

        List<Instrument> instrumentCycle = List.of(
                Instrument.PIANO,
                Instrument.VIOLIN,
                Instrument.FLUTE,
                Instrument.GUITAR,
                Instrument.RICH_SYNTH,
                Instrument.SNARE_DRUM
        );
        int staffIndex = 0;

        for (List<Note> notesOfStaff : parts.values()) {


            Instrument assignedInstrument = instrumentCycle.get(staffIndex % instrumentCycle.size());
            Staff staff = new Staff(assignedInstrument); // LIGNE MODIFIÉE: Utilise un instrument du cycle.

            for (Note note : notesOfStaff) {
                staff.addNote(note);
            }
            staves.add(staff);

            staffIndex++;
        }
        Piece piece = new Piece(tempo, staves);

        List<MusicSynthesizer> voices = new ArrayList<>();


        for (Staff staff : piece) {

            MusicSynthesizer oneVoice = new SimpleMusicSynthesizer(
                    (int) piece.getTempo(),
                    staff,
                    staff.getInstrument().getSynthesizer()
            );
            voices.add(oneVoice);
        }

        MusicSynthesizer musicSynthetizer = new CompositeMusicSynthesizer(voices);
        musicSynthetizer.synthesize();
        musicSynthetizer.play();
    }

}