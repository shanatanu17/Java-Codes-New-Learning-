import java.util.*;

public class InterruptMethod
{
 public static void main(String ss[])
 {
	 
	 /*
	 
	 Thread t1 = new Thread(()->{
		 
		 while(!Thread.currentThread().isInterrupted())
		 {
			 System.out.println("Running");
		 }
		 
	 });
	 
	 
	 t1.start();
	 
	 
	 t1.interrupt();
	 
	 */
	 
	 
	 //makes thread status true
	 Thread.currentThread().interrupt();
	 
	 
	 //prints status as true and sets status to false
	 System.out.println(Thread.interrupted());
	 
	 //returns false
	 System.out.println(Thread.interrupted());
	 
	 
	 

 }


}