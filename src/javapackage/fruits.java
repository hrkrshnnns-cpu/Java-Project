package javapackage;

public class fruits {
	String colour;
	int price;
	static String brandName="AMAZON";
	public static void main(String[] args) {
		System.out.println("--ORANGE--");
		fruits orange=new fruits();
		System.out.println(orange.colour="Orange");
		System.out.println(orange.price=150);
		System.out.println(fruits.brandName);
		System.out.println();
		
		System.out.println("--APPLE--");
		fruits apple=new fruits();
		System.out.println(apple.colour="RED");
		System.out.println(apple.price=180);
		System.out.println(fruits.brandName);
		System.out.println();
		
		System.out.println("--GRAPES--");
		fruits grapes=new fruits();
		System.out.println(grapes.colour="Purple");
		System.out.println(grapes.price=120);
		System.out.println(fruits.brandName);
		System.out.println();
		
		System.out.println("--MANGO--");
		fruits mango=new fruits();
		System.out.println(mango.colour="Yellow");
		System.out.println(mango.price=130);
		System.out.println(fruits.brandName);
		System.out.println();
		
		
		

	}

}