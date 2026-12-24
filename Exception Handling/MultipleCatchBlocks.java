import java.util.*;


public class MultipleCatchBlocks
{
	public static void main(String ss[])
	{
		Scanner sc = new Scanner(System.in);
		
		int arr[] = new int[3];
		
		try{
			arr[4] = 10/2;
		}
		
		catch(ArithmeticException | ArrayIndexOutOfBoundsException e)
		{
			System.out.println(e);
		}
		
		/*
		catch(ArithmeticException e){
			System.out.println(e);
		}
		
		catch(ArrayIndexOutOfBoundsException e)
		{
			System.out.println(e);
		}
		*/
	}
}

