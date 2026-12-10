/// Made by Mirrox (https://github.com/Mirroxorz)

package org.mirrox;

import java.util.ArrayList;
import java.util.Map;

public class Board implements Cloneable{
    // TODO
    //<editor-fold desc="Description">
    /// # This class consists of the game board, stores its state and has functions to find moves in current state.
    /// Each move of class MoveData stores 5 values corresponding to starting position (x and y), finishing position
    /// of the piece (x and y) and special code (helps to make moves like promotion en passant and castling)
    ///
    /// Here is a full list of special codes: (-1: simple move, -2: take, 0-7: x coordinate
    ///  of last pawn move for en passant, 9 - 20: castling (%8 gives you final position of the king), 21: promotion
    ///  (only to the queen for now), 22: promotion with take, -21: rook move (for the king evaluation), -22: rook take
    /// 23: en passant, -31: king move (like for rook), -32: king take)
    ///
    /// #### Implemented features:
    /// 1) Nice looking print function
    /// 2) Finding all moves possible
    /// 3) Make a move function
    /// 4) Undo move function
    ///
    /// #### Need to implement in future:
    /// 1) Calculating moves with better speed
    /// 2) Making a move faster
    /// 3) Undoing a move faster.
    ///
    /// *everything that will be implemented in future is going to be made in a separate class FastBoard.
    //</editor-fold>

    //<editor-fold desc="Variables">
    //<editor-fold desc="Defaut board">
    char[][] board = {
            {'r', 'n', 'b', 'q', 'k', 'b', 'n', 'r'}, // 0
            {'p', 'p', 'p', 'p', 'p', 'p', 'p', 'p'}, // 1
            {'.', '.', '.', '.', '.', '.', '.', '.'}, // 2
            {'.', '.', '.', '.', '.', '.', '.', '.'}, // 3
            {'.', '.', '.', '.', '.', '.', '.', '.'}, // 4
            {'.', '.', '.', '.', '.', '.', '.', '.'}, // 5
            {'P', 'P', 'P', 'P', 'P', 'P', 'P', 'P'}, // 6
            {'R', 'N', 'B', 'Q', 'K', 'B', 'N', 'R'}  // 7
            //0    1    2    3    4    5    6    7
    };
    //</editor-fold>

    boolean canCastle70 = true;
    boolean canCastle77 = true;
    boolean canCastle00 = true;
    boolean canCastle07 = true;

    byte whiteKingPos = 60;
    byte blackKingPos = 4;

    int moves = 0;

    char boardState = 'n'; // n - game not ended, s - stalemate / draw, w - white won, b - black won

    byte enPassant = -1;

    boolean sideToMove = true; //true - white to move, false - black to move

    //out constants
    String theme = "Default";

    //<editor-fold desc="colors">
    public static final String ANSI_BROWN_BACKGROUND = "\u001B[48;2;110;50;15m";
    public static final String ANSI_WHITE_BACKGROUND = "\u001B[48;2;235;220;210m";
    public static final String ANSI_LIGHT_GREEN_BACKGROUND = "\u001B[48;2;121;143;90m";
    public static final String ANSI_GREENY_WHITE_BACKGROUND = "\u001B[48;2;228;229;204m";
    public static final String ANSI_BLACK = "\u001B[30m";
    public static final String ANSI_WHITE = "\u001B[0m";
    //</editor-fold>
    // piece emojis
    //<editor-fold desc="white emojis">
    public static final String WHITE_KING = "♔";
    public static final String WHITE_QUEEN = "♕";
    public static final String WHITE_ROOK = "♖";
    public static final String WHITE_BISHOP = "♗";
    public static final String WHITE_KNIGHT = "♘";
    public static final String WHITE_PAWN = "♙";
    //</editor-fold>

    //<editor-fold desc="black emojis">
    public static final String BLACK_KING = "♚";
    public static final String BLACK_QUEEN = "♛";
    public static final String BLACK_ROOK = "♜";
    public static final String BLACK_BISHOP = "♝";
    public static final String BLACK_KNIGHT = "♞";
    public static final String BLACK_PAWN = "♟";
    //</editor-fold>

    //<editor-fold desc="STRING_PIECES">
    public static final Map<Character,String> STRING_PIECES = Map.ofEntries(
            Map.entry('K', WHITE_KING), Map.entry('k', BLACK_KING),
            Map.entry('Q', WHITE_QUEEN), Map.entry('q', BLACK_QUEEN),
            Map.entry('R', WHITE_ROOK), Map.entry('r', BLACK_ROOK),
            Map.entry('B', WHITE_BISHOP), Map.entry('b', BLACK_BISHOP),
            Map.entry('N', WHITE_KNIGHT), Map.entry('n', BLACK_KNIGHT),
            Map.entry('P', WHITE_PAWN), Map.entry('p', BLACK_PAWN),
            Map.entry('.', " ")
    );
    //</editor-fold>

