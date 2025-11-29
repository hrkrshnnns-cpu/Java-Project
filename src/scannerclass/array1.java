package scannerclass;
import java.util.Scanner;

public class array1 {


	public static void main(String[] args) 

	{

	Scanner sc = new Scanner(System.in) ;
		System.out.println("Enter array size");
		

		int arraysize=sc.nextInt();

		int[] arr=new int[arraysize];
		System.out.println("Enter the numbers");

		arr[0]=10;

		arr[1]=20;

		arr[2]=30;

		arr[3]=40;
		for(int i=0;i<arraysize;i++)
		{
			arr[i]=sc.nextInt();
		}
		System.out.println("Enter number");
		for(int i=0;i<arraysize;i++)
		{
			System.out.println(arr[i]);
		}
		
	}
}
