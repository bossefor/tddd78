package se.liu.bofor931.tetris;

import java.lang.reflect.Array;

public class TetrominoMaker
{
    public TetrominoMaker() {
    }

    public int getNumberOfTypes() {
	SquareType[] squareTypes = SquareType.values();
	return squareTypes.length;
    }
    public Poly getPoly(int n) {
	SquareType[][] block;
	switch (n) {
	    case 0:
		block = new SquareType[4][4];
		for (int i = 0; i < 4; i++) {
		    block[1][i] = SquareType.I;
		}
		break;
	    case 1:
		break;
	    case 2:
		break;
	    case 3:
		break;
	    case 4:
		break;
	    case 5:
		break;
	    case 6:
		break;
	    default:
		throw new IllegalArgumentException("Invalid index: " + n);
	}
	Poly newPoly = new Poly(block);
	return newPoly;
    }
}
