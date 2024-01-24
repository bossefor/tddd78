package se.liu.bofor931.calendar;

public class Appointment
{
    private String subject;
    private SimpleDate date;
    private TimeSpan timeSpan;

    public Appointment(final String subject, final SimpleDate date, final TimeSpan timeSpan) {
	this.subject = subject;
	this.date = date;
	this.timeSpan = timeSpan;
    }

    public String getSubject() {
	return subject;
    }

    public SimpleDate getDate() {
	return date;
    }

    public TimeSpan getTimeSpan() {
	return timeSpan;
    }

    @Override public String toString() {
	return subject + "\n" + date.toString() + "\n" + timeSpan.toString();
    }

    public static void main(String[] args) {
	Month january = new Month("January", 1, 31);
	SimpleDate today = new SimpleDate(2024, january, 24);
	TimePoint start = new TimePoint(12, 00);
	TimePoint end = new TimePoint(13, 00);
	TimeSpan lunchTime = new TimeSpan(start, end);
	Appointment lunch = new Appointment("Lunch", today, lunchTime);
	System.out.println(lunch.toString());
    }
}
