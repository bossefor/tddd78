package se.liu.bofor931.lab3;

import se.liu.bofor931.lab1.Person;

public class Stack extends ListManipulator
{
    public void push(Person person) {
	elements.add(0, person);
    }

    public Person pop() {
	return elements.remove(0);
    }
}
