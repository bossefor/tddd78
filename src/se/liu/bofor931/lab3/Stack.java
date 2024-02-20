package se.liu.bofor931.lab3;

import se.liu.bofor931.lab1.Person;

public class Stack extends ListManipulator
{
    public void push(Person person) {
	add(person);
    }

    public Person pop() {
	return remove(size()-1);
    }
}
