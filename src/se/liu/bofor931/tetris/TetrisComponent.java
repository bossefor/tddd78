package se.liu.bofor931.tetris;

import javax.swing.*;
import java.util.EnumMap;
import java.awt.*;

public class TetrisComponent extends JComponent implements BoardListener
{
    private Board board;
    private static final EnumMap<SquareType, Color> SQUARE_COLORS = createColorMap();

    public TetrisComponent(final Board board) {
	this.board = board;
    }

    // Anger fönstrets önskade storlek
    @Override public Dimension getPreferredSize() {
	super.getPreferredSize();
	Dimension dimension = new Dimension(300, 400);
	return dimension;
    }

    // En enummappning av alla SquareTypes färger
    private static EnumMap<SquareType, Color> createColorMap() {
	EnumMap<SquareType, Color> squareColors = new EnumMap<>(SquareType.class);
	squareColors.put(SquareType.EMPTY, Color.BLACK);
	squareColors.put(SquareType.I, Color.CYAN);
	squareColors.put(SquareType.O, Color.YELLOW);
	squareColors.put(SquareType.T, Color.MAGENTA);
	squareColors.put(SquareType.S, Color.GREEN);
	squareColors.put(SquareType.Z, Color.RED);
	squareColors.put(SquareType.J, Color.BLUE);
	squareColors.put(SquareType.L, Color.ORANGE);
	return squareColors;
    }

    // Målar komponenten i fönstret
    @Override protected void paintComponent(final Graphics g) {
	super.paintComponent(g);
	final Graphics2D g2d = (Graphics2D) g;
	int boardWidth = board.getWidth();
	int boardHeight = board.getHeight();
	int squareWidth = getWidth() / boardWidth;
	int squareHeight = getHeight() / boardHeight;

	for (int i = 0; i < boardHeight; i++) {
	    for (int j = 0; j < boardWidth; j++) {
		SquareType square = board.getVisibleSquareAt(j, i);
		Color color = SQUARE_COLORS.get(square);
		g2d.setColor(color);
		g2d.fillRect(j * squareWidth, i * squareHeight, squareWidth, squareHeight);
		g2d.setColor(Color.WHITE);
		g2d.drawRect(j * squareWidth, i * squareHeight, squareWidth, squareHeight);
	    }
	}
    }

    // Uppdaterar komponenten
    @Override public void boardChanged() {
	repaint();
    }
}
