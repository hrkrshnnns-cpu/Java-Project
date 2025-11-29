package scannerclass;

 class shape {
	 
public  void area()
{
	System.out.println("........area........... ");
	System.out.println(" ");
}
}
class rectangle extends shape
{
	
	

	@Override
	public void area() {
		// TODO Auto-generated method stub
		super.area();
		int l=10;
		int b=2;
		int rec=l*b;
		System.out.println(rec);
	}
	}

class circle extends shape
{
	
		@Override
	public void area() {
		// TODO Auto-generated method stub
			
		super.area();
		int r=20;
		double p=3.14;
		double c=p*(r*r);
		System.out.println(c);
	}
	}
		

public class main3
{
	public static void main(String[] args)
	{
		rectangle r=new rectangle();
		r.area();
		circle c=new circle();
		c.area();
	}

		
	}
