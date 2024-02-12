package se.liu.bofor931.tetris;

import javax.swing.*;

public class BoardTester
{
    private static void test() {
	Board testBoard = new Board(7, 10);
	BoardToTextConverter boardVisualisation = new BoardToTextConverter();
	System.out.println(boardVisualisation.convertToText(testBoard));
    }
    private static void testRandom() {
	Board testBoard = new Board(7, 10);
	BoardToTextConverter boardVisualisation = new BoardToTextConverter();
	for (int i = 0; i < 10; i++) {
	    testBoard.randomSquareType();
	    System.out.println(boardVisualisation.convertToText(testBoard));
	}
    }
    private static void testWindow() {
	Board testBoard = new Board(7, 10);
	TetrisViewer testViewer = new TetrisViewer(testBoard);
	testViewer.show();
    }
    public static void main(String[] args) {
	String input = JOptionPane.showInputDialog("Välj test 1-3");
	int choice = Integer.parseInt(input);
	switch (choice) {
	    case 1:
		test();
		break;
	    case 2:
		testRandom();
		break;
	    case 3:
		testWindow();
		break;
	    default:
		System.out.println("Valet motsvarar inget test");
	}
    }
}