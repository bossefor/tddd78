package se.liu.bofor931.tetris;

public class Poly
{
    private SquareType[][] block;
    //private int height;
    //private int width;
    private int length;

    public Poly(final SquareType[][] block) {
        this.block = block;
        //this.height = height;
        //this.width = width;
        this.length = block.length;
    }

    public int getLength() {
        return length;
    }

    public SquareType getFallingSquareType(int x, int y) {
        return block[y][x];
    }
}
