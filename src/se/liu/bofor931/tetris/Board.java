package se.liu.bofor931.tetris;

import java.awt.*;
import java.util.Random;

public class Board
{
    private SquareType[][] squares;
    private int height;
    private int width;
    private final static Random RND = new Random();
    private Poly falling; // Null om inget värde anges?
    private Point fallingPos; // (0, 0) om inget värde anges

    // Skapar ett nytt board
    public Board(final int height, final int width) { 	// Ändrat till height, width
	this.height = height;
	this.width = width;
	squares = new SquareType[height][width];
	for (int i = 0; i < height; i++) {
	    for (int j = 0; j < width; j++) {
		squares[i][j] = SquareType.EMPTY;
	    }
	}
    }

    public int getWidth() {
	return width;
    }

    public int getHeight() {
	return height;
    }

    public Poly getFalling() {
	return falling;
    }

    public Point getFallingPos() {
	return fallingPos;
    }

    public SquareType getSquareType(int y, int x) { 	// Ändrat ordning på x & y
	return squares[y][x]; 			// Döp om till height & width?
    }

    public SquareType[][] randomSquareType() {
	SquareType[] squareTypes = SquareType.values();
	for (int i = 0; i < this.height; i++) {
	    for (int j = 0; j < this.width; j++) {
		squares[i][j] = squareTypes[(RND.nextInt(8))];
	    }
	}
	return squares;
    }

    public SquareType getVisibleSquareAt(int x, int y) {
	
    }

    public static void main(String[] args) { 		// Behövs denna längre?
	Board newBoard = new Board(5, 5);	// Ändrat till height, width
    }
}
