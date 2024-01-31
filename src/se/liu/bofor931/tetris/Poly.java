package se.liu.bofor931.tetris;

public class Poly
{
    private SquareType[][] poly;
    //private int height;
    //private int width;
    private int length;

    public Poly(final SquareType[][] block) {
        this.poly = block;
        //this.height = height;
        //this.width = width;
        this.length = block.length;
    }

    public int getLength() {
        return length;
    }

    public SquareType getPolySquareType(int x, int y) {
        return poly[y][x];
    }
}
