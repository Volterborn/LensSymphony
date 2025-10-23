import fr.univartois.butinfo.lensymphony.model.Instrument;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CymbalSynthesizerTest {
    /**
     * Test method to verify that the Cymbal synthesizer exists and is correctly associated with the CYMBAL instrument.
     */
    @Test
    void testCymbalSynthesizerExists() {
        // Just a simple existence test
        assertNotNull(Instrument.CYMBAL);
        assertNotNull(Instrument.CYMBAL.getSynthesizer());
    }

    /**
     * Test method to verify that the Cymbal synthesizer is of the expected type.
     */
    @Test
    void testCymbalSynthesizerType() {
        var synth = Instrument.CYMBAL.getSynthesizer();
        assertNotNull(synth);
        // Assuming CymbalSynthesizer is the expected class
        assertTrue(synth.getClass().getSimpleName().equals("CymbalSynthesizer"), "Cymbal synthesizer should be of type CymbalSynthesizer.");


    }

    /**
     * Test method to verify basic functionality of the Cymbal synthesizer.
     */
    @Test
    void testCymbalSynthesizerFunctionality() {
        var synth = Instrument.CYMBAL.getSynthesizer();
        assertNotNull(synth);
    }
}
