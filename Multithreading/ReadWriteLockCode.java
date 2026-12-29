import java.util.*;


import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

class SharedResources{
	
	private int value = 0;
	
	ReadWriteLock rwlock = new ReentrantReadWriteLock();
	
	Lock rl = rwlock.readLock();    // shared lock
	Lock wl = rwlock.writeLock();    // exclusive lock	
	
	
   public int read()
	{
		rl.lock();
		try{
			
			try{
				Thread.sleep(2000);
			}
			catch(Exception e){};
			
			
			   System.out.println(Thread.currentThread().getName() + " reads value as" + value);
			   return value;
			
		}
		finally{
			rl.unlock();
		}
	}
	
	
	public void write(int val)
	{
		wl.lock();
		try{
			
			try{
				Thread.sleep(2000);
			}
			catch(Exception e){};
				System.out.println(Thread.currentThread().getName() + " Writes value as" + value);
				value = val;
		}
		finally{
			wl.unlock();
		}
	}
}


public class ReadWriteLockCode{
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