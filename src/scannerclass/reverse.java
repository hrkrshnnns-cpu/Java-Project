package scannerclass;
import java.util.Scanner;

public class reverse {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a word: ");
        String word = sc.next(); 

        String reverse = " ";

        // reverse using loop
        for (int i = word.length() - 1;
        		i >= 0; i--) {
            reverse = reverse + word.charAt(i);
        }

        System.out.println("Reversed word: " + reverse);

    
    }
}
