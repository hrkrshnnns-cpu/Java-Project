package scannerclass;


class Member {
 String name;
 int age;
 String phoneNo;
 String address;
 double salary;

 void printDetails() {
     System.out.println("Name     : " + name);
     System.out.println("Age      : " + age);
     System.out.println("Phone No : " + phoneNo);
     System.out.println("Address  : " + address);
     System.out.println("Salary   : ₹" + salary);
 }
}

class Employee extends Member {
 String specialization;
 String department;
 void printEmployeeDetails() {
     System.out.println("\n---- Employee Details ----");
     System.out.println("Specialization : " + specialization);
 System.out.println("Department : " + department);
 }
}

class Manager extends Member {
 String department;
 String specialization;
 void printManagerDetails() {
     System.out.println("\n---- Manager Details ----"); 
     System.out.println("Department : " + department);
     System.out.println("Specialization : " + specialization);
 }   
}

public class Test3 {
 public static void main(String[] args) {

     Employee emp = new Employee();
     emp.name = "Harikrishnan";
     emp.age = 25;
     emp.phoneNo = "9876543210";
     emp.address = "Kochi, Kerala";
     emp.salary = 45000.50;
     emp.specialization = "Software Development";
     emp.department ="IT Department";
    
     Manager mgr = new Manager();
     mgr.name = "pooja";
     mgr.age = 23;
     mgr.phoneNo = "9123456780";
     mgr.address = "Banglore, Karnataka";
     mgr.salary = 75000.75;
     mgr.department = "IT Department";
     mgr.specialization ="Software Testing";
    
     emp.printEmployeeDetails();
     emp.printDetails();
     mgr.printManagerDetails();
     mgr.printDetails();
 }
} 


