package scannerclass;
class Person
{
	String name;
	int age;
	public void personDetails()
	{
		System.out.println("Name: "+name);
		System.out.println("Age: "+age);
	}
}
class Student extends Person
{
	int std_id;
	public void display_stdnts()
	{
		System.out.println("Student Id: "+std_id);
	}
}

public class main2 {

	public static void main(String[] args) {
		Student ob=new Student();
		ob.name="Rahul";
		ob.age=24;
		ob.personDetails();
		ob.std_id=786;
		ob.display_stdnts();
		
		

	}

}