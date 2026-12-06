import java.util.Scanner;

public class HomeworkA {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter password: ");
        String password = sc.nextLine();
        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasDigit = false;

        for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);
            if (c >= 'A' && c <= 'Z') {
                hasUpper = true;
            }
            if (c >= 'a' && c <= 'z') {
                hasLower = true;
            }
            if (c >= '0' && c <= '9') {
                hasDigit = true;
            }
        }

        if (password.length() < 8) {
            System.out.println("Password must have at least 8 characters");
        }
        if (!hasUpper) {
            System.out.println("Password must have an uppercase letter");
        }
        if (!hasLower) {
            System.out.println("Password must have a lowercase letter");
        }
        if (!hasDigit) {
            System.out.println("Password must have a digit");
        }

        if (password.length() >= 8 && hasUpper && hasLower && hasDigit) {
            System.out.println("Password is valid");
        } else {
            System.out.println("Password is not valid");
        }
    }
}
