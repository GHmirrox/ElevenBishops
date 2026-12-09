/// Made by Mirrox (https://github.com/Mirroxorz)

package org.mirrox;

import org.mirrox.exceptions.BoardAssemblyFail;

import java.util.Arrays;

public class FastBoard {
    /// # The main idea of this class is to do same thing normal board does but in a faster and more efficient way:
    /// List of things that will (probably) differ from original Board class:
    /// - everything is stored in a compact and efficient way (like board is going to be a list of pieces with their coordinates
    /// and maybe even relative coordinates).
    /// - Moves for sliding pieces will be calculated using something like magic bitboards or some kind of fast way (i want to
    /// invent something myself)
    /// - list of possible moves will be kept all the time, move and undo move will change the list of moves so we don't
    /// have to recalculate all the moves from the start. In most cases it will probably be the most efficient way.
    
    // pieces: rook, knight, bishop, queen, king, pawn.
    // 12 lists of piece positions?
    // prob doable

    //<editor-fold desc="Bitboards">
    // All occupied squares
    long whiteOccupiedSquaresBoard = 0x00_00_00_00_00_00_FF_FFL;
    long blackOccupiedSquaresBoard = 0xFF_FF_00_00_00_00_00_00L;

    // Pawns
    long whitePawnsBoard = 0x00_00_00_00_00_00_FF_00L;
    long blackPawnsBoard = 0x00_FF_00_00_00_00_00_00L;

    // Rooks
    long whiteRooksBoard = 0x00_00_00_00_00_00_00_81L;
    long blackRooksBoard = 0x81_00_00_00_00_00_00_00L;

    // Bishops
    long whiteBishopsBoard = 0x00_00_00_00_00_00_00_24L;
    long blackBishopsBoard = 0x24_00_00_00_00_00_00_00L;

    // Queens
    long whiteQueensBoard = 0x00_00_00_00_00_00_00_10L;
    long blackQueensBoard = 0x10_00_00_00_00_00_00_00L;

    // Knights
    long whiteKnightsBoard = 0x00_00_00_00_00_00_00_42L;
    long blackKnightsBoard = 0x42_00_00_00_00_00_00_00L;

    // King positions
    byte whiteKingPosition = 3;
    byte blackKingPosition = 59;
    //</editor-fold>

    // Variables


    // Check if bitboards match
    private boolean validateBoards(){
        long whiteKingBoard = (long) 1<<whiteKingPosition;
        long blackKingBoard = (long) 1<<blackKingPosition;
        if (whiteOccupiedSquaresBoard != (whitePawnsBoard | whiteRooksBoard |
                whiteBishopsBoard | whiteQueensBoard | whiteKnightsBoard | whiteKingBoard)) {
            return false;
        }
        if (blackOccupiedSquaresBoard != (blackPawnsBoard | blackRooksBoard |
                blackBishopsBoard | blackQueensBoard | blackKnightsBoard | blackKingBoard))
            return false;
        return true;
    }

    public FastBoard() throws BoardAssemblyFail{
        if (!validateBoards()){
            throw new BoardAssemblyFail("Bitboards do not match");
        }
    }

    public FastBoard(int test){

        if (!validateBoards()){
            throw new BoardAssemblyFail("Bitboards do not match");
        }
    }

    public class Move{
        byte moveCords;
    }
}
