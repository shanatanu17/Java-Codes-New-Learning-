public class MultipleCatch
{
	public static void main(String ss[])
	{
		int a = 10;
		int b = 0;
		
		try
		{
			int res = a / b;
			System.out.println(res);
		}
		
		catch(ArithmeticException e)
		{
			
		}
		catch(Exception e)
		{
			
		}
	}

}