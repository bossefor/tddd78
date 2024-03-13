package se.liu.bofor931.tetris;

import javax.swing.*;
import java.awt.*;

public class TetrisViewer
{
    private JFrame frame = new JFrame("Tetris");
    private Board viewingBoard;
    private TetrisComponent tetrisComponent;

    public TetrisViewer(Board viewingBoard) {
	this.viewingBoard = viewingBoard;
	tetrisComponent = new TetrisComponent(viewingBoard);
    }

    public void show() {
	// TetrisComponent tetrisComponent = new TetrisComponent(viewingBoard);
	frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	frame.setLayout(new BorderLayout());
	frame.add(tetrisComponent, BorderLayout.CENTER);
	frame.pack();
	frame.setVisible(true);
    }
}
