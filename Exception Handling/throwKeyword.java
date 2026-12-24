public class throwKeyword
{
	public static void main(String ss[])
	{
		int age = 16;
		
		if(age < 18)
		{
			throw new RuntimeException("You cannot vote bro");
		}
		else
		{
			System.out.println("You cannot vote");
		}
	}
}