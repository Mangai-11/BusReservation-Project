package busreservation;
import java.util.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;

public class Booking {
	String passengerName;
	int busNo;
	Date date;
	
	Booking(){
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter the passenger Name : ");
		passengerName=scan.next();
		System.out.println("Enter Bus No : ");
		busNo=scan.nextInt();
		System.out.println("Enter date dd-mm-yyyy ");
		String dateInput=scan.next();
		SimpleDateFormat dateFormat=new SimpleDateFormat("dd-MM-yyyy");
		try {
			date=dateFormat.parse(dateInput);
		} catch (ParseException e) {
		
			e.printStackTrace();
		}
		 scan.close();
	}
	public boolean isAvailable(ArrayList<Booking> bookings,ArrayList<Bus> buses) {
		int capacity=0;
		for(Bus bus:buses) {
			if(bus.getBusno()==busNo)
				capacity=bus.getcapacity();
				
		}
		int booked=0;
		for(Booking b:bookings) {
			if(b.busNo==busNo && b.date.equals(date))
				booked++;
				
		}
	
	return booked<capacity?true:false;
	}
}
