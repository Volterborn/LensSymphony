package fr.univartois.butinfo.lensymphony.model;

import java.util.List;

/**
 * Represents a complete musical piece (Morceau).
 * This class is a data container (POJO) that holds the
 * overall tempo and the list of all staves in the piece.
 *
 * @author Matheo Maroille and Gauthier De Massary
 * @version 0.1.0
 */
public class Piece {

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
     * @param staves The list of staves in the piece.
     */
    public Piece(double tempo, List<Staff> staves) {
        this.tempo = tempo;
        this.staves = staves;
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
     * Gets the list of staves in the piece.
     *
     * @return A List of Staff objects.
     */
    public List<Staff> getStaves() {
        return staves;
    }
}