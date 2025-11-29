package javapackage;

public class FirstProgram {

	public static void main(String[] args) {
	
		System.out.println("HARI");
		System.out.println("piravom");
		System.out.println("Master of Computer Science");
		FirstProgram ob=new FirstProgram();
		ob.add();
		ob.sub();
		ob.mul();;
		ob.div();
	}
	public void add() {
		int a=20,b=90;
		int c;
		c=a+b;
		System.out.println(c);
	}
	public void sub() {
		int a=20,b=90;
		int c;
		c=b-a;
		System.out.println(c);
	}
	public void mul() {
		int a=2,b=9;
		int c;
		c=a*b;
		System.out.println(c);
	}
	public void div() {
		int a=6,b=2;
		int c;
		c=a/b;
		System.out.println(c);
	}

}