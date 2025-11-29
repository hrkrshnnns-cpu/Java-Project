package scannerclass;

 class sample {
public void plus()
{
	int a=10;
	int b=5;
	int c=a+b;
	System.out.println(c);
	
}
 }
 class suni extends sample
{

	@Override
	public void plus() {

		int a=10;
		int b=20;
		int c=a+b;
		System.out.println(c);
		
		super.plus();
	}
	
}
public class main1
{
public static void main(String ards[])

{
	suni ob3=new suni();
	ob3.plus();
	
}
}
