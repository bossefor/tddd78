package se.liu.bofor931.calendar;

public class SimpleDate
{
    private int year;
    private Month month;
    private int day;

    public SimpleDate(final int year, final Month month, final int day) {
	this.year = year;
	this.month = month;
	this.day = day;
    }

    public int getYear() {
	return year;
    }

    public Month getMonth() {
	return month;
    }

    public int getDay() {
	return day;
    }

    @Override public String toString() {
	return getDay() + " " + month.getName() + " " + getYear();

    }

    public static void main(String[] args) {
	Month january = new Month("January", 1, 31);
	SimpleDate birthday = new SimpleDate(2024, january, 27);
	System.out.println(birthday.toString());
    }
}
