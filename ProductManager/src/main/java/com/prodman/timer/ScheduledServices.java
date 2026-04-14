package com.prodman.timer;

import javax.annotation.Resource;
import javax.ejb.Schedule;
import javax.ejb.Stateless;
import javax.ejb.Timer;

//@Stateless(name="ScheduledServices", mappedName="ScheduledServices")
public class ScheduledServices {
	
	@Resource
	javax.ejb.TimerService timer;
	
	//private final Logger serviceLogger = Logger.getLogger("serviceLogging");
	@Schedule(minute = "*/2")
	public void scheduledJob1(Timer timer) {
		System.out.println("This log will be printed at an interval of 2 minutes...");
		System.out.println("Timer Context: "+timer);
		if (null!=timer)
		System.out.println("Timer Context:::Next Timeout: "+timer.getNextTimeout()+
				":::Time Remaining: "+timer.getTimeRemaining());
	}
	
	@Schedule(second="*/30", minute="*", hour="*")
	public void scheduledJob2(Timer timer) {
		//System.out.println("This log will be printed at an interval of 30 seconds...");
	}
	
	@Schedule(minute="*/10", hour="*")
	public void scheduledJob3(Timer timer) {
		System.out.println("This log will be printed every ten minutes within hour");
	}
	
	@Schedule(minute="0, 15, 30, 45", hour="*")
	public void scheduledJob4(Timer timer) {
		System.out.println("This log will be printed every fifteen minutes within hour");
	}
	
	@Schedule(dayOfWeek="Wed")
	public void scheduledJob5(Timer timer) {
		System.out.println("This log will be printed every wednesday at midnight");
	}
	
	@Schedule(hour="*/6", dayOfWeek="Sat, Sun")
	public void scheduledJob6(Timer timer) {
		System.out.println("This log will be printed every six hours on week ends");
	}
	
	@Schedule(minute="30", hour="7", dayOfWeek="Mon-Fri", timezone="America/Los_Angeles")
	public void scheduledJob7(Timer timer) {
		System.out.println("This log will be printed every weekday morning at 7:30am U.S. Pacific Time");
	}
	
	@Schedule(month="Jan, Sep", dayOfMonth="10", hour="6")
	public void scheduledJob8(Timer timer) {
		System.out.println("This log will be printed on 10th of January and September at 6am");
	}
	
	@Schedule(dayOfMonth="-1")
	public void scheduledJob10(Timer timer) {
		System.out.println("This log will be printed on Second to last day (one day before the last day) of each month");
	}
	
	@Schedule(year="2015")
	public void scheduledJob11(Timer timer) {
		System.out.println("This log will be printed every day only for year 2015");
	}
	
}