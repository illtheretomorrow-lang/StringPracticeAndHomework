
import java.util.Scanner;

public class task15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a word: ");
        String word = sc.nextLine();

        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);

            boolean alreadyCounted = false;

            for (int j = 0; j < i; j++) {
                if (word.charAt(j) == ch) {
                    alreadyCounted = true;
                    break;
                }
            }

            if (!alreadyCounted) {
                int count = 0;

                for (int j = 0; j < word.length(); j++) {
                    if (word.charAt(j) == ch) {
                        count++;
                    }
                }

                System.out.println(ch + ": " + count);
            }
        }
    }
}

