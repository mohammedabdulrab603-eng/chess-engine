package com.abdulrab.chessengine.model;
import static com.abdulrab.chessengine.model.PieceType.*;
import static com.abdulrab.chessengine.model.Color.*;

public class Board {
    private final Piece[][] board;
    private static final int BOARD_SIZE = 8;
    private static final int WHITE_PAWN_ROW = 6;
    private static final int WHITE_BACK_RANK = 7;
    private static final int BLACK_PAWN_ROW = 1;
    private static final int BLACK_BACK_RANK= 0;
    

    public Board() {
        board = new Piece[BOARD_SIZE][BOARD_SIZE];

    }

    public Piece getPiece(int row, int col) {
        return board[row][col];

    }

    public void setPiece(int row, int col, Piece piece) {
        board[row][col] = piece;

    }

    public boolean isValidSquare(int row, int col) {
        return (row >= 0 && row < BOARD_SIZE && col >= 0 && col < BOARD_SIZE);

    }

    public void clearBoard() {
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                setPiece(i, j, null);
            }
        }
    }

    public void initializeStartingPosition() {
        clearBoard();

        PieceType[] backRank = {
                ROOK,
                KNIGHT,
                BISHOP,
                QUEEN,
                KING,
                BISHOP,
                KNIGHT,
                ROOK

        };
        for (int i = 0; i < BOARD_SIZE; i++) {
            Piece pawnW = new Piece(WHITE, PAWN);
            Piece pawnB = new Piece(BLACK, PAWN);
            Piece whiteBackRank = new Piece(WHITE, backRank[i]);
            Piece blackBackRank = new Piece(BLACK, backRank[i]);
            setPiece(WHITE_PAWN_ROW, i, pawnW);
            setPiece(WHITE_BACK_RANK, i, whiteBackRank);
            setPiece(BLACK_PAWN_ROW, i, pawnB);
            setPiece(BLACK_BACK_RANK, i, blackBackRank);
            

        }

    }

}
