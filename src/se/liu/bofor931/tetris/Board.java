package se.liu.bofor931.tetris;

import java.awt.*;
import java.util.List;
import java.util.ArrayList;
import java.util.Random;

public class Board
{
    private SquareType[][] squares;
    private int height;
    private int width;
    private final static Random RND = new Random();
    private Poly falling;
    private Point fallingPos = new Point(); // (0, 0) om inget värde anges
    private List<BoardListener> boardListeners = new ArrayList<>();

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
	/* TetrominoMaker testPoly = new TetrominoMaker();
	falling = testPoly.getPoly(0);
	fallingPos.setLocation(0, 0); // Blocken är omringade av empty-rutor */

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
		squares[i][j] = squareTypes[(RND.nextInt(squareTypes.length))];
	    }
	}
	notifyListeners();
	return squares;
    }

    public SquareType getVisibleSquareAt(int x, int y) {
	falling = getFalling();
	if (falling == null) {
	    return getSquareType(x, y);
	}
	else {
	    int fallingX1 = fallingPos.x;
	    int fallingY1 = fallingPos.y;
	    int fallingX2 = fallingX1 + falling.getLength() - 1;
	    int fallingY2 = fallingY1 + falling.getLength() - 1;
	    // Om x och y ligger innanför falling...
	    if ((fallingX1 <= x && x <= fallingX2) && (fallingY1 <= y && y <= fallingY2)) {
		// Om kvadraten är EMPTY, hämta från brädet, annars hämta blocktypen.
		final SquareType fallingType = falling.getPolySquareType((x - fallingX1), (y - fallingY1));
		if (fallingType == SquareType.EMPTY) {
		    return getSquareType(x, y);
		}
		else {
		    return fallingType;
		}
	    }
	    // annars hämta från brädet.
	    else {
		return getSquareType(x, y);
	    }
	}
    }
    public void addBoardListener(BoardListener bl) {
	boardListeners.add(bl);
    }

    private void notifyListeners() {
	for (BoardListener bl : boardListeners) {
	    bl.boardChanged();
	}
    }
}
