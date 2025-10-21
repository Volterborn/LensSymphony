package fr.univartois.butinfo.lensymphony.model;

import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/**
 * Represents a complete musical piece (Morceau).
 * This class holds the overall tempo and the list of all staves.
 *
 * It implements the Iterator pattern (Iterable<Staff>) to allow
 * iteration over its staves.
 *
 * @author Matheo Maroille and Gauthier De Massary
 * @version 0.1.1
 */
public class Piece implements Iterable<Staff> {

    /**
     * The tempo of the piece, in beats per minute (BPM).
     */
    private final double tempo;

    /**
     * The collection of staves (portées) that make up this piece.
     */
    private final List<Staff> staves;

    /**
     * Creates a new musical Piece.
     *
     * @param tempo The overall tempo (BPM).
     * @param staves The list of staves in the piece. Cannot be null.
     */
    public Piece(double tempo, List<Staff> staves) {
        this.tempo = tempo;
        this.staves = Objects.requireNonNull(staves, "Staves list cannot be null.");
    }

    /**
     * Gets the tempo of the piece.
     *
     * @return The tempo in BPM.
     */
    public double getTempo() {
        return tempo;
    }

    /**
     * Gets a read-only list of staves in the piece.
     *
     * @return An unmodifiable List of Staff objects.
     */
    public List<Staff> getStaves() {
        return List.copyOf(staves);
    }

    /**
     * Returns an iterator over the staves of this piece.
     * (Required by the Iterable<Staff> interface).
     *
     * @return An Iterator<Staff>.
     */
    @Override
    public Iterator<Staff> iterator() {
        return staves.iterator();
    }
}