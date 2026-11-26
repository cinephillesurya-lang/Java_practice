import java.util.Scanner;

class Intvalue
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner (System.in);
		System.out.println("Enter A value: ");
		int a = sc.nextInt();
		if (a == 0)
		{
			System.out.println("A is zero");
		}
		else if(a < 0)
		{
			System.out.println("A is negative");
		}
		else
		{
			System.out.println("A is positive");
		}
	}
}