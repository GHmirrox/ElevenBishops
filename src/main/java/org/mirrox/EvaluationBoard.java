/// Made by Mirrox (https://github.com/Mirroxorz)

package org.mirrox;

public class EvaluationBoard extends Board{
    // TODO
    //<editor-fold desc="Description">
    /// # This class evaluates the current board state for each side
    ///
    /// #### List of implemented evaluations:
    /// 1) Values of the pieces (in pawns)
    /// 2) Positional values for each piece (in pawns)
    ///
    /// #### What else can be added in future:
    /// 1) Values of controlled fields
    /// 2) Pawn structure
    /// 3) King safety
    //</editor-fold>

    //<editor-fold desc="Different values needed for evaluation">
    double totalWhiteValues = 39;
    double totalBlackValues = 39;

    byte stageValue = 24;
    //</editor-fold>

    //<editor-fold desc="position values boards">
    //<editor-fold desc="pawn">
    public static final int[][] pawnValues = {
            {0, 0, 0, 0, 0, 0, 0, 0},
            {50, 50, 50, 50, 50, 50, 50, 50},
            {10, 10, 20, 30, 30, 20, 10, 10},
            {5, 5, 10, 25, 25, 10, 5, 5},
            {0, 0, 0, 20, 20, 0, 0, 0},
            {5, -5, -10, 0, 0, -10, -5, 5},
            {5, 10, 10, -20, -20, 10, 10, 5},
            {0, 0, 0, 0, 0, 0, 0, 0}
    };
    //</editor-fold>

    //<editor-fold desc="knight">
    public static final int[][] knightValues = {
            {-50, -40, -30, -30, -30, -30, -40, -50},
            {-40, -20, 0, 0, 0, 0, -20, -40},
            {-30, 0, 10, 15, 15, 10, 0, -30},
            {-30, 5, 15, 20, 20, 15, 5, -30},
            {-30, 0, 15, 20, 20, 15, 0, -30},
            {-30, 5, 10, 15, 15, 10, 5, -30},
            {-40, -20, 0, 5, 5, 0, -20, -40},
            {-50, -40, -30, -30, -30, -30, -40, -50}
    };
    //</editor-fold>

    //<editor-fold desc="bishop">
    public static final int[][] bishopValues = {
            {-20, -10, -10, -10, -10, -10, -10, -20},
            {-10, 0, 0, 0, 0, 0, 0, -10},
            {-10, 0, 5, 10, 10, 5, 0, -10},
            {-10, 5, 5, 10, 10, 5, 5, -10},
            {-10, 0, 10, 10, 10, 10, 0, -10},
            {-10, 10, 10, 10, 10, 10, 10, -10},
            {-10, 5, 0, 0, 0, 0, 5, -10},
            {-20, -10, -10, -10, -10, -10, -10, -20}
    };
    //</editor-fold>

    //<editor-fold desc="rook">
    public static final int[][] rookValues = {
            {0, 0, 0, 0, 0, 0, 0, 0},
            {5, 10, 10, 10, 10, 10, 10, 5},
            {-5, 0, 0, 0, 0, 0, 0, -5},
            {-5, 0, 0, 0, 0, 0, 0, -5},
            {-5, 0, 0, 0, 0, 0, 0, -5},
            {-5, 0, 0, 0, 0, 0, 0, -5},
            {-5, 0, 0, 0, 0, 0, 0, -5},
            {0, 0, 0, 5, 5, 0, 0, 0}
    };
    //</editor-fold>

    //<editor-fold desc="queen">
    public static final int[][] queenValues = {
            {-20, -10, -10, -5, -5, -10, -10, -20},
            {-10, 0, 0, 0, 0, 0, 0, -10},
            {-10, 0, 5, 5, 5, 5, 0, -10},
            {-5, 0, 5, 5, 5, 5, 0, -5},
            {0, 0, 5, 5, 5, 5, 0, -5},
            {-10, 5, 5, 5, 5, 5, 0, -10},
            {-10, 0, 5, 0, 0, 0, 0, -10},
            {-20, -10, -10, -5, -5, -10, -10, -20}
    };
    //</editor-fold>

