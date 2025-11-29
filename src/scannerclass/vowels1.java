package scannerclass;
public class vowels1 {
	public static void main(String[] args)
	{
	String s = "luminar technolab";
    int[] counts = new int[5];
    for (char ch : s.toLowerCase().toCharArray()) {
        switch(ch) {
            case 'a': counts[0]++; break;
            case 'e': counts[1]++; break;
            case 'i': counts[2]++; break;
            case 'o': counts[3]++; break;
            case 'u': counts[4]++; break;
        }
    }
    int total = counts[0]+counts[1]+counts[2]+counts[3]+counts[4];
    System.out.println("Total vowels: " + total);
    System.out.printf("a:%d e:%d i:%d o:%d u:%d%n", counts[0],counts[1],counts[2],counts[3],counts[4]);
}
}