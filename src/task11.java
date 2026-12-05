
import java.util.Scanner;

public class task11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String text = sc.nextLine().trim();

        int count = 0;

        if (!text.isEmpty()) {
            String[] words = text.split("\\s+");
            count = words.length;
        }

        System.out.println("Number of words: " + count);
    }
}