    public static final String[] ALPHABET = {"a", "b", "c", "d", "e", "f", "g", "h"};

    //<editor-fold desc="Special signs">
    public static final Map<Byte,String> SPECIAL_SIGNS = Map.ofEntries(
            Map.entry((byte) -2, "✖"), Map.entry((byte) -22, "✖"), Map.entry((byte) -32, "✖"),
            Map.entry((byte) 9, "↔"), Map.entry((byte) 13, "↔"),
            Map.entry((byte) 16, "↔"), Map.entry((byte) 20, "↔"),
            Map.entry((byte) 21, WHITE_QUEEN), Map.entry((byte) 22, WHITE_QUEEN)
    );
    //</editor-fold>
    //</editor-fold>

    //<editor-fold desc="Initializers">
    // DONE
    public Board(){    }

    // DONE
    public Board(int test) {
        switch (test){
            case (1):
                board = new char[][]{
                        {'.', '.', '.', '.', '.', 'r', 'r', '.'}, // 0
                        {'.', '.', '.', '.', '.', 'P', '.', '.'}, // 1
                        {'.', '.', '.', '.', '.', '.', '.', '.'}, // 2
                        {'.', '.', '.', '.', '.', '.', '.', '.'}, // 3
                        {'.', '.', '.', '.', '.', '.', '.', '.'}, // 4
                        {'.', '.', '.', '.', '.', '.', '.', '.'}, // 5
                        {'.', '.', '.', 'P', '.', '.', '.', '.'}, // 6
                        {'.', '.', '.', '.', '.', '.', '.', '.'}  // 7
                        //0    1    2    3    4    5    6    7
                };
            case (2):
                board = new char[][]{
                        {'r', '.', '.', '.', 'k', '.', 'P', 'r'}, // 0
                        {'.', '.', '.', '.', '.', '.', '.', '.'}, // 1
                        {'.', '.', '.', '.', '.', '.', '.', '.'}, // 2
                        {'.', '.', '.', '.', '.', '.', '.', '.'}, // 3
                        {'.', '.', '.', '.', '.', '.', 'P', 'Q'}, // 4
                        {'.', '.', '.', '.', '.', '.', '.', '.'}, // 5
                        {'.', '.', '.', 'P', '.', '.', '.', '.'}, // 6
                        {'.', '.', '.', '.', '.', '.', '.', '.'}  // 7
                        //0    1    2    3    4    5    6    7
                };
        }
        findKingPositions();
    }

    public void setTheme(String theme){
        this.theme = theme;
    }

