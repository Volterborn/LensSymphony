
import fr.univartois.butinfo.lensymphony.model.Instrument;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

import fr.univartois.butinfo.lensymphony.model.Piece;
import fr.univartois.butinfo.lensymphony.model.Staff;

/**
 * Unit test class for the {@link Piece} class.
 * Verifies the constructor, getters, and the Iterable<Staff> implementation.
 */
class PieceTest {

    @Test
    void testGetTempo() {
        var piece = new Piece(120.0, Collections.<Staff>emptyList());
        assertEquals(120.0, piece.getTempo(), 1e-9);
    }

    @Test
    void testGetStavesEmpty() {
        var staves = Collections.<Staff>emptyList();
        var piece = new Piece(60.0, staves);
        assertNotNull(piece.getStaves());
        assertNotSame(staves, piece.getStaves());
        assertTrue(piece.getStaves().isEmpty());
    }

    @Test
    void testGetStavesReferenceMutable() {
        var staves = new ArrayList<Staff>();
        staves.add(new Staff(Instrument.PURE_SOUND));
        var piece = new Piece(90.0, staves);

        assertEquals(staves, piece.getStaves());
        assertNotSame(staves, piece.getStaves());
        assertEquals(1, piece.getStaves().size());
    }

    @Test
    void testNullStavesNotAllowed() {
        assertThrows(NullPointerException.class, () -> {
            new Piece(100.0, null);
        });
    }

    @Test
    @DisplayName("Test that the Piece iterator works")
    void testPieceIterator() {
        // Arrange
        Staff staff1 = new Staff(Instrument.PURE_SOUND);
        Staff staff2 = new Staff(Instrument.PURE_SOUND);
        var stavesList = List.of(staff1, staff2);
        var piece = new Piece(120.0, stavesList);

        var iteratedStaves = new ArrayList<Staff>();

        // Act
        for (Staff staff : piece) {
            iteratedStaves.add(staff);
        }

        // Assert
        assertEquals(stavesList, iteratedStaves);
        assertEquals(2, iteratedStaves.size());
    }
}