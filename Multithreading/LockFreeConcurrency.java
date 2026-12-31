import java.util.concurrent.atomic.AtomicInteger;

class Logic{
	
	// int count = 0;
	
	AtomicInteger count  = new AtomicInteger(0);
	
	void increment()
	{
		count.incrementAndGet();
	}
	
}


public class LockFreeConcurrency
{
	public static void main(String ss[])
	{
		
		
		Logic obj = new Logic();
	
		
		Thread t1 = new Thread(()->{
			
			for(int i=1;i<=10000;i++)
			{
			   obj.increment();	
			}
			
		});
		
		Thread t2 = new Thread(()->{
			
			for(int i=1;i<=10000;i++)
			{
			   obj.increment();	
			}
			
		});
		
		t1.start();
		t2.start();
		
		
		//needs to sleep main thread , nahitr t1 and t2 run chya adihch main thread last line print karun code end hoeil.
		try{
			Thread.sleep(2000);
		}
		catch(Exception e){};
		
		
		System.out.println("Counter value is " + obj.count);
		
		
		
	}
}