package com.abdulrab.chessengine.model;

import org.junit.jupiter.api.Test;
import org.mockito.internal.matchers.Null;

import static org.junit.jupiter.api.Assertions.*;

class BoardTest {

    @Test
    void emptyBoardTest() {
        // Arrange
        Board board = new Board();

        // Act and Assert
        

        for(int i=0;i<8;i++){
            for(int j=0;j<8;j++){
                assertNull(board.getPiece(i,j));

            }
        }

    }

    @Test
    void setPieceTest(){
        //Arrange
        Board board = new Board();
        Piece knight = new Piece(Color.WHITE,PieceType.KNIGHT);
        
        

        //Act
        
        board.setPiece(7, 1, knight);
        

        //Assert
        assertSame(knight,board.getPiece(7, 1));


    }

    @Test
    void removePieceTest(){
        //Arrange
        Board board = new Board();
        Piece rook = new Piece(Color.BLACK,PieceType.ROOK);
        board.setPiece(0, 0, rook);

        //Act
        board.setPiece(0, 0, null);

        //Assert

        assertNull(board.getPiece(0, 0));




    }
    @Test
    void replacePieceTest(){
        //Arrange
        Board board = new Board();
        Piece rook = new Piece(Color.BLACK,PieceType.ROOK);
        board.setPiece(0, 0, rook);


        //Act
        Piece queen = new Piece(Color.WHITE,PieceType.QUEEN);
        board.setPiece(0, 0, queen);

        //Assert
        assertSame(queen,board.getPiece(0, 0));
    }

    @Test
    void validSquareTest(){
    //Arrange
    Board board = new Board();
    
    //Act
    int[][]coordinates = {
        {0,0},
        {0,7},
        {7,0},
        {7,7},
        {4,4}
    };

    //Assert

    for(int[]coordinate:coordinates){
     assertTrue(board.isValidSquare(coordinate[0],coordinate[1]));   
    }


    }
     @Test
    void invalidSquareTest(){
    //Arrange
    Board board = new Board();
    
    //Act
    int[][]coordinates = {
        {-1,0},
        {0,-1},
        {8,0},
        {0,8},
        {8,8},
        {-1,-1}
    };

    //Assert

    for(int[]coordinate:coordinates){
     assertFalse(board.isValidSquare(coordinate[0],coordinate[1]));   
    }


    }



}