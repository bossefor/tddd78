package se.liu.bofor931.tetris;

public class Board
{
    private SquareType[][] squares;
    private int width;
    private int height;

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
	return squares[y][x]; 				// Döp om till height & width?
    }

    public static void main(String[] args) {
	Board newBoard = new Board(5, 5);	 // Ändrat till height, width
    }
}
