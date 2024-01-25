package se.liu.bofor931.tetris;

import java.util.Random;

public class Board
{
    private SquareType[][] squares;
    private int width;
    private int height;
    private final static Random RND = new Random();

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

    public static void main(String[] args) {
	Board newBoard = new Board(5, 5);	// Ändrat till height, width
    }
}
