import java.util.Scanner;

public class Arr {
	public static void main(String[] args) 
    {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter size of double array: ");
            int size = sc.nextInt();
		double[] d = new double[size];
		System.out.println("enter elements: ");
		for(int i = 0 ; i < d.length ; i++)
		{
			d[i] = sc.nextDouble();
		}
        for(int j=0 ; j < d.length ; j ++)
        {
            System.out.println(d[j]);
        }
	}
}
