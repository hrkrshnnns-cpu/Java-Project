package scannerclass;

public class melcow {
public static void main(String[] args)
{
	String s="hello world";
	String s1="hello";
			String s2="world";
			//equals
			System.out.println(s.equals(s1));
			System.out.println(s1.equals(s2));
			System.out.println(s1.equalsIgnoreCase(s2));
			//concat
			System.out.println(s1.concat(s1));
			System.out.println(3+2+s1+5+9);
			//contains
			System.out.println(s.contains("abc"));
			System.out.println();
		    //starts with&&ends with
			System.out.println(s.startsWith("hello"));
			System.out.println(s.endsWith("world"));
			System.out.println();
			//uppercase && lowercase
			System.out.println(s.toUpperCase());
			System.out.println(s.toLowerCase());
			//charAt
			System.out.println(s1.charAt(1));
			//trim
			String s3="melcow";
			System.out.println(s3.trim());
			//length
			System.out.println(s3.length());
			//replace
			System.out.println(s.replace("hello","hai"));
			//tochararray
			String s4="hello july";
			char[]c=s4.toCharArray();
			for(char temp:c)
			{
				System.out.println(temp);
			}
			//split
			String st="new string method";
			String[] stArray=st.split("  ");
			for(String top:stArray)
			{
			System.out.println(top);
				
			
}
}
}
