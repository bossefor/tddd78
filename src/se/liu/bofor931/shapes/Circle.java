package se.liu.bofor931.shapes;

import java.awt.*;
import java.util.Objects;

public class Circle extends AbstractShape
{
    private int radius;

    public Circle(final int x, final int y, final int radius, final Color color) {
	super(x, y, color);
	if (radius < 0) {
	    throw new IllegalArgumentException("Negativ radie!");
	}
	this.radius = radius;
    }

    public int getRadius() {
	return radius;
    }

    @Override public String toString() {
	return "Circle{" + "x=" + getX() + ", y=" + getY() + ", radius=" + radius + ", color=" + getColor() + '}';
    }

    @Override public void draw(final Graphics g) {
	// System.out.println("Ritar: " + this);
    	g.setColor(color);
	g.drawOval(x, y, radius*2, radius*2);
    }

    @Override public boolean equals(final Object o) {
	if (!super.equals(o)) {
	    return false;
	}
	final Circle circle = (Circle) o;
	return radius == circle.radius;
    }

    @Override public int hashCode() {
	return Objects.hash(super.hashCode(), radius);
    }
}
