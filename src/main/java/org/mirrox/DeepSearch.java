/// Made by Mirrox (https://github.com/Mirroxorz)

package org.mirrox;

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
    private static final int maxTimePerLayerUntilPruning = 20000000; //milliseconds.
    private static final int maxLayerTime = 200000000;
    private final boolean goalSide;
    private int lastCountOfLayers = 0;


    public DeepSearch(EvaluationBoard board) {
        this.board = board.clone();
        this.goalSide = board.sideToMove;
    }

    public Board.MoveData findBestMove(){
        long timeToCalc = 0;
        int currentDepth = 1;
        while (timeToCalc < maxLayerTime){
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

        for (EvaluationBoard.MoveData move : board.getPossibleMoves()){
            EvaluationBoard.EvaluationMoveState state = board.makeMoveWithEvaluation(move);
            double score = search(depth, goalSide, goalSide, alpha, beta);
            board.undoMove(state);
            if (score > bestScoreDiff){
                bestMove = move;
                bestScoreDiff = score;
            }
        }
    }

    public double search(int remainingDepth, boolean side, boolean goalSide, double alpha, double beta){
        if (remainingDepth == 0){
            return board.difference(goalSide);
        }
        double score = side ? -1000 : 1000;

        for (Board.MoveData move : board.getMoves()){
            EvaluationBoard.EvaluationMoveState state = board.makeMoveWithEvaluation(move);
            double tempScore = search(remainingDepth-1, !side, goalSide, alpha, alpha);
            board.undoMove(state);
            if (side){
                if (tempScore > score)
                    score = tempScore;
                if (score > alpha)
                    alpha = score;
            } else {
                if(tempScore < score)
                    score = tempScore;
                if(score < alpha)
                    alpha = score;
            }

            if (alpha > beta)
                break;
        }
        return score;
    }

    public String depth(){
        return String.format("Depth: %d", lastCountOfLayers);
    }
}
