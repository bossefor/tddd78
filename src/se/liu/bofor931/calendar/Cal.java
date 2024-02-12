package se.liu.bofor931.calendar;

import java.util.ArrayList;
import java.util.List;

public class Cal
{
    private List<Appointment> appointments;

    public Cal() {
	appointments = new ArrayList<>();
    }

    public void show() { // Sortera? Använd TimePoint.compareTo(other)
	for (Appointment appointment : appointments) {
	    System.out.println(appointment + "\n");
	}
    }

    public void book(int year, String month, int day,
		     int startHour, int startMinute,
		     int endHour, int endMinute,
		     String subject) {
	if (!(year > 1970)) {
	    throw new IllegalArgumentException("Year must be later than 1970");
	}
	else if (!(0 <= startHour && startHour <= 23) && !(0 <= endHour && endHour <= 23)) {
	    throw new IllegalArgumentException("Hours must be between 0 and 23");
	}
	else if (!(0 <= startMinute && startHour <= 59) && !(0 <= endMinute && endMinute <= 59)) {
	    throw new IllegalArgumentException("Minutes must be between 0 and 59");
	}
	else if (Month.getMonthNumber(month) == -1) {
	    throw new IllegalArgumentException("Month must be a valid month"); 	// Stor eller liten bokstav i månad?
	}
	else if ((day <= 0) || (day > Month.getMonthDays(month))) { 		// Rättat; om antalet dagar är 0 eller längre.
	    throw new IllegalArgumentException(month + " does not have that day");
	}
	else {
	    Month appMonth = new Month(month, Month.getMonthNumber(month), Month.getMonthDays(month)); // Stor eller liten bokstav i månad?
	    SimpleDate appDate = new SimpleDate(year, appMonth, day);
	    TimePoint startTime = new TimePoint(startHour, startMinute);
	    TimePoint endTime = new TimePoint(endHour, endMinute);
	    TimeSpan appTime = new TimeSpan(startTime, endTime);
	    Appointment newAppointment = new Appointment(subject, appDate, appTime);
	    appointments.add(newAppointment);
	}
    }

    public static void main(String[] args) {
	Cal newCal = new Cal();
	newCal.book(2024, "january", 27, 0, 00, 23, 59, "Birthday");
	newCal.book(2001, "january", 27, 0, 00, 23, 59, "Birth");
	newCal.book(2019, "january", 27, 8, 00, 15, 30, "Got my license");
	newCal.book(2023, "august", 15, 8, 00, 17, 00, "Started studying (again)");
	newCal.book(2028, "june", 1, 9, 00, 22, 00, "Graduation?");
	newCal.show();
    }
}
