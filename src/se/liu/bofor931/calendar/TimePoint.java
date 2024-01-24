package se.liu.bofor931.calendar;

public class TimePoint
{
    private int hour;
    private int minute;

    public TimePoint(final int hour, final int minute) {
	this.hour = hour;
	this.minute = minute;
    }

    public int getHour() {
	return hour;
    }

    public int getMinute() {
	return minute;
    }

    @Override public String toString() {
	return String.format("%02d:%02d", hour, minute);
    }

    public int compareTo(TimePoint other) {
	if (this.hour < other.hour) {
	    return -1;
	    }
	else if (this.hour > other.hour) {
	    return 1;
	}
	else {
	    if (this.minute < other.minute) {
		return -1;
	    }
	    else if (this.minute > other.minute) {
		return 1;
	    }
	    else {
		return 0;
	    }
	}
    }

    public static void main(String[] args) {
	TimePoint lunch = new TimePoint(12, 00);
	System.out.println(lunch.toString());
    }
}
