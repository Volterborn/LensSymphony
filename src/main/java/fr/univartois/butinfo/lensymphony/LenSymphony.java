package fr.univartois.butinfo.lensymphony;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable; // Import requis par Picocli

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

// Imports Picocli (Ticket #35)
import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;

/**
 * The LenSymphony class provides a simple application to synthesize and play music from a
 * MusicXML file.
 *
 * This class is now implemented as a Picocli command to handle CLI arguments.
 * It implements Callable<Integer> which is the standard way to run Picocli commands.
 *
 * @author Romain Wallon
 * @author Matheo Maroille
 * @author Gauthier De Massary
 * @author Damien Chirez
 * @author Alexy Ringard
 * @version 0.2.0 (Sprint 6 CLI)
 */
public final class LenSymphony implements Callable<Integer> {

    /**
     * The note factory used to create notes.
     * This is set to the SimpleNoteFactory singleton.
     * It is no longer static to work with Picocli's instance-based approach.
     */
    private final AbstractNoteFactory noteFactory = SimpleNoteFactory.getInstance();

    /**
     * The MusicXML input file. This is mandatory.
     * Picocli will automatically enforce this (required = true).
     */
    @Option(names = {"-i", "--input"}, required = true, description = "Le fichier MusicXML en entrée.")
    private File inputFile;

    /**
     * The output .wav file path. This is optional.
     * If not provided, no file will be saved.
     */
    @Option(names = {"-o", "--output"}, description = "Le fichier .wav de sortie (optionnel).")
    private File outputFile = null;

    /**
     * Flag to enable real-time playback. This is optional.
     * If not provided, the music will not be played.
     */
    @Option(names = {"-p", "--play"}, description = "Joue la musique en temps réel (optionnel).")
    private boolean playInRealTime = false;

    /**
     * Assigns instruments to specific parts (voices). [cite: 526, 527]
     * This option can be repeated (e.g., -v P1=PIANO -v P2=FLUTE).
     * Picocli uses '=' as the default separator for Map options.
     */
    @Option(names = {"-v", "--voice"}, description = "Assigne un instrument à une voix (ex: -v P1=PIANO).")
    private Map<String, String> voiceAssignments = new HashMap<>();

    /**
     * The main method of the application.
     * This is now a simple launcher for the Picocli command.
     *
     * @param args The command line arguments, which will be parsed by Picocli.
     */
    public static void main(String[] args) {
        int exitCode = new CommandLine(new LenSymphony()).execute(args);
        System.exit(exitCode);
    }

    /**
     * The main business logic of the application.
     * This method is called by Picocli after parsing the arguments.
     * It contains the logic that was previously in the main() method.
     *
     * @return 0 on success, 1 on failure.
     * @throws Exception If any error occurs during parsing or synthesis.
     */
    @Override
    public Integer call() throws Exception {

        System.out.println("Reading file: " + inputFile.getAbsolutePath());

        SAXParserFactory factory = SAXParserFactory.newInstance();
        SAXParser saxParser = factory.newSAXParser();
        MusicXMLSaxParser handler = new MusicXMLSaxParser(noteFactory);
        saxParser.parse(inputFile, handler);

        int tempo = handler.getTempo();
        Map<String, List<Note>> parts = handler.getParts();
        List<Staff> staves = new ArrayList<>();

        System.out.println("Assigning instruments...");
        for (Map.Entry<String, List<Note>> part : parts.entrySet()) {
            String partId = part.getKey();
            List<Note> notesOfStaff = part.getValue();
            String instrumentName = voiceAssignments.get(partId);
            Instrument assignedInstrument = Instrument.findByName(instrumentName);
            if (instrumentName != null) {
                System.out.println("  - Voice '" + partId + "' assigned to: " + assignedInstrument.name());
            } else {
                System.out.println("  - Voice '" + partId + "' (not specified) assigned by default to: " + assignedInstrument.name());
            }

            Staff staff = new Staff(assignedInstrument);
            for (Note note : notesOfStaff) {
                staff.addNote(note);
            }
            staves.add(staff);
        }


        Piece piece = new Piece(tempo, staves);
        List<MusicSynthesizer> voices = new ArrayList<>();
        for (Staff staff : piece) {
            MusicSynthesizer oneVoice = new SimpleMusicSynthesizer((int) piece.getTempo(), staff, staff.getInstrument().getSynthesizer());
            voices.add(oneVoice);
        }

        MusicSynthesizer musicSynthetizer = new CompositeMusicSynthesizer(voices);
        System.out.println("Synthesizing...");
        musicSynthetizer.synthesize();
        System.out.println("Synthesis finished.");
        if (playInRealTime) {
            System.out.println("Playing in real time...");
            musicSynthetizer.play();
            System.out.println("Playback finished.");
        }
        if (outputFile != null) {
            String path = outputFile.getAbsolutePath();
            System.out.println("Saving to " + path + "...");
            musicSynthetizer.save(path);
            System.out.println("Save finished.");
        }
        if (!playInRealTime && outputFile == null) {
            System.out.println("Synthesis finished. No action (-p or -o) was requested.");
        }
        return 0;
    }

}
