package se.liu.bofor931.tetris;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Board
{
    private SquareType[][] squares;
    private int height;
    private int width;
    private static int MARGIN = 2;
    private static int DOUBLE_MARGIN = 2 * MARGIN;
    private final static Random RND = new Random();
    private final static SquareType[] squareTypes = SquareType.values();
    private Poly falling;
    private Point fallingPos = new Point(); // (0, 0) om inget värde anges
    private List<BoardListener> boardListeners = new ArrayList<>();
    private boolean gameOver = false;

    // Skapar ett nytt board
    public Board(final int width, final int height) {
	this.width = width;
	this.height = height;
	squares = new SquareType[height + DOUBLE_MARGIN][width + DOUBLE_MARGIN];
	for (int i = 0; i < height + DOUBLE_MARGIN; i++) {
	    for (int j = 0; j < width + DOUBLE_MARGIN; j++) {
		if ((i < MARGIN || i >= height + MARGIN) || (j < MARGIN || j >= width + MARGIN)) {
		    squares[i][j] = SquareType.OUTSIDE;
		} else {
		    squares[i][j] = SquareType.EMPTY;
		}
	    }
	}
    }

    public int getWidth() {
	return width;
    }

    public int getHeight() {
	return height;
    }

    // Returnerar falling-blocket
    public Poly getFalling() {
	return falling;
    }

    public Point getFallingPos() {
	return fallingPos;
    }

    // Returnerar SquareType på angivna koordinater
    public SquareType getSquareType(int x, int y) {
	return squares[y + MARGIN][x + MARGIN];
    }

    // Slumpar om board, inte uppdaterad
    public SquareType[][] randomSquareType() {
	for (int i = 0; i < this.height; i++) {
	    for (int j = 0; j < this.width; j++) {
		squares[i][j] = squareTypes[(RND.nextInt(squareTypes.length))];
	    }
	}
	notifyListeners();
	return squares;
    }

    // Returnerar SquareType som är synlig på angiven koordinat
    public SquareType getVisibleSquareAt(int x, int y) {
	falling = getFalling();        // Behövs denna? Falling är redan ett fält
	if (falling == null) {
	    return getSquareType(x, y);
	} else {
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
		} else {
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

    // Anropas varje tick av spelet. Driver spelet.
    public void tick() {
	if (gameOver) {
	    return;
	}
	if (falling == null) {
	    setFalling();
	    if (hasCollision()) {
		gameOver = true;
		System.out.println("Game Over");
		return;
	    }
	    notifyListeners();	// Här eller i metoden?
	} else {
	    moveFalling();
	    if (hasCollision()) {
		fallingPos.move(fallingPos.x, fallingPos.y - 1);
		addToBoard();
		falling = null;
		removeFullRows();
	    }
	    notifyListeners();
	}
    }

    // Skapar en falling poly och sätter dess startposition (högst upp i mitten)
    private void setFalling() {
	TetrominoMaker tetrominoMaker = new TetrominoMaker();
	falling = tetrominoMaker.getPoly(RND.nextInt(squareTypes.length - 2));
	// falling = tetrominoMaker.getPoly(3);
	fallingPos.setLocation(3, 0);
    }

    // Flyttar falling polyn ett steg ned
    private void moveFalling() {
	fallingPos.move(fallingPos.x, fallingPos.y + 1);
    }

    // Flyttar falling ett steg åt vänster/höger
    public void move(Direction direction) {
	if (direction == Direction.LEFT) {
	    fallingPos.move(fallingPos.x - 1, fallingPos.y);
	    if (hasCollision()) {	// Om det är kollision flyttas blocket tillbaka
		fallingPos.move(fallingPos.x + 1, fallingPos.y);
	    }
	    notifyListeners();
	} else if (direction == Direction.RIGHT) {
	    fallingPos.move(fallingPos.x + 1, fallingPos.y);
	    if (hasCollision()) {
		fallingPos.move(fallingPos.x - 1, fallingPos.y);
	    }
	    notifyListeners();
	}
    }

    // Returnerar true om en icke-tom ruta i falling överlappar med en icke-tom ruta i brädet
    private boolean hasCollision() {
	if (falling == null) {
	    return false;
	}
	int fallingLength = falling.getLength();
	for (int i = 0; i < fallingLength; i++) {
	    for (int j = 0; j < fallingLength; j++) {
		if (falling.getPolySquareType(j, i) != SquareType.EMPTY &&	// i och j omvända, ändra
		    getSquareType(j + fallingPos.x, i + fallingPos.y) != SquareType.EMPTY) {
		    return true; // Kollision hittad, returnera true
		}
	    }
	}
	return false; // Om ingen kollision hittas
    }

    // Lägger till falling till brädet
    private void addToBoard() {
	int fallingLength = falling.getLength();
	for (int i = 0; i < fallingLength; i++) {
	    for (int j = 0; j < fallingLength; j++) {
		SquareType fallingSquare = falling.getPolySquareType(j, i);
		if (fallingSquare != SquareType.EMPTY) {
		    squares[i + fallingPos.y + MARGIN][j + fallingPos.x + MARGIN] = fallingSquare;
		}
	    }
	}
    }

    // Roterar falling åt angiven riktning
    public void rotate(Direction dir) {
	if (falling == null) {
	    return;
	}

	Poly oldFalling = new Poly(falling);

	if (dir == Direction.RIGHT) {
	    falling = falling.rotate(true);

	} else {
	    falling = falling.rotate(false);
	}
	if (hasCollision()) {
	    falling = oldFalling;
	}
	notifyListeners();
    }

    // Kontrollerar om det finns fulla rader, tar bort dem och flyttar ner ovanstående rader
    public void removeFullRows() {
	List<Integer> fullRows = new ArrayList<>();
	for (int i = height + MARGIN - 1; i >= MARGIN; i--) {
	    if (rowIsFull(i)) {
		fullRows.add(i);
	    }
	}
	// Ta bort alla fulla rader
	for (int row : fullRows) {
	    removeRow(row);
	}
	// Flytta ner ovanstående rader
	for (int row : fullRows) {
	    moveRowsDown(row);
	}
    }

    // Returnerar false om en rad innehåller EMPTY, true om raden är full
    private boolean rowIsFull(int row) {
	for (int j = MARGIN; j < width + MARGIN; j++) {
	    if (squares[row][j] == SquareType.EMPTY) {
		return false;
	    }
	}
	return true;
    }

    // Tar bort angiven rad
    private void removeRow(int row) {
	for (int j = MARGIN; j < width + MARGIN; j++) {
	    squares[row][j] = SquareType.EMPTY;
	}
    }

    // Flyttar ner raderna ovanför angiven rad
    private void moveRowsDown(int startingRow) {
	for (int i = startingRow - 1; i >= MARGIN; i--) {
	    for (int j = MARGIN; j < width + MARGIN; j++) {
		squares[i + 1][j] = squares[i][j];
	    }
	}
    }
}