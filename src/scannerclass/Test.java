package scannerclass;

class vehicle {
	
	 public void   vehicle1() {
	        System.out.println("This is a Vehicle");
	    }
	
}
	class Car extends vehicle {
	   public void  Car1() {
	        System.out.println("This Vehicle is Car");
	    }
	}

	public class Test {
	    public static void main(String[] args) {
	        Car obj= new Car();
	        obj.vehicle1();
	        obj.Car1();
	        
	    }
	    }
	
	


