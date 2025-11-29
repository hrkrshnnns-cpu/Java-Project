package scannerclass;
import java.util.Scanner;

public class array3 {


	Scanner sc = new Scanner(System.in) ;
	{
		System.out.println("Enter array size");
		int n=sc.nextInt();


		String[] arr=new String[n];
		System.out.println("Enter" +n+ "numbers");

		for(int i=0;i<n;i++)
		{
			arr[i]=sc.next();
		}
		System.out.println("Enter number");
		for(int i=0;i<n;i++)
		{
			System.out.println(arr[i]);
		}
		
	}
}


