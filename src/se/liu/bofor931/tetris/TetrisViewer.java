package se.liu.bofor931.tetris;

import javax.swing.*;
import java.awt.*;

public class TetrisViewer
{
    private Board viewingBoard;
    public TetrisViewer(final Board viewingBoard) {
	this.viewingBoard = viewingBoard;
    }

    public void show() {
	JFrame frame = new JFrame("Tetris");
	JTextArea textarea = new JTextArea(viewingBoard.getHeight(),viewingBoard.getWidth());
	BoardToTextConverter textBoard = new BoardToTextConverter();
	textarea.setText(textBoard.convertToText(viewingBoard));
	frame.setLayout(new BorderLayout());
	frame.add(textarea, BorderLayout.CENTER);
	textarea.setFont(new Font("Monospaced", Font.PLAIN, 20));
	frame.pack();
	frame.setVisible(true);
    }
}
