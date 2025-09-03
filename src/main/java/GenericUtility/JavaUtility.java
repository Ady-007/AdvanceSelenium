package GenericUtility;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class JavaUtility {

public int toGetRandomNumber() 
{	
	Random ran = new Random();
	int ranCount = ran.nextInt(1000);
	return ranCount;	
}
  
public String toGetCurrentDate()
{
	Date date = new Date();
	SimpleDateFormat sim = new SimpleDateFormat("dd-mm-yyyy");
	String currentDate = sim.format(date);
	return currentDate;	
}	

public String toGetRequiredDate(int days)
{
	Date date = new Date();
	SimpleDateFormat sim = new SimpleDateFormat("dd-mm-yyyy");
	sim.format(date);
	Calendar cal = sim.getCalendar();
	cal.add(Calendar.DAY_OF_MONTH,days);
	String datereq = sim.format(cal.getTime());
	return datereq;
}


}
