package se.liu.bofor931.lab1;

import javax.swing.*;

public class Exercise4
{
    private final static int TABELL = 5;
    //Gör en ny metod med try-catch
    public static void main(String[] args) {
	String input = JOptionPane.showInputDialog("Please input a value");
	int tabell = Integer.parseInt(input);
	for (int i = 0; i <= 12; i++) {
	    System.out.println(i + " * " + tabell + " = " + i * tabell);
	}
    }
}