    // made so i can safely do things
    @Override
    public Board clone(){
        try {
            return (Board) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }
    //</editor-fold>

    //<editor-fold desc="Functions that find all moves">
    // DONE
    // gets moves for all pieces on the board
    public ArrayList<MoveData> getMoves() {
        ArrayList<MoveData> moves = new ArrayList<>(); //4 elements resolve to: from_x, from_y, to_x, to_y
        for (byte xy = 0; xy < 64; xy++) {
            byte moveX = (byte) (xy % 8);
            byte moveY = (byte) (xy / 8);
            char pieceToMove = board[moveY][moveX];
            if (pieceToMove != '.') moves.addAll(getMovesForPiece(pieceToMove, moveX, moveY));
        }
        return moves;
    }

    // DONE
    // gets moves for piece at (x, y)
    private ArrayList<MoveData> getMoves(int x, int y){
        return getMovesForPiece(board[y][x], (byte) x, (byte) y);
    }

    // DONE
    // unfinished
    private ArrayList<MoveData> getMovesForPiece(char piece, byte x, byte y) {
        ArrayList<MoveData> moves = new ArrayList<>();
        if (sideToMove && piece <= 'Z') {
            if (piece == 'P') {
                moves.addAll(getWhitePawnMoves(x, y));
            } else if (piece == 'R') {
                moves.addAll(getRookMoves(x, y));
            } else if (piece == 'B') {
                moves.addAll(getBishopMoves(x, y));
            } else if (piece == 'N') {
                moves.addAll(getKnightMoves(x, y));
            } else if (piece == 'Q') {
                moves.addAll(getQueenMoves(x, y));
            } else {
                moves.addAll(getKingMoves(x, y));
            }
        } else if (!sideToMove && 'a' <= piece) {
            if (piece == 'p') {
                moves.addAll(getBlackPawnMoves(x, y));
            } else if (piece == 'r') {
                moves.addAll(getRookMoves(x, y));
            } else if (piece == 'b') {
                moves.addAll(getBishopMoves(x, y));
            } else if (piece == 'n') {
                moves.addAll(getKnightMoves(x, y));
            } else if (piece == 'q') {
                moves.addAll(getQueenMoves(x, y));
            } else {
                moves.addAll(getKingMoves(x, y));
            }
        }
        return moves;
    }

    // DONE (i think so)
    public ArrayList<MoveData> getPossibleMoves(){
        // Checking if each move is able to leave
        ArrayList<MoveData> moves = getMoves();
        ArrayList<MoveData> possibleMoves = new ArrayList<>();
        for (MoveData move : moves){
            if (canMakeAMove(move)){
                possibleMoves.add(move);
            }
        }

        // Change board state if white can't make any moves.
        if (possibleMoves.isEmpty()){
            if (sideToMove){
                if (isSquareSafe(whiteKingPos % 8, whiteKingPos / 8, false))
                    boardState = 's';
                else
                    boardState = 'b';
            } else {
                if (isSquareSafe(blackKingPos % 8, blackKingPos / 8, true))
                    boardState = 's';
                else
                    boardState = 'w';
            }
        }

        return possibleMoves;
    }
    //</editor-fold>

    //<editor-fold desc="Booleans for calculations">
    // DONE
    // checks if the mentioned square contains a hostile piece (doesn't work with empty squares)
    private boolean isOpponent(int x, int y) {
        return (board[y][x] != '.' && ('a' < board[y][x] == sideToMove));
    }

    // DONE
    // checks if mentioned square is under attack
    private boolean isSquareSafe(int x, int y, boolean byWhite) {
        // pawn
        char pawn = byWhite ? 'P' : 'p';
        int pawnY = byWhite ? y + 1 : y - 1;
        for (int dx = -1; dx <= 1; dx += 2) {
            if (inBoard(x + dx, pawnY) && board[pawnY][x + dx] == pawn)
                return false;
        }

        // knight
        char knight = byWhite ? 'N' : 'n';
        int[][] knightOffsets = {{1, 2}, {2, 1}, {-1, 2}, {-2, 1}, {1, -2}, {2, -1}, {-1, -2}, {-2, -1}};
        for (int[] offset : knightOffsets) {
            int toX = x + offset[0];
            int toY = y + offset[1];
            if (inBoard(toX, toY) && board[toY][toX] == knight)
                return false;
        }

        // king
        char king = byWhite ? 'K' : 'k';
        for (int dx = -1; dx <= 1; dx++) {
            for (int dy = -1; dy <= 1; dy++) {
                if ((dx != 0 || dy != 0) && inBoard(x + dx, y + dy) && board[y + dy][x + dx] == king)
                    return false;
            }
        }

        // rooks, bishops and queens
        char rook = byWhite ? 'R' : 'r';
        char bishop = byWhite ? 'B' : 'b';
        char queen = byWhite ? 'Q' : 'q';
        int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}, {1, 1}, {1, -1}, {-1, 1}, {-1, -1}};
        for (int[] dir : directions) {
            boolean diagonal = dir[0] != 0 && dir[1] != 0;
            int toX = x + dir[0];
            int toY = y + dir[1];
            while (inBoard(toX, toY)) {
                char piece = board[toY][toX];
                if (piece != '.') {
                    if (piece == queen || piece == (diagonal ? bishop : rook))
                        return false;
                    break;
                }
                toX += dir[0];
                toY += dir[1];
            }
        }
        return true;
    }

    // DONE
    // checks if mentioned square is on the board
    private static boolean inBoard(int x, int y) {
        return 0 <= x && x <= 7 && 0 <= y && y <= 7;
    }

    // DONE
    protected void findKingPositions(){
        for (byte i = 0; i < 64; i++){
            char piece = board[i / 8][i % 8];
            if (piece == 'k')
                blackKingPos = i;
            else if(piece == 'K')
                whiteKingPos = i;
        }
    }

    // DONE
    // Checks if move is possible
    private boolean canMakeAMove(MoveData move){
        MoveState state = makeMove(move);
        boolean res = false;
        int kingPos = !sideToMove ? whiteKingPos : blackKingPos;
        if (isSquareSafe(kingPos % 8, kingPos / 8, sideToMove))
            res = true;
        undoMove(state);
        return res;
    }
    //</editor-fold>

    //<editor-fold desc="Functions that find moves possible for each piece">
    //
    // returns all moves possible for pawn that stands on (x, y)
    private ArrayList<MoveData> getWhitePawnMoves(byte x, byte y) {
        ArrayList<MoveData> pawnMoves = new ArrayList<>();
        // normal move and double move
        if (y > 0 && board[y - 1][x] == '.') {
            if (y == 1)
                pawnMoves.add(new MoveData(x, y, x, 0, 21));
            else if (y == 6 && board[y - 2][x] == '.') {
                pawnMoves.add(new MoveData(x, y, x, y - 2, x));
                pawnMoves.add(new MoveData(x, y, x, y - 1, -1));
            }
            else
                pawnMoves.add(new MoveData(x, y, x, y - 1, -1));
        }
        // take
        if (y > 0 && x - 1 >= 0 && isOpponent(x - 1, y - 1)) {
            if (y == 1)
                pawnMoves.add(new MoveData(x, y, x - 1, 0, 22));
            else
                pawnMoves.add(new MoveData(x, y, x - 1, y - 1, -2));
        }
        if (y > 0 && x + 1 <= 7 && isOpponent(x + 1, y - 1)) {
            if (y == 1)
                pawnMoves.add(new MoveData(x, y, x + 1, 0, 22));
            else
                pawnMoves.add(new MoveData(x, y, x + 1, y - 1, -2));
        }

        // en passant
        if (y == 3 && enPassant != -1 && Math.abs(x - enPassant) == 1) {
            pawnMoves.add(new MoveData(x, y, enPassant, 2, 23));
        }
        return pawnMoves;
    }

    //
    // same as for white, but everything is inverted
    private ArrayList<MoveData> getBlackPawnMoves(byte x, byte y) {
        ArrayList<MoveData> pawnMoves = new ArrayList<>();
        // normal moves

        if (y < 7 && board[y + 1][x] == '.') {
            if (y == 6)
                pawnMoves.add(new MoveData(x, y, x, y + 1, 21));
            else if (y == 1 && board[y + 2][x] == '.') {
                pawnMoves.add(new MoveData(x, y, x, y + 2, x));
                pawnMoves.add(new MoveData(x, y, x, y + 1, -1));
            }
            else
                pawnMoves.add(new MoveData(x, y, x, y + 1, -1));
        }
        // take
        if (y < 7 && x - 1 >= 0 && isOpponent(x - 1, y + 1)) {
            if (y == 6)
                pawnMoves.add(new MoveData(x, y, x - 1, y + 1, 22));
            else
                pawnMoves.add(new MoveData(x, y, x - 1, y + 1, -2));

        }
        if (y < 7 && x + 1 <= 7 && isOpponent(x + 1, y + 1)) {
            if (y == 6)
                pawnMoves.add(new MoveData(x, y, x + 1, y + 1, 22));
            else
                pawnMoves.add(new MoveData(x, y, x + 1, y + 1, -2));
        }

        if (y == 4 && enPassant != -1 && Math.abs(x - enPassant) == 1) {
            pawnMoves.add(new MoveData(x, y, enPassant, 5, 23));
        }
        return pawnMoves;
    }

    //
    // FIXME: rewrite the thing to look nice
    // calculates all moves possible for rook
    private ArrayList<MoveData> getRookMoves(byte x, byte y) {
        ArrayList<MoveData> rookMoves = new ArrayList<>();
        for (int yOffset = 1; y + yOffset <= 7; yOffset++) {
            if (board[y + yOffset][x] == '.')
                rookMoves.add(new MoveData(x, y, x, y + yOffset, -21));
            else {
                if (isOpponent(x, y + yOffset))
                    rookMoves.add(new MoveData(x, y, x, y + yOffset, -22));
                break;
            }
        }
        for (int yOffset = -1; y + yOffset >= 0; yOffset--) {
            if (board[y + yOffset][x] == '.')
                rookMoves.add(new MoveData(x, y, x, (byte) (y + yOffset), -21));
            else {
                if (isOpponent(x, y + yOffset))
                    rookMoves.add(new MoveData(x, y, x, (byte) (y + yOffset), -22));
                break;
            }
        }
        for (int xOffset = 1; x + xOffset <= 7; xOffset++) {
            if (board[y][x + xOffset] == '.')
                rookMoves.add(new MoveData(x, y, x + xOffset, y, -21));
            else {
                if (isOpponent(x + xOffset, y))
                    rookMoves.add(new MoveData(x, y, x + xOffset, y, -22));
                break;
            }
        }
        for (int xOffset = -1; x + xOffset >= 0; xOffset--) {
            if (board[y][x + xOffset] == '.')
                rookMoves.add(new MoveData(x, y, x + xOffset, y, -21));
            else {
                if (isOpponent(x + xOffset, y))
                    rookMoves.add(new MoveData(x, y, x + xOffset, y, -22));
                break;
            }
        }
        return rookMoves;
    }

    // DONE
    // FIXME: rewrite the thing to look nice
    // calculates all moves possible for bishop
    private ArrayList<MoveData> getBishopMoves(byte x, byte y) {
        ArrayList<MoveData> bishopMoves = new ArrayList<>();
        for (int xOffset = 1, yOffset = 1; x + xOffset <= 7 && y + yOffset <= 7; xOffset++, yOffset++) {
            if (board[y + yOffset][x + xOffset] == '.')
                bishopMoves.add(new MoveData(x, y, x + xOffset, y + yOffset, -1));
            else {
                if (isOpponent(x + xOffset, y + yOffset))
                    bishopMoves.add(new MoveData(x, y, x + xOffset, y + yOffset, -2));
                break;
            }
        }
        for (int xOffset = 1, yOffset = -1; x + xOffset <= 7 && y + yOffset >= 0; xOffset++, yOffset--) {
            if (board[y + yOffset][x + xOffset] == '.')
                bishopMoves.add(new MoveData(x, y, x + xOffset, y + yOffset, -1));
            else {
                if (isOpponent(x + xOffset, y + yOffset))
                    bishopMoves.add(new MoveData(x, y, x + xOffset, y + yOffset, -2));
                break;
            }
        }
        for (int xOffset = -1, yOffset = 1; x + xOffset >= 0 && y + yOffset <= 7; xOffset--, yOffset++) {
            if (board[y + yOffset][x + xOffset] == '.')
                bishopMoves.add(new MoveData(x, y, x + xOffset, y + yOffset, -1));
            else {
                if (isOpponent(x + xOffset, y + yOffset))
                    bishopMoves.add(new MoveData(x, y, x + xOffset, y + yOffset, -2));
                break;
            }
        }
        for (int xOffset = -1, yOffset = -1; x + xOffset >= 0 && y + yOffset >= 0; xOffset--, yOffset--) {
            if (board[y + yOffset][x + xOffset] == '.')
                bishopMoves.add(new MoveData(x, y, x + xOffset, y + yOffset, -1));
            else {
                if (isOpponent(x + xOffset, y + yOffset))
                    bishopMoves.add(new MoveData(x, y, x + xOffset, y + yOffset, -2));
                break;
            }
        }
        return bishopMoves;
    }

    // DONE
    // calculates all moves possible for knight
    private ArrayList<MoveData> getKnightMoves(byte x, byte y) {
        ArrayList<MoveData> knightMoves = new ArrayList<>();
        int[][] offsetList = {{1, 2}, {2, 1}, {-1, 2}, {-2, 1}, {1, -2}, {2, -1}, {-1, -2}, {-2, -1}};
        for (int[] offset : offsetList) {
            byte toX = (byte) (x + offset[0]);
            byte toY = (byte) (y + offset[1]);
            if (0 <= toY && toY <= 7 && 0 <= toX && toX <= 7) {
                if (board[toY][toX] == '.')
                    knightMoves.add(new MoveData(x, y, toX, toY, -1));
                else if (isOpponent(toX, toY))
                    knightMoves.add(new MoveData(x, y, toX, toY, -2));
            }
        }
        return knightMoves;
    }

    // FIXME: rewrite the thing to look nice
    // DONE
    // calculates all moves possible for queen (combines moves for rook and bishop)
    private ArrayList<MoveData> getQueenMoves(byte x, byte y) {
        ArrayList<MoveData> queenMoves = new ArrayList<>();
        for (int yOffset = 1; y + yOffset <= 7; yOffset++) {
            if (board[y + yOffset][x] == '.')
                queenMoves.add(new MoveData(x, y, x, y + yOffset, -1));
            else {
                if (isOpponent(x, y + yOffset))
                    queenMoves.add(new MoveData(x, y, x, y + yOffset, -2));
                break;
            }
        }
        for (int yOffset = -1; y + yOffset >= 0; yOffset--) {
            if (board[y + yOffset][x] == '.')
                queenMoves.add(new MoveData(x, y, x, y + yOffset, -1));
            else {
                if (isOpponent(x, y + yOffset))
                    queenMoves.add(new MoveData(x, y, x, y + yOffset, -2));
                break;
            }
        }
        for (int xOffset = 1; x + xOffset <= 7; xOffset++) {
            if (board[y][x + xOffset] == '.')
                queenMoves.add(new MoveData(x, y, x + xOffset, y, -1));
            else {
                if (isOpponent(x + xOffset, y))
                    queenMoves.add(new MoveData(x, y, x + xOffset, y, -2));
                break;
            }
        }
        for (int xOffset = -1; x + xOffset >= 0; xOffset--) {
            if (board[y][x + xOffset] == '.')
                queenMoves.add(new MoveData(x, y, x + xOffset, y, -1));
            else {
                if (isOpponent(x + xOffset, y))
                    queenMoves.add(new MoveData(x, y, x + xOffset, y, -2));
                break;
            }
        }
        for (int xOffset = 1, yOffset = 1; x + xOffset <= 7 && y + yOffset <= 7; xOffset++, yOffset++) {
            if (board[y + yOffset][x + xOffset] == '.')
                queenMoves.add(new MoveData(x, y, x + xOffset, y + yOffset, -1));
            else {
                if (isOpponent(x + xOffset, y + yOffset))
                    queenMoves.add(new MoveData(x, y, x + xOffset, y + yOffset, -2));
                break;
            }
        }
        for (int xOffset = 1, yOffset = -1; x + xOffset <= 7 && y + yOffset >= 0; xOffset++, yOffset--) {
            if (board[y + yOffset][x + xOffset] == '.')
                queenMoves.add(new MoveData(x, y, x + xOffset, y + yOffset, -1));
            else {
                if (isOpponent(x + xOffset, y + yOffset))
                    queenMoves.add(new MoveData(x, y, x + xOffset, y + yOffset, -2));
                break;
            }
        }
        for (int xOffset = -1, yOffset = 1; x + xOffset >= 0 && y + yOffset <= 7; xOffset--, yOffset++) {
            if (board[y + yOffset][x + xOffset] == '.')
                queenMoves.add(new MoveData(x, y, x + xOffset, y + yOffset, -1));
            else {
                if (isOpponent(x + xOffset, y + yOffset))
                    queenMoves.add(new MoveData(x, y, (byte) (x + xOffset), (byte) (y + yOffset), -2));
                break;
            }
        }
        for (int xOffset = -1, yOffset = -1; x + xOffset >= 0 && y + yOffset >= 0; xOffset--, yOffset--) {
            if (board[y + yOffset][x + xOffset] == '.')
                queenMoves.add(new MoveData(x, y, x + xOffset, y + yOffset, -1));
            else {
                if (isOpponent(x + xOffset, y + yOffset))
                    queenMoves.add(new MoveData(x, y, x + xOffset, y + yOffset, -2));
                break;
            }
        }
        return queenMoves;
    }

    // DONE
    // calculates all moves possible for king
    private ArrayList<MoveData> getKingMoves(byte x, byte y) {
        ArrayList<MoveData> kingMoves = new ArrayList<>();
        for (int xOffset = -1; xOffset <= 1; xOffset++) {
            if (x + xOffset < 0 || x + xOffset > 7)
                continue;
            for (int yOffset = -1; yOffset <= 1; yOffset++) {
                if (y + yOffset < 0 || y + yOffset > 7)
                    continue;
                if (xOffset != 0 || yOffset != 0) {
                    if (board[y + yOffset][x + xOffset] == '.')
                        kingMoves.add(new MoveData(x, y, x + xOffset, y + yOffset, -31));
                    else if (isOpponent(x + xOffset, y + yOffset))
                        kingMoves.add(new MoveData(x, y,  x + xOffset, y + yOffset, -32));
                }
            }
        }
        byte homeY = (byte) (sideToMove ? 7 : 0);
        if (x == 4 && y == homeY && board[y][x] == (sideToMove ? 'K' : 'k')
                && isSquareSafe(x, y, !sideToMove)) {
            char rook = sideToMove ? 'R' : 'r';
            byte codeBase = (byte) (sideToMove ? 7 : 14);
            boolean canbyte = sideToMove ? canCastle77 : canCastle07;
            boolean canLong = sideToMove ? canCastle70 : canCastle00;

            // byte: king e -> g, rook h -> f
            if (canbyte && board[homeY][7] == rook
                    && board[homeY][5] == '.' && board[homeY][6] == '.'
                    && isSquareSafe(5, homeY, !sideToMove)
                    && isSquareSafe(6, homeY, !sideToMove)) {
                kingMoves.add(new MoveData(x, y, 6, homeY, codeBase + 6));
            }
            // long: king e -> c, rook a -> d
            if (canLong && board[homeY][0] == rook
                    && board[homeY][1] == '.' && board[homeY][2] == '.' && board[homeY][3] == '.'
                    && isSquareSafe(3, homeY, !sideToMove)
                    && isSquareSafe(2, homeY, !sideToMove)) {
                kingMoves.add(new MoveData(x, y, 2, homeY, codeBase + 2));
            }
        }
        return kingMoves;
    }
    //</editor-fold>

    //<editor-fold desc="Move and undo move">
    // DONE
    // to test
    public MoveState makeMove(MoveData moveData) {
        // all codes: -1, -2, (0 - 7), 9, 13, 16, 20, 21, 22, -21, -22, 22, -31, -32
        //      done: -1, -2, (0 - 7), 9, 13, 16, 20, 21, 22, -21, -22, 22, -31, -32

        int yTo = moveData.yTo;
        int xTo = moveData.xTo;
        int xFrom = moveData.xFrom;
        int yFrom = moveData.yFrom;
        int moveCode = moveData.moveCode;

        MoveState moveState = new MoveState(moveData,
                canCastle70, canCastle77, canCastle00, canCastle07,
                enPassant, board[yTo][xTo], whiteKingPos, blackKingPos);

        if (moveCode != -1 && moveCode != -2){
            // en passant
            if (0 <= moveCode && moveCode <= 7)
                enPassant = (byte) moveCode;
            else {
                enPassant = -1;
                // castling
                if (7 <= moveCode && moveCode <= 20) {
                    int startRookPos = ((moveCode % 7) == 2) ? 0 : 7;
                    int finalRookPos = ((moveCode % 7) == 2) ? 3 : 5;
                    board[yTo][finalRookPos] = board[yFrom][startRookPos];
                    board[yFrom][startRookPos] = '.';
                    if (sideToMove){
                        whiteKingPos = (byte) (xTo + 8*yTo);
                    } else {
                        blackKingPos = (byte) (xTo + 8*yTo);
                    }
                }
                // promotion
                if (moveCode == 21 || moveCode == 22){
                    board[yFrom][xFrom] = (board[yFrom][xFrom] == 'p') ? 'q' : 'Q';
                }
                // justify castling
                // for rooks
                if (moveCode == -21 || moveCode == -22){
                    if (yFrom == 0){
                        if (xFrom == 0) canCastle70 = false;
                        else if (xFrom == 7) canCastle77 = false;
                    }
                    else if (yFrom == 7){
                        if (xFrom == 0) canCastle00 = false;
                        else if (xFrom == 7) canCastle07 =false;
                    }
                }
                // for king
                if (moveCode == -31 || moveCode == -32){
                    boolean side = board[yFrom][xFrom] != 'k';
                    if (side){
                        canCastle07 = false;
                        canCastle00 = false;
                    }
                    else{
                        canCastle70 = false;
                        canCastle77 = false;
                    }
                    byte kingPos = (byte) (xTo + 8 * yTo);
                    if (sideToMove){
                        whiteKingPos = kingPos;
                    } else {
                        blackKingPos = kingPos;
                    }
                }
                // use en passant
                if (moveCode == 23)
                    board[yFrom][xTo] = '.';
            }
        } else {
            enPassant = -1;
        }
        board[yTo][xTo] = board[yFrom][xFrom];
        board[yFrom][xFrom] = '.';
        sideToMove = !sideToMove;
        moves++;
        return moveState;
    }

    // DONE
    // makes a move by its positional number
    public boolean moveN(int moveNumber){
        ArrayList<MoveData> moves = getPossibleMoves();
        if (moves.isEmpty())
            return false;

        if (moveNumber == moves.size())
            return false;
        else {
            MoveData move = moves.get(moveNumber);
            makeMove(move);
            return true;
        }
    }

    // DONE
    public void undoMove(MoveState moveState){
        board[moveState.moveData.yFrom][moveState.moveData.xFrom] = board[moveState.moveData.yTo][moveState.moveData.xTo];
        board[moveState.moveData.yTo][moveState.moveData.xTo] = moveState.pieceTaken;
        canCastle00 = moveState.canCastle00;
        canCastle07 = moveState.canCastle07;
        canCastle70 = moveState.canCastle70;
        canCastle77 = moveState.canCastle77;
        enPassant = moveState.enPassant;
        whiteKingPos = moveState.whiteKingPos;
        blackKingPos = moveState.blackKingPos;
        int moveCode = moveState.moveData.moveCode;
        // return back castling
        if (8 <= moveCode && moveCode <= 20){
            int startRookPos = ((moveCode % 7) == 2) ? 0 : 7;
            int finalRookPos = ((moveCode % 7) == 2) ? 3 : 5;
            board[moveState.moveData.yTo][startRookPos] = board[moveState.moveData.yTo][finalRookPos];
            board[moveState.moveData.yTo][finalRookPos] = '.';
        }
        // promotion
        if (moveCode == 21 || moveCode == 22){
            board[moveState.moveData.yFrom][moveState.moveData.xFrom] = (sideToMove) ? 'p' : 'P';
        }
        // en passant
        if (moveCode == 23){
            board[moveState.moveData.yFrom][moveState.moveData.xTo] = (sideToMove) ? 'P' : 'p';
        }
        sideToMove = !sideToMove;
        moves--;
    }
    //</editor-fold>

    //<editor-fold desc="Printers">
    // DONE
    // lets you print the board
    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append("   a  b  c  d  e  f  g  h\n");
        String whiteBg = "";
        String blackBg = "";
        if (theme.equals("Default")){
            whiteBg = ANSI_WHITE_BACKGROUND;
            blackBg = ANSI_BROWN_BACKGROUND;
        } else if (theme.equals("Chess.com")){
            whiteBg = ANSI_GREENY_WHITE_BACKGROUND;
            blackBg = ANSI_LIGHT_GREEN_BACKGROUND;
        }

        for (int y = 0; y < 8; y++){
            sb.append(8 - y).append(" ");
            for (int x = 0; x < 8; x++){
                char piece = board[y][x];
                String bgColor = (x % 2 == y % 2) ? blackBg : whiteBg;
                sb.append(ANSI_BLACK).append(bgColor).append(" ").append(STRING_PIECES.get(piece)).append(" ");
            }
            sb.append(ANSI_WHITE).append(" ").append(8 - y).append("\n");
        }
        sb.append("   a  b  c  d  e  f  g  h\n");
        return sb.toString();
    }

    // DONE
    // lets you print moves you can make.
    public String stringMoves(){
        ArrayList<MoveData> moves = getPossibleMoves();
        StringBuilder sb = new StringBuilder("\n");
        if (!moves.isEmpty()){
            sb.append("Possible moves:\n");
            for (int number = 0; number < moves.size(); number++){
                MoveData move = moves.get(number);
                char piece = board[move.yFrom][move.xFrom];
                String from = ALPHABET[move.xFrom] + (8 - move.yFrom);
                String to = ALPHABET[move.xTo] + (8 - move.yTo);
                String sign = SPECIAL_SIGNS.getOrDefault(move.moveCode, "");
                // 1) ♙ a1 -> a2
                sb.append(number+1).append(") ").append(STRING_PIECES.get(piece)).append(" ").append(from).append(" -> ");
                sb.append(to).append(" ").append(sign).append("\n");
            }
        } else {
            sb.append(boardState());
        }
        sb.append(getMoves().size()+1).append(") quit\n");
        return sb.toString();
    }

    // DONE
    private String boardState(){
        if (boardState == 'w'){
            return "White won!";
        } else if(boardState == 'b'){
            return "Black won!";
        } else if(boardState == 's'){
            return "Stalemate";
        } else {
            return "Game is not finished";
        }
    }
    //</editor-fold>

    //<editor-fold desc="Auxiliary classes">
    // DONE
    // Class contains info about move that was made (needed for undo move function)
    public static class MoveState{
        MoveData moveData;

        private final boolean canCastle70;
        private final boolean canCastle77;
        private final boolean canCastle00;
        private final boolean canCastle07;

        private final byte enPassant;
        private final char pieceTaken;

        private final byte whiteKingPos;
        private final byte blackKingPos;

        private MoveState(MoveData moveData,
                         boolean canCastle70, boolean canCastle77,
                         boolean canCastle00, boolean canCastle07,
                         byte enPassant, char pieceTaken,
                         byte whiteKingPos, byte blackKingPos){
            this.moveData = moveData;
            this.canCastle00 = canCastle00;
            this.canCastle70 = canCastle70;
            this.canCastle07 = canCastle07;
            this.canCastle77 = canCastle77;
            this.enPassant = enPassant;
            this.pieceTaken = pieceTaken;
            this.whiteKingPos = whiteKingPos;
            this.blackKingPos = blackKingPos;
        }
    }

    // Class of move data
    // DONE
    public static class MoveData{
        public final byte xFrom;
        public final byte yFrom;
        public final byte xTo;
        public final byte yTo;
        public final byte moveCode;
        public MoveData(int xFrom, int yFrom, int xTo, int yTo, int moveCode){
            this.xFrom = (byte) xFrom;
            this.yFrom = (byte) yFrom;
            this.xTo = (byte) xTo;
            this.yTo = (byte) yTo;
            this.moveCode = (byte) moveCode;
        }
    }
    //</editor-fold>
}
