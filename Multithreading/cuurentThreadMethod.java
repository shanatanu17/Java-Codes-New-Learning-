import java.util.*;


public class cuurentThreadMethod
{
	public static void main(String ss[])
	{
		Thread t1 = new Thread(()->{
			System.out.println(Thread.currentThread().getName());
		});
		
		
		t1.start();
		
		
		t1.setPriority(10);
		
	System.out.println(t1.getPriority());
		
		
		
	}
}