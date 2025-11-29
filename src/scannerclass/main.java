package scannerclass;

public class main {

public void add()
{
	int a=10;
	int b=20;
    int c=a+b;
    System.out.println(c);
}
public void add(int a,int b)
{
	double c=a+b;
	System.out.println(c);
}
public void add(int a,double b)
{
	double c=a+b;
	System.out.println(c);
}
public void add(int a, int b, int c)
{
	int d=a+b+c;
	System.out.println(d);
}
public static void main(String[] args)
{
	main ob=new main();
	ob.add();
	ob.add(10, 20);
	ob.add(10, 20);
	ob.add(10,20 ,5);
}
}