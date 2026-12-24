

public class FinallyBlock{
	public static void main(String ss[])
	{
		int a = 10;
		int b = 0;
		
		try{
			int res = a/b;
			System.out.println("Res is " + res);
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
		finally
		{
			System.out.println("I am finally i always runs");
		}
		
		
	}
}