import java.util.concurrent.atomic.AtomicReference;



class Logic{
	
	AtomicReference<Integer> totalLikeCount = new AtomicReference<>(0);
	
	
	void Count()
	{
		Integer currentLikeCount;
		Integer finalLikeCount;
		
		while(true)
		{
			
			//1. capture the latest value of totalLikeCount
			currentLikeCount = totalLikeCount.get();
			
			//2.Increment like counter by 1
			finalLikeCount = currentLikeCount + 1;
			
			//3.check again , if the count is same which i saw 
			if(totalLikeCount.compareAndSet(currentLikeCount,finalLikeCount)){
				return;
			}
			
			//4.If a thread reaches here , someone 	else must have updated the counter value.
			//Retry
			System.out.println("Conflict detected , Retrying.....");
			
			
		}
	}
	
	
	Integer getTotalCount()
	{
		return totalLikeCount.get();
	}
	
	
	
}




public class LikeCounter{
	public static void main(String ss[])
	{
		Logic obj = new Logic();
		
		
		Thread t1 = new Thread(()-> {obj.Count();});
		Thread t2 = new Thread(()-> {obj.Count();});
		Thread t3 = new Thread(()-> {obj.Count();});
		Thread t4 = new Thread(()-> {obj.Count();});
		Thread t5 = new Thread(()-> {obj.Count();});
		Thread t6 = new Thread(()-> {obj.Count();});
		Thread t7 = new Thread(()-> {obj.Count();});
		Thread t8 = new Thread(()-> {obj.Count();});
		Thread t9 = new Thread(()-> {obj.Count();});
		Thread t10 = new Thread(()->{obj.Count();});
		
		
		t1.start();
		t2.start();
		t3.start();
		t4.start();
		t5.start();
		t6.start();
		t7.start();
		t8.start();
		t9.start();
		t10.start();
		
		try{
		   Thread.sleep(2000);	
		}
		catch(Exception e){};
		
		
		System.out.println("Total like count " + obj.getTotalCount());
		
		
		
		
		
	}
}