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
		createBlockJ(block);
		break;
	    case 2:
		block = new SquareType[3][3];
		createBlockL(block);
		break;
	    case 3:
		block = new SquareType[2][2];
		createBlockO(block);
		break;
	    case 4:
		block = new SquareType[3][3];
		createBlockS(block);
		break;
	    case 5:
		block = new SquareType[3][3];
		createBlockT(block);
		break;
	    case 6:
		block = new SquareType[3][3];
		createBlockZ(block);
		break;
	    default:
		throw new IllegalArgumentException("Invalid index: " + n);
	}
	Poly newPoly = new Poly(block);
	return newPoly;
    }

    private SquareType[][] createBlockI(SquareType[][] block) {
	for (int i = 0; i < 4; i++) {
	    for (int j = 0; j < 4; j++) {
		if (i == 1) {
		    block[i][j] = SquareType.I;
		} else {
		    block[i][j] = SquareType.EMPTY;
		}
	    }
	}
	return block;
    }

    private SquareType[][] createBlockJ(SquareType[][] block) {
	for (int i = 0; i < 3; i++) {
	    for (int j = 0; j < 3; j++) {
		if (i == 1) {
		    block[i][j] = SquareType.J;
		} else {
		    block[i][j] = SquareType.EMPTY;
		}
	    }
	}
	block[0][0] = SquareType.J;
	return block;
    }

    private SquareType[][] createBlockL(SquareType[][] block) {
	for (int i = 0; i < 3; i++) {
	    for (int j = 0; j < 3; j++) {
		if (i == 1) {
		    block[i][j] = SquareType.L;
		} else {
		    block[i][j] = SquareType.EMPTY;
		}
	    }
	}
	block[0][2] = SquareType.L;
	return block;
    }
    private SquareType[][] createBlockO(SquareType[][] block) {
	for (int i = 0; i < 2; i++) {
	    for (int j = 0; j < 2; j++) {
		block[i][j] = SquareType.O;
	    }
	}
	return block;
    }
    private SquareType[][] createBlockS(SquareType[][] block) {
	for (int i = 0; i < 3; i++) {
	    for (int j = 0; j < 3; j++) {
		block[i][j] = SquareType.EMPTY;
	    }
	}
	block[0][1] = SquareType.S;
	block[0][2] = SquareType.S;
	block[1][0] = SquareType.S;
	block[1][1] = SquareType.S;
	return block;
    }
    private SquareType[][] createBlockT(SquareType[][] block) {
	for (int i = 0; i < 3; i++) {
	    for (int j = 0; j < 3; j++) {
		if (i == 1) {
		    block[i][j] = SquareType.T;
		}
		else {
		    block[i][j] = SquareType.EMPTY;
		}
	    }
	}
	block[0][1] = SquareType.T;
	return block;
    }
    private SquareType[][] createBlockZ(SquareType[][] block) {
	for (int i = 0; i < 3; i++) {
	    for (int j = 0; j < 3; j++) {
		block[i][j] = SquareType.EMPTY;
	    }
	}
	block[0][0] = SquareType.Z;
	block[0][1] = SquareType.Z;
	block[1][1] = SquareType.Z;
	block[1][2] = SquareType.Z;
	return block;
    }
}