    //<editor-fold desc="king start, mid">
    public static final int[][] kingStartMidValues = {
            {-30, -40, -40, -50, -50, -40, -40, -30},
            {-30, -40, -40, -50, -50, -40, -40, -30},
            {-30, -40, -40, -50, -50, -40, -40, -30},
            {-30, -40, -40, -50, -50, -40, -40, -30},
            {-20, -30, -30, -40, -40, -30, -30, -20},
            {-10, -20, -20, -20, -20, -20, -20, -10},
            {20, 20, 0, 0, 0, 0, 20, 20},
            {20, 30, 10, 0, 0, 10, 30, 20}
    };
    //</editor-fold>

    //<editor-fold desc="king end">
    public static final int[][] kingEndValues = {
            {-50, -40, -30, -20, -20, -30, -40, -50},
            {-30, -20, -10, 0, 0, -10, -20, -30},
            {-30, -10, 20, 30, 30, 20, -10, -30},
            {-30, -10, 30, 40, 40, 30, -10, -30},
            {-30, -10, 30, 40, 40, 30, -10, -30},
            {-30, -10, 20, 30, 30, 20, -10, -30},
            {-30, -30, 0, 0, 0, 0, -30, -30},
            {-50, -30, -30, -30, -30, -30, -30, -50}
    };
    //</editor-fold>
    //</editor-fold>

    //<editor-fold desc="initialisers">
    // DONE
    public EvaluationBoard(){
        reevaluate();
    }

    // DONE
    public EvaluationBoard(int test){
        super(test);
        reevaluate();
        reevaluateStage();
        findKingPositions();
    }

    @Override
    public EvaluationBoard clone(){
        return (EvaluationBoard) super.clone();
    }
    //</editor-fold>

    //<editor-fold desc="evaluating methods">
    // counts all values for pieces on the board
    // DONE
    public void reevaluate(){
        totalBlackValues = 0;
        totalWhiteValues = 0;
        for (char[] row : super.board){
            for (char piece : row){
                if (piece <= 'Z') {
                    totalWhiteValues += evaluatePiece(piece);
                }
                else
                    totalBlackValues += evaluatePiece(piece);
            }
        }
        for (int y = 0; y < 8; y++){
            for (int x = 0; x < 8; x++){
                if (board[y][x] <= 'Z')
                    totalWhiteValues += evaluatePositionOfPiece(board[y][x], x, y);
                else
                    totalBlackValues += evaluatePositionOfPiece(board[y][x], x, y);
            }
        }
    }

    // DONE
    public static byte evaluatePiece(char piece){
        if (piece <= 'Z'){
            piece += ' ';
        }
        if (piece == 'p')
            return (byte) 1;
        else if (piece == 'r')
            return (byte)  5;
        else if (piece == 'b' || piece == 'n')
            return (byte)  3;
        else if (piece == 'q')
            return (byte)  9;
        else if (piece == 'k')
            return (byte) 127;
        else
            return (byte)  0;
    }

    // DONE
    public void reevaluateStage(){
        stageValue = 0;
        for (char[] row : board){
            for (char piece : row){
                if (piece <= 'Z')
                    piece += ' ';
                if (piece == 'n')
                    stageValue++;
                else if (piece == 'b')
                    stageValue++;
                else if (piece == 'r')
                    stageValue += 2;
                else if (piece == 'q')
                    stageValue += 4;
            }
        }
    }

    // DONE
    public double evaluatePositionOfPiece(char piece, int x, int y){
        if (piece <= 'Z'){
            piece += ' ';
        }
        else
            y = 7-y;
        double positionalValue = switch (piece) {
            case 'p' -> pawnValues[y][x];
            case 'n' -> knightValues[y][x];
            case 'b' -> bishopValues[y][x];
            case 'r' -> rookValues[y][x];
            case 'q' -> queenValues[y][x];
            case 'k' -> ((double) stageValue / 24) * kingStartMidValues[y][x] +
                    ((24 - ((double) stageValue)) / 24) * kingEndValues[y][x];
            default -> 0;
        };
        return positionalValue / 100;
    }
    //</editor-fold>

