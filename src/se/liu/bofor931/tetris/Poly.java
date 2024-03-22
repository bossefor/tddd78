package se.liu.bofor931.tetris;

public class Poly
{
    private SquareType[][] squares; // En poly är en tvådimensionell array
    private int length; // Alla polys är kvadrater

    public Poly(final SquareType[][] block) {
        this.squares = block;
        this.length = block.length;
    }

    //Kopia-konstruktor
    public Poly(Poly other) {
        this.squares = other.squares;
        this.length = other.length;
    }

    public int getLength() {
        return length;
    }

    // Hämtar polyns squaretype på angivna koordinater
    public SquareType getPolySquareType(int x, int y) {
        return squares[y][x];
    }

    // Roterar polyn åt angivet håll
    public Poly rotate(boolean right) {
        Poly rotatedPoly = new Poly(new SquareType[length][length]);
        if (right) {
            rotatedPoly = rotateRight();
        } else {    // Att rotera tre gånger åt höger är samma som att rotera en gång åt vänster
            rotatedPoly = rotateRight();
            rotatedPoly = rotateRight();
            rotatedPoly = rotateRight();
        }
        return rotatedPoly;
    }

    // Skapar en kopia av poly som är roterad 1 steg åt höger
    private Poly rotateRight() {
        Poly newPoly = new Poly(new SquareType[length][length]);
        for (int r = 0; r < length; r++) {
            for (int c = 0; c < length; c++) {
                newPoly.squares[c][length-1-r] = this.squares[r][c];
            }
        }
        return newPoly;
    }
}
