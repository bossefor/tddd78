package se.liu.bofor931.calendar;

public class TimeSpan
{
    private TimePoint start;
    private TimePoint end;

    public TimeSpan(final TimePoint start, final TimePoint end) {
	this.start = start;
	this.end = end;
    }

    public TimePoint getStart() {
	return start;
    }

    public TimePoint getEnd() {
	return end;
    }

    @Override public String toString() {
	return start.toString() + " - " + end.toString();
    }

    public static void main(String[] args) {
	TimePoint start = new TimePoint(12, 00);
	TimePoint end = new TimePoint(13, 00);
	TimeSpan lunch = new TimeSpan(start, end);
	System.out.println(lunch.toString());
    }
}
