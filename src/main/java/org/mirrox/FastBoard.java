/// Made by Mirrox (https://github.com/Mirroxorz)

package org.mirrox;

public class FastBoard {
    /// # The main idea of this class is to do same thing normal board does but in a faster and more efficient way:
    /// List of things that will (probably) differ from original Board class:
    /// - everything is stored in a compact and efficient way (like board is going to be a list of pieces with their coordinates
    /// and maybe even relative coordinates).
    /// - Moves for sliding pieces will be calculated using something like magic bitboards or some kind of fast way (i want to
    /// invent something myself)
    /// - list of possible moves will be kept all the time, move and undo move will change the list of moves so we don't
    /// have to recalculate all the moves from the start. In most cases it will probably be the most efficient way.
    public FastBoard(){    }

    public FastBoard(int test){}
}
