package com.abdulrab.chessengine.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;
import org.junit.jupiter.api.function.Executable;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class SquareTest {

    @Test
    void getCoordinatesTest() {
        // Arrange
        Square square = new Square(6, 4);

        // Act
        int row = square.getRow();
        int col = square.getCol();

        // Assert
        assertEquals(6, row);
        assertEquals(4, col);

    }

    @Test
    void invalidCoordinates() {
        int[][] coordinates = {
                { -1, 0 },
                { 8, 0 },
                { 0, -1 },
                { 0, 8 }

        };

        // Act and assert
        for (int[] coord : coordinates) {
            assertThrows(IllegalArgumentException.class, () -> new Square(coord[0], coord[1]));
        }

    }

    @Test
    void toAlgebraicTest() {
        // Arrange
        int[][] coordinates = {
                { 0, 0 },
                { 0, 7 },
                { 7, 0 },
                { 7, 7 },
                { 6, 4 },
                { 4, 4 }
        };

        String[] expected = { "a8",
                "h8",
                "a1",
                "h1",
                "e2",
                "e4"
        };
        // Act and Assert
        for (int i = 0; i < coordinates.length; i++) {

            Square square = new Square(coordinates[i][0], coordinates[i][1]);

            String actual = square.toAlgebraic();

            // Assert
            assertEquals(expected[i], actual);

        }

    }

    @Test
    void fromAlgebraicTest() {
        // Arrange
        String[] notation = { "a8",
                "h8",
                "a1",
                "h1",
                "e2",
                "e4"
        };
        int[][] expected = {
                { 0, 0 },
                { 0, 7 },
                { 7, 0 },
                { 7, 7 },
                { 6, 4 },
                { 4, 4 }
        };

        // Act and Assert
        for (int i = 0; i < notation.length; i++) {

            Square square = Square.fromAlgebraic(notation[i]);
            assertEquals(expected[i][0], square.getRow());
            assertEquals(expected[i][1], square.getCol());

        }

    }

    @Test
    void invalidCoordinatesTest() {
        String[] invalid = {
                null, "", "e", "e22", "z2",
                "a0", "a9", "A1", "1a"
        };

        for(String notation:invalid){
            assertThrows(IllegalArgumentException.class, () ->  Square.fromAlgebraic(notation));
        }



    }

}
