package scannerclass;
class Animal{
	public void animalMethod()
	{
		System.out.println("Animal Properties");
	}
}
class Lion extends Animal{
	public void lionMethod() 
	{
		System.out.println("Lion Details");
		
	}
}
class Cub extends Lion{
	public void cubMethod() 
	{
		System.out.println("Cub Details");
		
	}
}


public class animal1 {

	public static void main(String[] args) {
		Cub ob=new Cub();
		ob.animalMethod();
		ob.lionMethod();
		ob.cubMethod();
		

	}

}



