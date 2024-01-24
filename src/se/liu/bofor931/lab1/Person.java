package se.liu.bofor931.lab1;

import java.time.LocalDate;
import java.time.Period;

public class Person
{
    private String name;
    private LocalDate birthDay;

    public Person(final String name, final LocalDate birthDay) {
	this.name = name;
	this.birthDay = birthDay;
    }

    private int getAge() {
	int age = Period.between(this.birthDay, LocalDate.now()).getYears();
	return age;
    }

    @Override public String toString() {
	return name + " " + getAge();
    }

    public static void main(String[] args) {
	Person bosse = new Person("Bosse", LocalDate.of(2001, 1, 27));
	Person elias = new Person("Elias", LocalDate.of(2001, 5, 22));
	System.out.println(bosse.toString());
	System.out.println(elias.toString());
    }
}
