package scannerclass;

public class bankdetails {
	
	 public static void main(String[] args) {
         bankdetails obj = new bankdetails(); 
         
         obj.displayDetails();  
         obj.deposit(2000);
         obj.withdraw(1000);
	 }


	    
	    String bankName = "State Bank of India";
	    String accountHolder = "Harikrishnan N S";
	    String accountNumber = "1234567890";
	    String branch = "Kochi";
	    double balance = 50000; 

	    //  display account details
	    void displayDetails() {
	        System.out.println("----- BANK DETAILS -----");
	        System.out.println("Bank Name: " + bankName);
	        System.out.println("Account Holder: " + accountHolder);
	        System.out.println("Account Number: " + accountNumber);
	        System.out.println("Branch: " + branch);
	        System.out.println("Balance: ₹" + balance);
	    }

	    //  deposit money
	    void deposit(double amount) {
	        balance = balance + amount;
	        System.out.println("Amount Deposited: ₹" + amount);
	        System.out.println("New Balance: ₹" + balance);
	    }

	    
	   
	
	     // Withdraw money
	      public  void withdraw(double amount) {

	                balance = balance - amount;
	                System.out.println("\nWithdrawn: ₹" + amount);
	                System.out.println("Remaining Balance: ₹" + balance);
	            } 
	               

	    }
