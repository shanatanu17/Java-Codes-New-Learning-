import java.util.*;

public class Exp
{
	public static void main(String ss[])
	{
		Scanner sc = new Scanner(System.in);
		
		int a = sc.nextInt();
		int b = sc.nextInt();
		
		try{
			int res = a / b;
			System.out.println("Res is " + res);
		}
		catch(ArithmeticException e)
		{
			System.out.println(e);
		}
	}
}