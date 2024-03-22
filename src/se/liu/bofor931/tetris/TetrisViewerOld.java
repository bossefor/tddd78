package se.liu.bofor931.tetris;

import javax.swing.*;
import java.awt.*;

public class TetrisViewerOld
{
    private JFrame frame = new JFrame("Tetris");
    private BoardToTextConverter textBoard = new BoardToTextConverter();
    private Board viewingBoard;
    private JTextArea textarea;

    public TetrisViewerOld(final Board viewingBoard) {
	this.viewingBoard = viewingBoard;
	textarea = new JTextArea(viewingBoard.getHeight(), viewingBoard.getWidth());
    }

    // Skapar ett fönster och ritar upp en textarea som motsvarar spelplanen
    public void show() {
	textarea.setText(textBoard.convertToText(viewingBoard));
	frame.setLayout(new BorderLayout());
	frame.add(textarea, BorderLayout.CENTER);
	textarea.setFont(new Font("Monospaced", Font.PLAIN, 20));
	frame.pack();
	frame.setVisible(true);
    }
}
