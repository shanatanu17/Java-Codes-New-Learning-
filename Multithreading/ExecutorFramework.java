import java.util.concurrent.Executors;
import java.util.concurrent.ExecutorService;



public class ExecutorFramework{
	
	public static void main(String ss[])
	{
		
		ExecutorService executor = Executors.newFixedThreadPool(2);
		
		for(int i=1;i<=5;i++)
		{
			int temp = i;
			executor.execute(()->{
				System.out.println("Task " + temp + "perform by Thread " + Thread.currentThread().getName());
			});
		}
		
		executor.shutdown();
		
	}
}