package se.liu.bofor931.shapes;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.ArrayList;

public class DiagramComponent extends JComponent
{
    private List<Shape> shapes;

    public DiagramComponent() {
	shapes = new ArrayList<>();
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
	for (Shape shape : shapes) {
	    shape.draw(g);
	}
    }
}
