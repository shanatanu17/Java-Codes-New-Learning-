// import java.util.*;


import java.util.concurrent.locks.Lock;
// import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.StampedLock;

class SharedResources{
	
	private int value = 0;
	
	StampedLock lock = new StampedLock();
	
	
   public int read()
	{
		long stamp = lock.tryOptimisticRead();    //created a stamp  (stamp didnt get lock )
		
		int currentValue = value;
		
		
		if(lock.validate(stamp) == false)  // if any thread chnages the value 
 		{
			//go for FALLOVER LOGIC
			//try pessimistic lock
			
			//get lock first
			
			stamp = lock.readLock();
			
			try{
				currentValue = value;
			}
			finally{
				lock.unlockRead(stamp);
			}
		}
		
		System.out.println(Thread.currentThread().getName() + "reads the value as " + value );
		return currentValue;
		
		
	}
	
	
	public void write(int val)
	{
		long stamp = lock.writeLock();             
		try{
			
			try{
				Thread.sleep(1000);
			}
			catch(Exception e){};
			    value = val;
				System.out.println(Thread.currentThread().getName() + " Writes value as" + value);
				
		}
		finally{
			lock.unlockWrite(stamp);        
		}
	}
}


public class StampedLockCode{
	public static void main(String ss[])
	{
		SharedResources sr = new SharedResources();
		
		Thread r1 = new Thread(()->sr.read());
		Thread r2 = new Thread(()->sr.read());
		Thread r3 = new Thread(()->sr.read());
		
		
		Thread w1 = new Thread(()->sr.write(10));
		Thread w2 = new Thread(()->sr.write(20));
		Thread w3 = new Thread(()->sr.write(30));
		
		
		r1.start();
		r2.start();
		r3.start();
		
		
		w1.start();
		w2.start();
		w3.start();
		
	}
}