package se.liu.bofor931.tetris;

public class TetrominoMaker
{
    public TetrominoMaker() {
    }

    public int getNumberOfTypes() {
	SquareType[] squareTypes = SquareType.values();
	return squareTypes.length;
    }
    public Poly getPoly(int n) { // Dela upp i hjälpmetoder
	SquareType[][] block;
	switch (n) {
	    case 0:
		block = new SquareType[4][4];
		createBlockI(block);
		break;
	    case 1:
		block = new SquareType[3][3];
		block[0][0] = SquareType.J;
		for (int i = 0; i < 3; i++) {
		    block[1][i] = SquareType.J;
		}
		break;
	    case 2:
		block = new SquareType[3][3];
		block[0][2] = SquareType.L;
		for (int i = 0; i < 3; i++) {
		    block[1][i] = SquareType.L;
		}
		break;
	    case 3:
		block = new SquareType[2][2];
		for (int i = 0; i < 2; i++) {
		    block[i][i] = SquareType.O;
		}
		break;
	    case 4:
		block = new SquareType[3][3];
		block[0][1] = SquareType.S;
		block[0][2] = SquareType.S;
		block[1][0] = SquareType.S;
		block[1][1] = SquareType.S;
		break;
	    case 5:
		block = new SquareType[3][3];
		block[0][1] = SquareType.T;
		for (int i = 0; i < 3; i++) {
		    block[1][i] = SquareType.T;
		}
		break;
	    case 6:
		block = new SquareType[3][3];
		block[0][0] = SquareType.Z;
		block[0][1] = SquareType.Z;
		block[1][1] = SquareType.Z;
		block[1][2] = SquareType.Z;
		break;
	    default:
		throw new IllegalArgumentException("Invalid index: " + n);
	}
	Poly newPoly = new Poly(block);
	return newPoly;
    }
    private SquareType[][] createBlockI(SquareType[][] block) {
	for (int i = 0; i < 4; i++) {
	    return SquareType.I;
	}
    }
}
