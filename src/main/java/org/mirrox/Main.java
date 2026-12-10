/// Made by Mirrox (https://github.com/Mirroxorz)

package org.mirrox;

import java.util.Scanner;

class Main {
    public static Scanner in = new Scanner(System.in);
    public static void main(String[] args){
        FastBoard fastBoard = new FastBoard();
        System.out.println();
        EvaluationBoard board = new EvaluationBoard();
        board.setTheme("Chess.com");
        boolean shouldQuitCycle = false;
        while (!shouldQuitCycle){
            shouldQuitCycle = cycle(board);
        }
    }

    // DONE
    public static boolean cycle(EvaluationBoard board){
        System.out.println(board);
        System.out.println(board.stringMoves());
        {
            DeepSearch search = new DeepSearch(board);
            board.makeMove(search.findBestMove());
            System.out.println(search.depth());
        }
        if (board.getPossibleMoves().isEmpty()){
            return true;
        }
        {
            DeepSearch search = new DeepSearch(board);
            board.makeMove(search.findBestMove());
            System.out.println(search.depth());
        }
        return board.getPossibleMoves().isEmpty();
    }
}
