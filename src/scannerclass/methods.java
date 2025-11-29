package scannerclass;

public class methods 
	{
	   
	    public void add() {
	        int a=10,b=20;
	        int c=a+b;
	       
	   
	        System.out.println(c);
	     
	    }
	    public void sub() {
	        int a=50,b=30;
	        int c=a-b;
	        
	        System.out.println(c);
	    }
	    public void mul() {
	        int a=50,b=30;
	        int c=a*b;
	        
	        System.out.println(c);
	    }
	        
	    public static void main(String[] args) {
	        
	     
	        methods obj = new methods();
	        
	        obj.add(); 
	        obj.sub();
	        
	}

}