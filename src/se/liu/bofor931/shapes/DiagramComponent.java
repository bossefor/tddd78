package se.liu.bofor931.shapes;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class DiagramComponent extends JComponent
{
    private ArrayList<Shape> shapes;	// Ange generell lista?

    public DiagramComponent() {
	this.shapes = new ArrayList<>();
    }

    public void addShape(Shape s) {
	shapes.add(s);
    }

    public Shape getShape() {
	return shapes.remove(0);
    }

    @Override protected void paintComponent(final Graphics g) {
	super.paintComponent(g);
	for (Shape shape : shapes) {	// foreach
	    shape.draw(g);
	}
    }
}
