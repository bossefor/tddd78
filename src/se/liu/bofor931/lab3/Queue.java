package se.liu.bofor931.lab3;

import se.liu.bofor931.lab1.Person;

public class Queue extends ListManipulator
{
    public void enqueue(Person person) {
	elements.add(person);
    }

    public Person dequeue() {
	return elements.remove(0);
    }
}
