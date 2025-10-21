import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

import fr.univartois.butinfo.lensymphony.model.Piece;
import fr.univartois.butinfo.lensymphony.model.Staff;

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
        assertSame(staves, piece.getStaves());
        assertTrue(piece.getStaves().isEmpty());
    }

    @Test
    void testGetStavesReferenceMutable() {
        var staves = new ArrayList<Staff>();
        staves.add(null);
        var piece = new Piece(90.0, staves);
        assertSame(staves, piece.getStaves());
        assertEquals(1, piece.getStaves().size());
    }

    @Test
    void testNullStavesAllowed() {
        var piece = new Piece(100.0, null);
        assertNull(piece.getStaves());
    }
}
