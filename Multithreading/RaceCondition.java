
class Counter
{
	int count = 0;
	
	void increment()
	{
		count++;
	}
}



public class RaceCondition {
	public static void main(String ss[]) throws InterruptedException
	{
		
		Counter c1 = new Counter();
		
		
		Thread t1 = new Thread(()->{
			for(int i=1;i<=10000;i++)
			{
				c1.increment();
			}
		});
		
		
		Thread t2 = new Thread(()->{
			for(int i=1;i<=10000;i++)
			{
				c1.increment();
			}
		});
		
		
		t1.start();
		t2.start();
		
		t1.join();
		t2.join();
		
		
		System.out.println(c1.count);
		
		
		
		
		
	}
}