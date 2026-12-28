package com.abdulrab.chessengine.model;

public class Piece {
    private final Color color;
    private final PieceType type;

    public Piece(Color color, PieceType type) {
        this.color = color;
        this.type = type;
    }

    public Color getColor() {
        return this.color;

    }

    public PieceType getType() {
        return this.type;

    }

}
