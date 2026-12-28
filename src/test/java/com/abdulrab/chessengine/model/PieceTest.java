package com.abdulrab.chessengine.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class PieceTest {

    @Test
    void getColorTest() {
    //Arrange
    Piece knight = new Piece(Color.WHITE,PieceType.KNIGHT);

    //Act
    Color actual = knight.getColor();



    //Assert
    assertEquals(Color.WHITE, actual);    

    }

    @Test
    void getTypeTest() {
        //Arrange
        Piece bishop = new Piece(Color.WHITE,PieceType.BISHOP);

        //Act
        PieceType actual = bishop.getType();



        //Assert
        assertEquals(PieceType.BISHOP, actual);


    }
}