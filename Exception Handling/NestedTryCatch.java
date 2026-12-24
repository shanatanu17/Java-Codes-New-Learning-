public class NestedTryCatch{
	
	public static void main(String ss[])
	{
		int arr[] = new int[3];
		
		try{
			System.out.println("Outer catch runs");
			
			try{
				arr[4]  =10/2;
			}
			catch(Exception e)
			{
				System.out.println(e);
			}
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
		
	}
}


