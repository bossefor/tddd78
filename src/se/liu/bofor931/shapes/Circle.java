package se.liu.bofor931.shapes;

import java.awt.Color;

public class Circle
{
    private int x;
    private int y;
    private int radius;
    private Color color;

    public Circle(final int x, final int y, final int radius, final Color color) {
	if (radius < 0) {
	    throw new IllegalArgumentException("Negativ radie!");
	}
	this.x = x;
	this.y = y;
	this.radius = radius;
	this.color = color;
    }

    public int getX() {
	return x;
    }

    public int getY() {
	return y;
    }

    public int getRadius() {
	return radius;
    }

    public Color getColor() {
	return color;
    }
}
