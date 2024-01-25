package se.liu.bofor931.tetris;

public class BoardTester
{
    public static void main(String[] args) {
	Board testBoard = new Board(3, 5);
	BoardToTextConverter textBoard = new BoardToTextConverter();
	System.out.println(textBoard.convertToText(testBoard));
    }
}
