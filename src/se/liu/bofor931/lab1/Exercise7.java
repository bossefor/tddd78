package se.liu.bofor931.lab1;

import javax.swing.*;

public class Exercise7
{
    public static int sumFor(int min, int max) {
	int sum = 0;
	for (int i = min; i <= max; i++) {
	    sum += i;
	}
	return sum;
    }
    public static int sumWhile(int min, int max) {
	int sum = 0;
	while (min <= max) {
	    sum += min;
	    min += 1;
	}
	return sum;
    }
    public static void main(String[] args) {
	final int min = 10;
	final int max = 20;
	String input = JOptionPane.showInputDialog("Choose for or while");
	switch (input) {
	    case "for":
		int sum1 = sumFor(min, max);
		System.out.println(sum1);
		break;
	    case "while":
		int sum2 = sumWhile(min, max);
		System.out.println(sum2);
		break;
	    default:
		System.out.println("Input was neither 'for' nor 'while'");
	}
    }
}