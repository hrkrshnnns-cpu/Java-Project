package javapackage;

public class operators {
public static void main(String[] args) {

    System.out.print("Enter first number: ");
    int a = 10;

    System.out.print("Enter second number: ");
    int b = 20;
   
    // Arithmetic operations
    int sum = a + b;    
    int diff = a - b;     
    int prod = a * b;     
    int div = a / b;      
    int mod = a % b;     

    
    System.out.println("Addition: " + sum);
    System.out.println("Subtraction: " + diff);
    System.out.println("Multiplication: " + prod);
    System.out.println("Division: " + div);
    System.out.println("Remainder: " + mod);
    
   // Assignment operator
    System.out.println("Initial values: a = " + a + ", b = " + b);

    a += b;  // a = a + b
    System.out.println("a += b : " + a);

    a -= b;  // a = a - b
    System.out.println("a -= b : " + a);
    
   //Logical operator
    //Logical and
    
    if (a> 5 && b> 15) {
        System.out.println("Both conditions are true (a > 5 && b > 15)");
        
    }
    else 
    {
    	 System.out.println("Both conditions are false (a > 5 && b > 15)");
    }

    // Logical OR
    if (a < 5 || b > 15) {
        System.out.println("At least one condition is true (a < 5 || b> 15)");
        
    }
    else
    {
        System.out.println("At least one condition is false (a < 5 || b> 15)");

    }

    // Logical NOT
    if (!(a > b))
    {
    System.out.println("true!(a > b)  ");
    }
    else
    {
    	System.out.println("false!(a > b)  ");
    }
    //Unary operator

    // Pre-increment
    System.out.println("Pre-increment (++a): " + (++a));  

    // Post-increment
    System.out.println("Post-increment (a++): " + (a++)); 

    // Pre-decrement
    System.out.println("Pre-decrement (--a): " + (--a));  

    // Post-decrement
    System.out.println("Post-decrement (a--): " + (a--)); 

          
    // Relational operator
    
    System.out.println("a = " + a + ", b = " + b);

    System.out.println("a == b : " + (a == b)); 
    System.out.println("a != b : " + (a != b)); 
    System.out.println("a > b  : " + (a > b));  
    System.out.println("a < b  : " + (a < b));  
    System.out.println("a >= b : " + (a >= b)); 
    System.out.println("a <= b : " + (a <= b));
}
}