    //<editor-fold desc="Overriding methods from original board class">
    // DONE
    // reeval is different for take, promotion, castling
    public EvaluationMoveState makeMoveWithEvaluation(MoveData move){
        double prevWhiteValue = totalWhiteValues;
        double prevBlackValue = totalBlackValues;
        int prevStageValue = stageValue;
        byte prevWhiteKingPos = whiteKingPos;
        byte prevBlackKingPos = blackKingPos;

        int xFrom = move.xFrom;
        int yFrom = move.yFrom;
        int xTo = move.xTo;
        int yTo = move.yTo;
        int moveCode = move.moveCode;

        // move
        if (sideToMove){
            totalWhiteValues -= evaluatePositionOfPiece(board[yFrom][xFrom], xFrom, yFrom);
            totalWhiteValues += evaluatePositionOfPiece(board[yFrom][xFrom], xTo, yTo);
        }
        else {
            totalBlackValues -= evaluatePositionOfPiece(board[yFrom][xFrom], xFrom, yFrom);
            totalBlackValues += evaluatePositionOfPiece(board[yFrom][xFrom], xTo, yTo);
        }

        // take
        if (moveCode == -2 || moveCode == -22 || moveCode == -32 || moveCode == 22){
            if (sideToMove){
                totalBlackValues -= evaluatePiece(board[yTo][xTo]);
                totalBlackValues -= evaluatePositionOfPiece(board[yTo][xTo], xTo, yTo);
            } else {
                totalWhiteValues -= evaluatePiece(board[yTo][xTo]);
                totalWhiteValues -= evaluatePositionOfPiece(board[yTo][xTo], xTo, yTo);
            }
            stageValue -= pieceStageValue(board[yTo][xTo]);
        }

        // promotion
        if (moveCode == 21 || moveCode == 22){
            if (sideToMove)
                totalWhiteValues += 8;
            else
                totalBlackValues += 8;
        }

        //castle
        if (7 < moveCode && moveCode < 21){
            if (sideToMove)
                totalWhiteValues += 0.05;
            else
                totalBlackValues += 0.05;
        }
        // en passant
        if (moveCode == 23){
            if (sideToMove) {
                totalBlackValues--;
                totalBlackValues -= evaluatePositionOfPiece('p', xTo, yFrom);
            } else {
                totalWhiteValues--;
                totalWhiteValues -= evaluatePositionOfPiece('p', xTo, yFrom);
            }
        }

        // making a move
        return new EvaluationMoveState(super.makeMove(move),
                prevWhiteValue, prevBlackValue, prevStageValue);
    }

    public static byte pieceStageValue(char piece){
        if (piece <= 'Z')
            piece += ' ';
        if (piece == 'n')
            return 1;
        else if (piece == 'b')
            return 1;
        else if (piece == 'r')
            return 2;
        else if (piece == 'q')
            return 4;
        else
            return 0;
    }

    // DONE
    public void undoMove(EvaluationMoveState moveState){
        super.undoMove(moveState.moveState);
        totalWhiteValues = moveState.totalWhiteValues;
        totalBlackValues = moveState.totalBlackValues;
        stageValue = (byte) moveState.stageValue;
    }

    // DONE
    @Override
    public boolean moveN(int moveNumber){
        if (moveNumber == getPossibleMoves().size())
            return false;
        if (getPossibleMoves().isEmpty())
            return false;
        else {
            MoveData move = getPossibleMoves().get(moveNumber);
            makeMoveWithEvaluation(move);
            return true;
        }
    }

    // DONE
    // Overrides move state class from the board class
    public static class EvaluationMoveState{
        double totalBlackValues;
        double totalWhiteValues;
        int stageValue;


        MoveState moveState;
        public EvaluationMoveState(MoveState moveState,
                                   double totalWhiteValues, double totalBlackValues,
                                   int stageValue){
            this.moveState = moveState;
            this.totalBlackValues = totalBlackValues;
            this.totalWhiteValues = totalWhiteValues;
            this.stageValue = stageValue;
        }
    }
    //</editor-fold>

    //<editor-fold desc="hooks">
    // DONE
    public double whiteQuotient(){
        return totalWhiteValues;
    }

    // DONE
    public double blackQuotient(){
        return totalBlackValues;
    }
    // DONE
    public double difference(boolean side){
        /*
        if side = true returns the advantage of the white side
        otherwise returns the advantage of the black side
         */
        return side ? (totalWhiteValues - totalBlackValues) : (totalBlackValues - totalWhiteValues);
    }
    //</editor-fold>
}
