package se.liu.bofor931.shapes;

import java.awt.*;
import java.util.Objects;

public class Rectangle extends AbstractShape
{
    private int width;
    private int height;

    public Rectangle(final int x, final int y, final int width, final int height, final Color color) {
	super(x, y, color);
	this.width = width;
	this.height = height;
    }

    public int getWidth() {
	return width;
    }

    public int getHeight() {
	return height;
    }

    @Override public String toString() {
	return "Rectangle{" + "x=" + x + ", y=" + y + ", width=" + width + ", height=" + height + ", color=" + color + '}';
    }

    @Override public void draw(final Graphics g) {
	// System.out.println("Ritar: " + this);
	g.setColor(color);
	g.drawRect(x, y, width, height);
    }

    @Override public boolean equals(final Object o) {
	if (!super.equals(o)) {
	    return false;
	}
	final Rectangle rectangle = (Rectangle) o;
	return width == rectangle.width && height == rectangle.height;
    }

    @Override public int hashCode() {
	return Objects.hash(super.hashCode(), width, height);
    }
}
