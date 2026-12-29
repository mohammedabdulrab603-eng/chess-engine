package com.abdulrab.chessengine.model;

public class Board {
    private final Piece[][] board;

    public Board() {
        board = new Piece[8][8];

    }

    public Piece getPiece(int row, int col) {
        return board[row][col];

    }

    public void setPiece(int row, int col, Piece piece) {
        board[row][col] = piece;

    }

    public boolean isValidSquare(int row, int col) {
        return (row >= 0 && row < 8 && col >= 0 && col < 8);

    }

    public void clearBoard() {
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                setPiece(i, j, null);
            }
        }
    }

    public void initializeStartingPosition() {
        clearBoard();

        PieceType[] backRank = {
                PieceType.ROOK,
                PieceType.KNIGHT,
                PieceType.BISHOP,
                PieceType.QUEEN,
                PieceType.KING,
                PieceType.BISHOP,
                PieceType.KNIGHT,
                PieceType.ROOK

        };
        for (int i = 0; i < 8; i++) {
            Piece pawnW = new Piece(Color.WHITE, PieceType.PAWN);
            Piece pawnB = new Piece(Color.BLACK, PieceType.PAWN);
            Piece whiteBackRank = new Piece(Color.WHITE, backRank[i]);
            Piece blackBackRank = new Piece(Color.BLACK, backRank[i]);
            setPiece(6, i, pawnW);
            setPiece(1, i, pawnB);
            setPiece(0, i, blackBackRank);
            setPiece(7, i, whiteBackRank);

        }

    }

}
