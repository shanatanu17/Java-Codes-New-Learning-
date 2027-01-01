import java.util.concurrent.atomic.AtomicReference;


class SeatBooking{
	
	AtomicReference<String> seat = new AtomicReference<>("EMPTY");
	
	
	boolean bookSeat(String name)
	{
		String currentSeatValue = seat.get();
		
		if(currentSeatValue.equals("EMPTY") == false)
		{
			//if seat is occupied means , seat is not EMPTY , then
			return false;
		}
		
		
		// sets either "EMPTY"  or  name which we have pass
		return seat.compareAndSet( "EMPTY", name);
		
	}
	
	
	
	/*
	String seat = new String("EMPTY");
	
	boolean bookSeat(String name)
	{
		
		
		if(seat.equals("EMPTY"))
		{
			seat = new String(name);
			return true;
		}
		
		
		return false;
	}
	*/
	
	
	
}



public class AtomicReferenceCode
{
	public static void main(String ss[])
	{
		SeatBooking obj = new SeatBooking();
		
		Thread t1 = new Thread(()->{
			obj.bookSeat("Adi");
		});
		
		
		Thread t2 = new Thread(()->{
			obj.bookSeat("Kunal");
		});
		
		
		t1.start();
		t2.start();
		
		
		try{
			Thread.sleep(1000);
		}
		catch(Exception e){};
		
		
		
		System.out.println("seat taken by " + obj.seat);
		
	}
}