import java.util.Scanner;

public class HomeworkB {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text: ");
        String text = sc.nextLine();
        String result = "";

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c == 'Z') {
                result += 'A';
            } else if (c >= 'A' && c < 'Z') {
                c++;
                result += c;
            } else {
                result += c;
            }
        }

        System.out.println(result);
    }
}
