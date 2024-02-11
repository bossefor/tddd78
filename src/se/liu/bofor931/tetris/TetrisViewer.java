package se.liu.bofor931.tetris;

import javax.swing.*;
import java.awt.*;

public class TetrisViewer
{
    private Board viewingBoard;		// public?
    private JFrame frame;		// Eller variabel?
    private JTextArea textarea;
    private BoardToTextConverter textBoard;

    public TetrisViewer(final Board viewingBoard) {
	this.viewingBoard = viewingBoard;
    }

    public void show() {
	frame = new JFrame("Tetris");
	textarea = new JTextArea(viewingBoard.getHeight(),viewingBoard.getWidth());
	textBoard = new BoardToTextConverter();	// fält?
	textarea.setText(textBoard.convertToText(viewingBoard));
	frame.setLayout(new BorderLayout());
	frame.add(textarea, BorderLayout.CENTER);
	textarea.setFont(new Font("Monospaced", Font.PLAIN, 20));
	frame.pack();
	frame.setVisible(true);
    }


}
