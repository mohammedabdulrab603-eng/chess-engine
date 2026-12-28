package com.abdulrab.chessengine;

import org.junit.jupiter.api.Test;
import com.abdulrab.chessengine.controller.ChessController;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ChessControllerTest {

    @Test
    void statusTest() {
        // Create a controller object
        ChessController controller = new ChessController();

        // Call its status method
        String actual = controller.status();

        // Compare expected and actual values
        assertEquals("Chess engine is running!",actual);
    }
}