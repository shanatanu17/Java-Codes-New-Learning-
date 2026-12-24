public class ThrowsKeyword
{
	public static int cal(int a,int b) throws ArithmeticException
	{
		return a/b;
	}
	
	
	public static void main(String ss[])
	{
		System.out.println(cal(10,0));
		
	}
}


