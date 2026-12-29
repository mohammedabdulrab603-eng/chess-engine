package com.abdulrab.chessengine.model;


public class Board {
    private final Piece[][]board;
    public Board(){
        board = new Piece[8][8];

        
    }

    public Piece getPiece(int row,int col){
        return board[row][col];


    }

    public void setPiece(int row,int col,Piece piece){
        board[row][col] = piece;


    }
    public boolean isValidSquare(int row,int col){
        return(row>=0 && row<8&& col>=0 && col<8 );
       
    }



}
