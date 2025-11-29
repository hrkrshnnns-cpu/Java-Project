package scannerclass;

public class method {

		public static void main(String[] args) {
		method ob=new method();
		ob.add();
		ob.div();
		int subans=ob.sub(50,30);
		System.out.println(subans);
		System.out.println(ob.mul());
		}
		//Method without return type and without arguments
		public void add()
		{
			int a=10,b=20;
			int c=a+b;
			System.out.println(c);
		}
		//Method without return type and with arguments
		public int sub(int a,int b)
		{
			int c=a-b;
			return c;
		}
		//Method with return type and without arguments
		public int mul()
		{
		int a=10,b=20;
		int c=a*b;
		return c ;
				
		}
		public void div()
		{
			double a=10;
		 double	b=2;
		double c=a/b;
		System.out.println(c);
		}

	}

