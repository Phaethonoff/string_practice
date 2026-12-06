import java.util.Scanner;

public class Task12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a word: ");
        String word = sc.next();
        char best = word.charAt(0);
        int bestCount = 0;

        for (int i = 0; i < word.length(); i++) {
            int count = 0;
            for (int j = 0; j < word.length(); j++) {
                if (word.charAt(j) == word.charAt(i)) {
                    count++;
                }
            }
            if (count > bestCount) {
                bestCount = count;
                best = word.charAt(i);
            }
        }

        System.out.println("Most frequent character: " + best);
        System.out.println("Count: " + bestCount);
    }
}
