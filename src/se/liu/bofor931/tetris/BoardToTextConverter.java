package se.liu.bofor931.tetris;

public class BoardToTextConverter
{
    // Omvandlar ett board till en sträng
    public String convertToText(Board board) {
	StringBuilder builder = new StringBuilder();
	for (int i = 0; i < board.getHeight(); i++) {
	    builder.append("\n");
	    for (int j = 0; j < board.getWidth(); j++) {
		switch (board.getVisibleSquareAt(j, i)) {
		    case SquareType.EMPTY:
			builder.append("-");
			break;
		    case SquareType.I:
			builder.append("!");
			break;
		    case SquareType.O:
			builder.append("#");
			break;
		    case SquareType.T:
			builder.append("¤");
			break;
		    case SquareType.S:
			builder.append("%");
			break;
		    case SquareType.Z:
			builder.append("&");
			break;
		    case SquareType.J:
			builder.append("/");
			break;
		    case SquareType.L:
			builder.append("=");
			break;
		    case SquareType.OUTSIDE:
			builder.append("_");
		}
	    }
	}
	String textBoard = builder.toString();
	return textBoard;
    }
}
