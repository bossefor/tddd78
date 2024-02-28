package se.liu.bofor931.shapes;

import java.awt.*;
import java.util.List;
import java.util.ArrayList;

public class ShapeTest
{
    public static void main(String[] args) {
	final List<Shape> shapes = new ArrayList<>();
	Shape shape1 = new Circle(5, 4, 10, Color.blue);
	Shape shape2 = new Circle(2, 3, 5, Color.red);
	Shape shape3 = new Rectangle(4, 6, 4, 6, Color.black);
	Shape shape4 = new Rectangle(10, 10, 19, 26, Color.white);
	Shape shape5 = new Text(9, 8, 5, Color.green, "Ugnsform");
	shapes.add(shape1);
	shapes.add(shape2);
	shapes.add(shape3);
	shapes.add(shape4);
	shapes.add(shape5);
	for (Shape shape: shapes) {
	    System.out.println("x = " + shape.getX() + ", y = " + shape.getY());
	}
    }
}
