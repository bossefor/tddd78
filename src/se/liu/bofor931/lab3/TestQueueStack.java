package se.liu.bofor931.lab3;

import se.liu.bofor931.lab1.Person;

import java.time.LocalDate;

public class TestQueueStack
{
    public static void main(String[] args) {
	Stack stack = new Stack();
	Person person1 = new Person("Bosse", LocalDate.of(2001, 1, 27));
	Person person2 = new Person("Elias", LocalDate.of(2001, 5, 22));
	Person person3 = new Person("Arnold", LocalDate.of(1947, 7, 30));
	Person person4 = new Person("Max", LocalDate.of(1997, 9, 30));
	Person person5 = new Person("Carl", LocalDate.of(1946, 4, 30));
	stack.push(person1);
	stack.push(person2);
	stack.push(person3);
	stack.push(person4);
	stack.push(person5);
	System.out.println("--Stack test--");
	while (!stack.isEmpty()) {
	    System.out.println(stack.pop());
	}
	Queue queue = new Queue();
	queue.enqueue(person1);
	queue.enqueue(person2);
	queue.enqueue(person3);
	queue.enqueue(person4);
	queue.enqueue(person5);
	System.out.println("\n--Queue test--");
	while (!queue.isEmpty()) {
	    System.out.println(queue.dequeue());
	}
    }
}
