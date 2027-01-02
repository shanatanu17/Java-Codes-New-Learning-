import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;


public class CallableAndFuture{
	public static void main(String ss[])
	{
		
		ExecutorService executor = Executors.newFixedThreadPool(2);
		
		
		Future<Integer> result = executor.submit(()->10);
		
		try{
		   System.out.println(result.get());	
		}
		catch(Exception e){}
		
		
		executor.shutdown();
		
	
		
		
	}
}