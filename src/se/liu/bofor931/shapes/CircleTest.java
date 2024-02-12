package se.liu.bofor931.shapes;

import java.awt.*;
import java.util.ArrayList;

public class CircleTest
{
    public static void main(String[] args) {
	final ArrayList<Circle> circles = new ArrayList<>();
	Circle circle1 = new Circle(5, 4, 10, Color.blue);
	Circle circle2 = new Circle(2, 3, 5, Color.red);
	circles.add(circle1);
	circles.add(circle2);
	for (Circle circle : circles) {
	    System.out.println("x = " + circle.getX() + ", y = " + circle.getY());
	}
    }
}
