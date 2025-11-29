package scannerclass;

class std {
private int stid;
private String Name;
public int getStid() {
	return stid;
}
public void setStid(int stid) {
	this.stid = stid;
}
public String getName() {
	return Name;
}
public void setName(String name) {
   this.Name = name;
}
 
 }
 public class student5
 {
	 public static void main(String[] args)
	 {
		 std ob=new std();
		 ob.setStid(101);
		 System.out.println(ob.getStid());
	 }
 }
