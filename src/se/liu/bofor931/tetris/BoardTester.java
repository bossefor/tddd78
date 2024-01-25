package se.liu.bofor931.tetris;

public class BoardTester
{
    public static void main(String[] args) {
	Board testBoard = new Board(3, 5);
	BoardToTextConverter boardVisualisation = new BoardToTextConverter();
	System.out.println(boardVisualisation.convertToText(testBoard));
	for (int i = 0; i < 10; i++) {
	    testBoard.randomSquareType();
	    System.out.println(boardVisualisation.convertToText(testBoard));
	}
    }
}
