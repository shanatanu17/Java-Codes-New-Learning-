public class ProblemOfOrdering{
	
	
	    //static int x =  0;
		//static boolean flag = false;
		
		static volatile int x =  0;
		static volatile boolean flag = false;
		
		
	public static void main(String ss[])
	{
		
		
		
		
		Thread t1 = new Thread(()->{
			x = 100;
			flag = true;
		});
		
		Thread t2 = new Thread(()->{
			if(flag == true)
			{
				System.out.println("X value : " +  x);
			}
		});
		
		
		t1.start();
		t2.start();
		
		
	}
}