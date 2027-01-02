import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.ArrayBlockingQueue;


public class ThreadPoolExecutorCode{
	public static void main(String ss[])
	{
		ThreadPoolExecutor executor = new ThreadPoolExecutor(
		2,
		5,
		10,
		TimeUnit.SECONDS,
		new ArrayBlockingQueue<>(2));
		
		
		
		for(int i=1;i<=5;i++)
		{
			int id = i;
			
			executor.execute(()->{
				System.out.println(" Task " + id + "executed by thread " + Thread.currentThread().getName());
				
			    try{
					Thread.sleep(2000);
				}
				catch(Exception e){}
			});
			
		}
		
		
		executor.shutdown();

		
		
		
		
		
		
		
	}
}