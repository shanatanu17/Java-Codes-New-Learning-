import java.util.*;


public class ThreadMethods
{
 public static void main(String ss[])
 {
	 
	 //main thread
	 System.out.println("main thread starts ");
	 
	 
	 
	 Thread t1 = new Thread(()->{
		 
		 try{
	   Thread.sleep(3000);	 
	 }
	 catch(InterruptedException e){}
	 
	 
	 System.out.println("Thread 0 starts ");
		 
	 });
	 
	 
	 t1.start();
	 
	 
	 
	 
	
	 
	 
	 System.out.println("main thread ends");
 
 
 }




}