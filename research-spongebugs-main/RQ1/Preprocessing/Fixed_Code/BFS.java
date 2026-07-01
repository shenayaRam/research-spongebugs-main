package com.sorald;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/**
   http://stackoverflow.com/questions/27768394/breadth-first-search-is-not-returning-the-shortest-path
 **/
public class BFS {

    static class Cell {
        private int x;
        private int y;
        private boolean visitStatus;
        private Cell previousCell;

        public Cell(int x, int y, boolean visitStatus) {
            this.x = x;
            this.y = y;
            this.visitStatus = visitStatus;
        }

        @Override
        public String toString() {
            return "[" + x + "," + y + "]";
        }
    }

    private Cell[][] board;

    private List<Cell> visited = new ArrayList<>();

    private boolean testDone;

    public void setBoard(Cell[][] board) {
        this.board = board;
    }

    public Cell getAdjacentUnvisitedCell(Cell cell) {
        int[][] moves = { { -1, 0 }, { 0, -1 }, { 1, 0 }, { 0, 1 } };
        for (int n = 0; n < moves.length; ++n) {
            int ti = cell.x + moves[n][0];
            int tj = cell.y + moves[n][1];

            if (ti >= 0 && ti < board.length && tj >= 0 && tj < board[0].length) {
                if (!board[ti][tj].visitStatus) {
                    return board[ti][tj];
                }
            }
        }
        return null;
    }

    public void bfSearch(Cell start, Cell end) {
        Queue<Cell> q = new LinkedList<>();
        Cell c = null;
        q.add(start);
        visited.add(start);
        board[start.x][start.y].visitStatus = true;

        while (!q.isEmpty()) {
            c = q.peek();
            Cell unVisitedadjCell = getAdjacentUnvisitedCell(c);

            if (!testDone) {
                testDone = true;
            }

            if (unVisitedadjCell != null) {
                visited.add(unVisitedadjCell);
                board[unVisitedadjCell.x][unVisitedadjCell.y].visitStatus = true;

                printNode(unVisitedadjCell, c);
                unVisitedadjCell.previousCell = c;
                q.add(unVisitedadjCell);
            } else {
                q.remove();
            }
        }
        System.out.println("Shortest path");

        while ((c != null) && (c != start)) {
            printNode(c.previousCell, c);
            c = c.previousCell;
        }

        visited.clear();
    }

    private void printNode(Cell c, Cell node) {
        System.out.println("For Node " + node.x + "," + node.y + ",  " + "Just Visited : " + c + " previous was " + node.previousCell);
    }

    public static void main(String[] args) {
        Cell[][] cells = new Cell[10][10];
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                cells[i][j] = new Cell(i, j, false);
            }
        }

        BFS board = new BFS();
        board.setBoard(cells);

        board.bfSearch(cells[0][0], cells[1][4]);
    }
}