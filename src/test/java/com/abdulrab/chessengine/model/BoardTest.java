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

        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                assertNull(board.getPiece(i, j));

            }
        }

    }

    @Test
    void setPieceTest() {
        // Arrange
        Board board = new Board();
        Piece knight = new Piece(Color.WHITE, PieceType.KNIGHT);

        // Act

        board.setPiece(7, 1, knight);

        // Assert
        assertSame(knight, board.getPiece(7, 1));

    }

    @Test
    void removePieceTest() {
        // Arrange
        Board board = new Board();
        Piece rook = new Piece(Color.BLACK, PieceType.ROOK);
        board.setPiece(0, 0, rook);

        // Act
        board.setPiece(0, 0, null);

        // Assert

        assertNull(board.getPiece(0, 0));

    }

    @Test
    void replacePieceTest() {
        // Arrange
        Board board = new Board();
        Piece rook = new Piece(Color.BLACK, PieceType.ROOK);
        board.setPiece(0, 0, rook);

        // Act
        Piece queen = new Piece(Color.WHITE, PieceType.QUEEN);
        board.setPiece(0, 0, queen);

        // Assert
        assertSame(queen, board.getPiece(0, 0));
    }

    @Test
    void validSquareTest() {
        // Arrange
        Board board = new Board();

        // Act
        int[][] coordinates = {
                { 0, 0 },
                { 0, 7 },
                { 7, 0 },
                { 7, 7 },
                { 4, 4 }
        };

        // Assert

        for (int[] coordinate : coordinates) {
            assertTrue(board.isValidSquare(coordinate[0], coordinate[1]));
        }

    }

    @Test
    void invalidSquareTest() {
        // Arrange
        Board board = new Board();

        // Act
        int[][] coordinates = {
                { -1, 0 },
                { 0, -1 },
                { 8, 0 },
                { 0, 8 },
                { 8, 8 },
                { -1, -1 }
        };

        // Assert

        for (int[] coordinate : coordinates) {
            assertFalse(board.isValidSquare(coordinate[0], coordinate[1]));
        }

    }

    @Test
    void startingPositionPawnTest(){
        //Arrange
        Board board = new Board();
        

        //Act
        board.initializeStartingPosition();

        //Assert
        for(int i=0;i<8;i++){
            assertEquals(Color.WHITE, board.getPiece(6, i).getColor());
            assertEquals(PieceType.PAWN, board.getPiece(6, i).getType());
            assertEquals(Color.BLACK, board.getPiece(1, i).getColor());
            assertEquals(PieceType.PAWN, board.getPiece(1, i).getType());
           
        }


    }
    @Test
    void startingPositionBackRankTest(){
     Board board = new Board();
     board.initializeStartingPosition();
     
     PieceType[]expectedBackRank = {
        PieceType.ROOK,
        PieceType.KNIGHT,
        PieceType.BISHOP,
        PieceType.QUEEN,
        PieceType.KING,
        PieceType.BISHOP,
        PieceType.KNIGHT,
        PieceType.ROOK
     };
     for(int i=0;i<8;i++){
        assertEquals(expectedBackRank[i], board.getPiece(0,i).getType());
        assertEquals(expectedBackRank[i], board.getPiece(7, i).getType());
        assertEquals(Color.BLACK,board.getPiece(0, i).getColor());
        assertEquals(Color.WHITE, board.getPiece(7, i).getColor());

     }


    }

    @Test
    void startingPositionEmptySquaresTest(){
        Board board = new Board();
        board.initializeStartingPosition();
        for(int i=2;i<6;i++){
            for(int j=0;j<8;j++){
                assertNull(board.getPiece(i, j));
            }
        }



    }

    @Test
    void clearBoardTest(){
        Board board = new Board();
        board.initializeStartingPosition();
    
        board.clearBoard();


        for(int i=0;i<8;i++){
            for(int j=0;j<8;j++){
                assertNull(board.getPiece(i, j));
            }
        }


    }

    @Test
    void reinitializeBoardTest(){
    Board board = new Board();
    board.initializeStartingPosition();

    board.setPiece(4, 2, board.getPiece(6, 2));
    board.setPiece(6, 2, null);
    
    
    board.initializeStartingPosition();
    assertEquals(PieceType.PAWN, board.getPiece(6, 2).getType());
    assertEquals(Color.WHITE, board.getPiece(6, 2).getColor());
    assertNull(board.getPiece(4, 2));


    }













}