import java.util.*;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;


class Resource
{
	Lock lock = new ReentrantLock();
	
	void run()
	{
		lock.lock();
		
		try{
			System.out.println(Thread.currentThread().getName() + "entered");
			
			try{
				Thread.sleep(2000);
			}
			catch(Exception e){}
			
			System.out.println(Thread.currentThread().getName() + "existed");
				
		}
		finally{
			lock.unlock();
		}
			
	}
	
	
}




public class RerntrantLock
{
	public static void main(String ss[])
	{
		Resource r1 = new Resource();
		
		Thread t1 = new Thread(()-> r1.run());
		
		Thread t2 = new Thread(()-> r1.run());
		
		Thread t3 = new Thread(()-> r1.run());
		
		t1.start();
		t2.start();
		t3.start();
		
	}
}