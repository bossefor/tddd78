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
    private Point fallingPos = new Point(); // (0, 0) om inget värde anges

    // Skapar ett nytt board
    public Board(final int width, final int height) {
	this.width = width;
	this.height = height;
	squares = new SquareType[height][width];
	for (int i = 0; i < height; i++) {
	    for (int j = 0; j < width; j++) {
		squares[i][j] = SquareType.EMPTY;
	    }
	}
	TetrominoMaker testPoly = new TetrominoMaker();
	falling = testPoly.getPoly(0);
	fallingPos.setLocation(0, 0); // Y är taskig ;(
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

    public SquareType getSquareType(int x, int y) {
	return squares[y][x];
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
	falling = getFalling();
	if (falling == null) {
	    return getSquareType(x, y);
	}
	else {
	    int x1 = getFallingPos().x;
	    int y1 = getFallingPos().y;
	    int x2 = x1 + falling.getLength() - 1;
	    int y2 = y1 + falling.getLength() - 1;
	    if ((x1 <= x && x <= x2) && (y1 <= y && y <= y2)) {
		if (falling.getPolySquareType((x - x1), (y - y1)) == SquareType.EMPTY) {
		    return getSquareType(x, y);
		}
		else {
		    System.out.println((x-x1)+", "+(y-y1));
		    return falling.getPolySquareType((x - x1), (y - y1));
		}
	    }
	    else {
		return getSquareType(x, y);	// Felhantering om x och/eller y ligger utanför brädet
	    }
	}
    }

    public static void main(String[] args) { 		// Behövs denna längre?
	Board newBoard = new Board(5, 5);	// Ändrat till height, width
    }
}
