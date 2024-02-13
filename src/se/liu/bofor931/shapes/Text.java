package se.liu.bofor931.shapes;

import java.awt.*;	// Importera Point och Color för sig?
import java.util.Objects;

public class Text extends AbstractShape
{
    private int size;
    private String text;

    public Text(final int x, final int y, final int size, final Color color, final String text) {
	super(x, y, color);
	this.size = size;
	this.text = text;
    }

    public int getSize() {
	return size;
    }

    public String getText() {
	return text;
    }

    @Override public String toString() {
	return "Text{" + "x=" + x + ", y=" + y + ", size=" + size + ", color=" + color + ", text='" + text + '\'' + '}';
    }

    @Override public void draw(final Graphics g) {
	// System.out.println("Ritar: " + this);
    	g.setColor(color);
	g.setFont(new Font("serif", Font.PLAIN, size));
	g.drawString(text, x, y);
    }

    @Override public boolean equals(final Object o) {
	if (!super.equals(o)) {
	    return false;
	}
	final Text text1 = (Text) o;
	return size == text1.size && Objects.equals(text, text1.text);
    }

    @Override public int hashCode() {
	return Objects.hash(super.hashCode(), size, text);
    }
}
