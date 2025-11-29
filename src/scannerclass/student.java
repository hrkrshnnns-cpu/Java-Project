package scannerclass;

public class student {
	    int id;
	    String name;

	    student(int i, String n) {
	      this.id = i;
	       this.name = n;
	    }
	public void display()
	{
		System.out.println(id);
		System.out.println(name);
	}

	    public static void main(String[] args) {
	        student s1 = new student(101, "Alice");
	        System.out.println(s1.id + " " + s1.name);
	    }
	}

