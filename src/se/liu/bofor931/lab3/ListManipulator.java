package se.liu.bofor931.lab3;

import se.liu.bofor931.lab1.Person;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ListManipulator
{
    protected List<Person> elements = new ArrayList<>();

    public int size() {
	return elements.size();
    }

    public boolean isEmpty() {
	return elements.isEmpty();
    }

    public boolean contains(final Object o) {
	return elements.contains(o);
    }

    public Iterator<Person> iterator() {
	return elements.iterator();
    }

    public void add(final Person person) {
	elements.add(person);
    }

    public Person remove(final int index) {
	return elements.remove(index);
    }

    public void clear() {
	elements.clear();
    }
}
