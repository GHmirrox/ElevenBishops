/// Made by Mirrox (https://github.com/Mirroxorz)

package org.mirrox;

import java.util.ArrayList;
import java.util.Collections;

public class DeepSearch {
    // TODO
    //<editor-fold desc="Description">
    /// # This class finds an optimal move for side that moves next with use of recursion evaluation of the position
    ///
    /// #### Implemented features:
    /// 1) Recursion evaluation (minimax)
    /// 2) Alpha-beta pruning
    /// 3) Move ordering
    ///
    /// #### Need to implement in future:
    /// 2) Transposition tables
    //</editor-fold>

    //<editor-fold desc="Variables">
    private Board.MoveData bestMove;
    public double bestScoreDiff = -1000;

    private final EvaluationBoard board;
    private final ArrayList<Board.MoveData> moves;

    private static final int maxDepth = 15;
    private static final int maxTimePerLayerUntilPruning = 20000000; //milliseconds.
    private static final int maxLayerTime = 1000000000;

    private final boolean goalSide;
    private int lastCountOfLayers = 0;

    private double lastAlpha;
    private double lastBeta;
    //</editor-fold>

    //<editor-fold desc="Main search logic">
    public DeepSearch(EvaluationBoard board) {
        this.board = board.clone();
        this.goalSide = board.sideToMove;
        moves = board.getPossibleMoves();
    }

    public Board.MoveData findBestMove(){
        long timeToCalc = 0;
        int currentDepth = 1;
        while (timeToCalc < maxLayerTime){
            bestScoreDiff = -1000;
            timeToCalc = timeBestMoveForDepth(currentDepth++);
        }
        lastCountOfLayers = currentDepth;
        return bestMove;
    }

    public long timeBestMoveForDepth(int depth){
        long startTime = System.nanoTime();

        bestMoveForDepth(depth);

        return System.nanoTime() - startTime;
    }

    public void bestMoveForDepth(int depth){

        double alpha = -1000;
        double beta = 1000;

        depth--; // we do 1 step here

        if (moves.isEmpty()){
            return;
        }
        ArrayList<RatedMoveData> ratedMoves = new ArrayList<>();

        for (EvaluationBoard.MoveData move : moves){
            EvaluationBoard.EvaluationMoveState state = board.makeMoveWithEvaluation(move);
            double score = search(depth, false, goalSide, alpha, beta);
            ratedMoves.add(new RatedMoveData(move, score));
            board.undoMove(state);
            if (score > bestScoreDiff){
                bestMove = move;
                bestScoreDiff = score;
            }
            if (alpha < bestScoreDiff)
                alpha = bestScoreDiff;
        }
        // Sort out moveList
        ratedMoves.sort(Collections.reverseOrder());
        for (int i = 0; i < ratedMoves.size(); i++){
            moves.set(i, ratedMoves.get(i).getMove());
        }
    }

    public double search(int remainingDepth, boolean maximizing, boolean goalSide, double alpha, double beta){
        if (remainingDepth == 0){
            return board.difference(goalSide);
        }
        double score = maximizing ? -1000 : 1000;
        ArrayList<Board.MoveData> moves = (remainingDepth == 1) ? board.getPossibleMoves() : board.getMoves();
        for (Board.MoveData move : moves){
            EvaluationBoard.EvaluationMoveState state = board.makeMoveWithEvaluation(move);
            double tempScore = search(remainingDepth-1, !maximizing, goalSide, alpha, beta);
            board.undoMove(state);
            if (maximizing){
                if (tempScore > score)
                    score = tempScore;
                if (score > alpha)
                    alpha = score;
            } else {
                if(tempScore < score)
                    score = tempScore;
                if(score < beta)
                    beta = score;
            }

            if (alpha >= beta)
                break;
        }
        return score;
    }
    //</editor-fold>

    //<editor-fold desc="Other">
    public String depth(){
        return String.format("Depth: %d", lastCountOfLayers-1);
    }
    //</editor-fold>

    //<editor-fold desc="Auxiliary classes">
    public static class RatedMoveData implements Comparable<RatedMoveData>{
        public Board.MoveData move;
        public double rating;
        public RatedMoveData(Board.MoveData move, double rating){
            this.move = move;
            this.rating = rating;
        }
        @Override
        public int compareTo(RatedMoveData other){
            return Double.compare(this.rating, other.rating);
        }
        public Board.MoveData getMove(){
            return move;
        }
    }
    //</editor-fold>
}
