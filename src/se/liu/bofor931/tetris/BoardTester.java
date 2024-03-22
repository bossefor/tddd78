package se.liu.bofor931.tetris;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class BoardTester
{
    // Testar BoardToTextConverter
    private static void test() {
	Board testBoard = new Board(7, 10);
	BoardToTextConverter boardVisual = new BoardToTextConverter();
	System.out.println(boardVisual.convertToText(testBoard));
    }

    // Testar att generera slumpmässiga spelbräden
    private static void testRandom() {
	Board testBoard = new Board(7, 10);
	BoardToTextConverter boardVisual = new BoardToTextConverter();
	for (int i = 0; i < 10; i++) {
	    testBoard.randomSquareType();
	    System.out.println(boardVisual.convertToText(testBoard));
	}
    }

    // Testar att köra spelet i ett fönster
    private static void testWindow() {
	Board testBoard = new Board(7, 10);
	TetrisViewerOld testViewer = new TetrisViewerOld(testBoard);
	final Action updateBoard = new AbstractAction()
	{
	    @Override public void actionPerformed(final ActionEvent e) {
		testBoard.randomSquareType();
		testViewer.show();
	    }
	};
	final Timer clockTimer = new Timer(1000, updateBoard);
	clockTimer.setCoalesce(true);
	clockTimer.start();
	// clockTimer.stop();
	try {
	    Thread.sleep(Long.MAX_VALUE);
	} catch (InterruptedException ex) {
	    ex.printStackTrace();
	}
    }

    // Testar slutgiltiga spelet
    private static void testTetrisComponent() {
	Board testBoard = new Board(8, 10);
	TetrisViewer testViewer = new TetrisViewer(testBoard);
	TetrisComponent testComponent = new TetrisComponent(testBoard);
	testBoard.addBoardListener(testComponent);

	JFrame frame = new JFrame("Tetris");
	JComponent pane = frame.getRootPane();
	frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	frame.getContentPane().add(testComponent, BorderLayout.CENTER);
	frame.pack();
	frame.setVisible(true);

	// Klass som hanterar flyttning av block
	class MoveAction extends AbstractAction {
	    private final Direction moveCode;
	    private MoveAction(int moveCode) {
		if (moveCode == -1) {
		    this.moveCode = Direction.LEFT;
		} else if (moveCode == 1) {
		    this.moveCode = Direction.RIGHT;
		} else {
		    throw new IllegalArgumentException("Invalid moveCode: " + moveCode);
		}
	    }
	    @Override public void actionPerformed(final ActionEvent e) {
		testBoard.move(moveCode); // Anropa metod för att flytta
	    }
	}

	// Klass som hanterar rotering av block
	class RotateAction extends AbstractAction {
	    private final Direction moveCode;
	    private RotateAction(int moveCode) {
		if (moveCode == -1) {
		    this.moveCode = Direction.LEFT;
		} else if (moveCode == 1) {
		    this.moveCode = Direction.RIGHT;
		} else {
		    throw new IllegalArgumentException("Invalid moveCode: " + moveCode);
		}
	    }
	    @Override public void actionPerformed(final ActionEvent e) {
		testBoard.rotate(moveCode);	// Anropa metod för att rotera
	    }
	}

	final InputMap in = pane.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
	in.put(KeyStroke.getKeyStroke("LEFT"), "moveLeft");
	in.put(KeyStroke.getKeyStroke("RIGHT"), "moveRight");
	in.put(KeyStroke.getKeyStroke("DOWN"), "rotateLeft");
	in.put(KeyStroke.getKeyStroke("UP"), "rotateRight");

	final ActionMap act = pane.getActionMap();
	act.put("moveLeft", new MoveAction(-1)); // Rörelse i vänster riktning
	act.put("moveRight", new MoveAction(1)); // Rörelse i höger riktning
	act.put("rotateLeft", new RotateAction(-1)); // Rotation vänster
	act.put("rotateRight", new RotateAction(1)); // Rotation höger

	final Action updateBoard = new AbstractAction(){
	    public void actionPerformed(ActionEvent e) {
		testBoard.tick();
	    }
	};

	final Timer clockTimer = new Timer(1000, updateBoard);
	clockTimer.setCoalesce(true);
	clockTimer.start();
    }

    public static void main(String[] args) {
	String input = JOptionPane.showInputDialog("Välj test 1-4");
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
	    case 4:
		testTetrisComponent();
		break;
	    default:
		System.out.println("Valet motsvarar inget test");
	}
    }
}