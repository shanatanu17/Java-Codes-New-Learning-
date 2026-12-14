import java.util.*;



public class Threading
{
 public static void main(String ss[])
 {
	 
	// thread creation
	
   Thread t1 = new Thread();
   
   
   //new state
   System.out.println(t1.getState());
   
   
   //after start() thread goes in runnable state 
   t1.start();
   System.out.println(t1.getState());
   
   
   
   
   try{
	   Thread.sleep(2000);
   }
   catch(Exception e)
   {
	   System.out.println(t1.getState());
   }
   
   
   
   
 
 
 
 }
}