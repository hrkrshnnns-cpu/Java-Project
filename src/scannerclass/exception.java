package scannerclass;

public class exception {
public static void main(String[] args)
{
	try
	{
		int a=20,b=0;
		double c=a/b;
		System.out.println(c);
	}
catch(Exception e)
	{
	System.out.println("Arithametic exception");
	System.out.println(e.getMessage());
	}
System.out.println("hello");
try
{
	String s=null;
	System.out.println(s.length());
}
catch(Exception ex)
{
	System.out.println(ex.getMessage());
}
System.out.println("hello");
}
}