
import java.util.Scanner;

public class task14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a word: ");
        String word = sc.nextLine();

        String encoded = "";

        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);

            if (ch >= 'A' && ch <= 'Y') {
                ch++;
            } else if (ch == 'Z') {
                ch = 'A';
            }

            encoded += ch;
        }

        System.out.println("Encoded word: " + encoded);
    }
}

