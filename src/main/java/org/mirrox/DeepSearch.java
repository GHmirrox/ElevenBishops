/// Made by Mirrox (https://github.com/Mirroxorz)

package org.mirrox;

import java.util.ArrayList;

public class DeepSearch {
    // TODO
    //<editor-fold desc="Description">
    /// # This class finds an optimal move for side that moves next with use of recursion evaluation of the position
    ///
    /// #### Implemented features:
    /// 1) Recursion evaluation
    ///
    /// #### Need to implement in future:
    /// 1) Alpha-beta pruning
    /// 2) Transposition tables
    //</editor-fold>

    private Board.MoveData bestMove;
    public double bestScoreDiff = -1000;
    private final EvaluationBoard board;
    private static final int maxDepth = 15;
    private static final int maxTimePerLayerUntilPruning = 2000; //milliseconds.
    private final boolean goalSide;


    public DeepSearch(EvaluationBoard board){
        this.board = board;
        this.goalSide = board.sideToMove;
    }

    public Board.MoveData findBestMove(int depth){

        depth--; // we do 1 step here
        for (EvaluationBoard.MoveData move : board.getPossibleMoves()){
            EvaluationBoard.EvaluationMoveState state = board.makeMoveWithEvaluation(move);
            double score = search(depth, goalSide, goalSide);
            board.undoMove(state);
            if (score > bestScoreDiff){
                bestMove = move;
                bestScoreDiff = score;
            }
        }
        return bestMove;
    }

    public double search(int remainingDepth, boolean side, boolean goalSide){
        if (remainingDepth == 0){
            return board.difference(goalSide);
        }
        double score = side ? -1000 : 1000;

        for (Board.MoveData move : board.getMoves()){
            EvaluationBoard.EvaluationMoveState state = board.makeMoveWithEvaluation(move);
            double tempScore = search(remainingDepth-1, !side, goalSide);
            board.undoMove(state);
            if (side){
                if (tempScore > score)
                    score = tempScore;
            } else if(tempScore < score){
                score = tempScore;
            }
        }
        return score;
    }
}
