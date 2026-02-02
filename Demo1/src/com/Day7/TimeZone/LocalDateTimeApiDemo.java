package com.Day7.TimeZone;
import java.time.*;
import java.time.format.DateTimeFormatter;
public class LocalDateTimeApiDemo {
 public static void main(String[] args) {
	LocalDate date = LocalDate.now();
	System.out.println("The current date is :"+date);
	
	LocalTime time = LocalTime.now();
	System.out.println("The current Time is :"+time);
	
	LocalDateTime current = LocalDateTime.now();
	System.out.println("Current date and time :"+current);
	
	DateTimeFormatter format = DateTimeFormatter.ofPattern("dd-mm-yyyy");
	String formatedDateTime = current.format(format);
	System.out.println("Formatted Date :"+formatedDateTime);
	
	
	Month month = current.getMonth();
	int day = current.getDayOfMonth();
	int sec = current.getSecond();
	System.out.println("Month: "+month+"day: "+day+"Seconds: "+sec);
	
	LocalDate date2 = LocalDate.of(1950, 1, 22);
	System.out.println("The rupublic day: "+date2);
	
	//date ,current time
	LocalDateTime specificDate = current.withDayOfMonth(14).withYear(202+8);
	System.out.println("Specific date and Time "+specificDate);
	
}
}
