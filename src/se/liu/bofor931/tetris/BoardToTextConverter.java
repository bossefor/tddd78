package se.liu.bofor931.tetris;

public class BoardToTextConverter
{

    public String convertToText(Board gameBoard) {
	StringBuilder builder = new StringBuilder();
	for (int i = 0; i < gameBoard.getHeight(); i++) {
	    builder.append("\n");
	    for (int j = 0; j < gameBoard.getWidth(); j++) {
		switch (gameBoard.getSquareType(i, j)) {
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
		    // default: ?
		}
	    }
	}
	String textBoard = builder.toString();
	return textBoard;
    }
}
