package scannerclass;

public class bank1 {
	   
	    int accountNumber;
	    String accountName;
	    double balance;

	    bank1(int accNo, String accName, double bal) {
	       this.accountNumber = accNo;
	      this.accountName = accName;
	      this.balance = bal;
	    }

	    // display account details
	    void displayDetails() {
	        System.out.println("Account Number: " + accountNumber);
	        System.out.println("Account Name  : " + accountName);
	        System.out.println("Balance       : ₹" + balance);
	        System.out.println("--------------------------------");
	    }
	

	    public static void main(String[] args) {
	        
	        bank1 acc1 = new bank1(1001, "Harikrishnan", 25000.50);
	        bank1 acc2 = new bank1(1002, "Hari govind", 40000.75);
	        bank1 acc3 = new bank1(1003, "kessia kurian", 15000.00);

	        
	        acc1.displayDetails();
	        acc2.displayDetails();
	        acc3.displayDetails();
	    }
	}
	


