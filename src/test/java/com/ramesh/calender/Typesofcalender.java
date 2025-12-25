package com.ramesh.calender;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Typesofcalender {
	static WebDriver driver;
	public static void main(String[] args) throws Exception {
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		driver.get("https://www.hyrtutorials.com/p/calendar-practice.html");
		driver.manage().window().maximize();
		Thread.sleep(2000);
//		driver.findElement(By.id("first_date_picker")).click();
//		int day=30;
//		driver.findElement(By.xpath("//table[@class=\"ui-datepicker-calendar\"]/descendant ::td/a[text()="+day+"]")).click();
//		
//		
//		//second calendar  
//		//fst need to eliminate disable dates in calendar
//		driver.findElement(By.id("second_date_picker")).click();
//		driver.findElement(By.xpath("//table[@class=\"ui-datepicker-calendar\"]//td[not(contains(@class,\"ui-datepicker-other-month\"))]//a[text()="+day+"]")).click();
		
		//validate date 
		String targetDate="18/mar/2027";
		Calendar calendar=Calendar.getInstance();
	
		SimpleDateFormat targetFormattedDate=new SimpleDateFormat("dd/MMM/yyyy");
		targetFormattedDate.setLenient(false);
		Date targetedDate=targetFormattedDate.parse(targetDate);
		System.out.println(targetedDate);
//		int targetMonth=targetedDate.getMonth();
		calendar.setTime(targetedDate);
	int targetmonth=calendar.get(calendar.MONTH)+1;
		System.out.println(targetmonth);
		int targetYear=calendar.get(calendar.YEAR);
		System.out.println(targetYear);
		int targetDated=calendar.get(calendar.DATE);
		System.out.println(targetDated);
	
	driver.findElement(By.id("second_date_picker")).click();
	
	//June 2027
	String CurrentDate=driver.findElement(By.className("ui-datepicker-title")).getText();
	System.out.println(CurrentDate);
	SimpleDateFormat CurrentDateFormat=new SimpleDateFormat("MMM yyyy");
	Date CurrentDateFormatparse=CurrentDateFormat.parse(CurrentDate);
	calendar.setTime(CurrentDateFormatparse);
	int currentmonth=calendar.get(calendar.MONTH);
	int currentyear=calendar.get(calendar.YEAR);
	
	
	
	
		
		
	
	while(currentmonth<targetmonth || currentyear< targetYear) {
		driver.findElement(By.xpath("//a[contains(@class,'ui-datepicker-next')]")).click();
		calendar.setTime(CurrentDateFormatparse);
		 currentmonth=calendar.get(calendar.MONTH);
		currentyear=calendar.get(calendar.YEAR);
	}
	if(currentmonth==targetmonth && currentyear== targetYear) {
		driver.findElement(By.xpath("//table[@class=\"ui-datepicker-calendar\"]//td[not(contains(@class,\"ui-datepicker-other-month\"))]//a[text()="+targetDate+"]")).click();
	}
	}

}
