package scannerclass;

class Vehicle {
public void Vehicle1() {
        System.out.println("This is a Vehicle");
    }
}

class Bike extends Vehicle {
  public void  Car1() {
        System.out.println("This Vehicle is Car");
    }
}

class Bus extends Vehicle {
   public void Bus1() {
        System.out.println("This Vehicle is Bus");
    }
}

public class Test1 {
    public static void main(String[] args) {
        Bike c = new Bike(); 
        Bus b = new Bus(); 
        c.Car1();
        c.Vehicle1();
        b.Bus1();
        b.Vehicle1();
       
    }  
}


