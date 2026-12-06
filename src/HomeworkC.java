import java.util.Scanner;

public class HomeworkC {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a word: ");
        String word = sc.next();
        String result = "";

        for (int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);
            if (word.indexOf(c) == i) {
                int count = 0;
                for (int j = 0; j < word.length(); j++) {
                    if (word.charAt(j) == c) {
                        count++;
                    }
                }
                if (result.length() > 0) {
                    result += ", ";
                }
                result += c + ":" + count;
            }
        }

        System.out.println(result);
    }
}
