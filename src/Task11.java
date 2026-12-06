import java.util.Scanner;

public class Task11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text: ");
        String text = sc.nextLine();
        int count = 0;

        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) != ' ') {
                if (i == 0 || text.charAt(i - 1) == ' ') {
                    count++;
                }
            }
        }

        System.out.println("Words: " + count);
    }
}
