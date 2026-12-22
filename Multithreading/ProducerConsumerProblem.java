import java.util.*;

class Box{
	
	Integer val;
	Boolean flag = false;
	
	
	void producer(int value)
	{
		val = value;
		flag = true;
		System.out.println("Producer produces " + val);
	}
	
	void consumer()
	{
		val = null;
		flag = false;
		System.out.println("consumer consumes " + val);
	}
}


public class ProducerConsumerProblem
{
	public static void main(String ss[])
	{
		Box obj = new Box();
		
		Thread t1 = new Thread(()->{
			
			for(int i=1;i<=20;i++)
			{
				try{
					Thread.sleep(100);
				}
				catch(Exception e)
				{
					
				}
				
				obj.producer(i);
			}
			
			
			
		});
		
		
		Thread t2 = new Thread(()->{
			
			
			for(int i=1;i<=20;i++)
			{
				try{
					Thread.sleep(100);
				}
				catch(Exception e)
				{
					
				}
				
				obj.consumer();
			}
			
		});
		
		
		t1.start();
		t2.start();
		
	}
}