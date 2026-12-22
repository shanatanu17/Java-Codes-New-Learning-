import java.util.*;


class Helper
{
	synchronized  void run()
	{
		System.out.println(Thread.currentThread().getName()  + "Goes inside of function ");
		
		try{
			Thread.sleep(3000);
		}
		catch(Exception e)
		{}
		
		System.out.println(Thread.currentThread().getName()  + "Goes outside of function ");
	}
}


public class SynchronizedKeyword
{
	public static void main(String ss[])
	{
		Helper help = new Helper();
		
		Thread t1 = new Thread(()->{
			help.run();
		});
		
		Thread t2 = new Thread(()->{
			help.run();
		});
		
		
		t1.start();
		t2.start();
		
	}
}