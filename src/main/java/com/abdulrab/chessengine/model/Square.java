package com.abdulrab.chessengine.model;

import static com.abdulrab.chessengine.model.Board.BOARD_SIZE;

public class Square {
    private final int row;
    private final int col;

    public Square(int row, int col) {
        if (row >= BOARD_SIZE || row < 0 || col >= BOARD_SIZE || col < 0) {
            throw new IllegalArgumentException("Invalid sqaure coordinates");

        }

        this.row = row;
        this.col = col;

    }

    public int getRow() {
        return this.row;

    }

    public int getCol() {
        return this.col;

    }

    public String toAlgebraic() {
        char file = (char)('a'+col);
        int rank = BOARD_SIZE - row;
        
        return file+String.valueOf(rank);
    }
    public static Square fromAlgebraic(String notation){

        if(notation == null || notation.length()!=2 ){
            throw new IllegalArgumentException("Invalid sqaure coordinates");
        }

        int row = BOARD_SIZE-(notation.charAt(1)-'0');
        int  col = notation.charAt(0)-'a';

        return new Square(row,col);

    }

}
