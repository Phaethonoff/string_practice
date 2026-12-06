import java.util.Scanner;

public class Task6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a word: ");
        String word = sc.next();

        if (word.length() >= 4) {
            System.out.println("First 3: " + word.substring(0, 3));
            System.out.println("Last 2: " + word.substring(word.length() - 2));
        } else {
            System.out.println("The word is too short");
        }
    }
}
