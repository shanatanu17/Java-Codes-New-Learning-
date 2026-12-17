public class DeamonThread
{
 public static void main(String ss[])
 {
	 Thread t1 = new Thread (()->{
		 
		 while(true)
		 {
			 System.out.println("Thread eunning ");
			 
			 
			 try {
                    Thread.sleep(20000);
                }
                catch (InterruptedException e) {
                    System.out.println(e);
                    break;
                }
				
				
		 }
		
		
	 });
	 
	 
	 System.out.println(t1.isDaemon());
	 
	 t1.setDaemon(true);
	 
	  System.out.println(t1.isDaemon());
	  
	  t1.start();
	  
	  
	  System.out.println("Main Thread Completed");
	  
 
 
 
 }


}