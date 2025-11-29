package scannerclass;

public class areas {

	    // Method for square (with return type)
	    public double square(double side) {
	        return side * side;
	    }

	    // Method for rectangle (with return type)
	    public double rectangle(double length, double width) {
	        return length * width;
	    }

	    // Method for triangle (without return type)
	    public void triangle() {
	    	int base=6,height=4;
	        double area = 0.5 * base * height;
	        System.out.println("Area of Triangle = " + area);
	    }

	    // Method for circle (without return type)
	    public void circle() {
	    	int radius1=3;
	        double area = 3.14 * radius1 * radius1;
	        System.out.println("Area of Circle = " + area);
	    }

	    // Main method
	    public static void main(String[] args) {
             areas obj=new areas();
             obj.triangle();
             obj.circle();
	        double sq=obj.square(4);
	        System.out.println("area of square ="+sq);
	        double rec=obj.rectangle(3, 4);
	        System.out.println("area of rectangle ="+rec);
	      
	       
	    
	      
	    }
}

