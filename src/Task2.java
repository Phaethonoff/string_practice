import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter username: ");
        String username = sc.nextLine();

        if (username.length() >= 5 && !username.contains(" ")) {
            System.out.println("Username is valid");
        } else {
            System.out.println("Username is not valid");
        }
    }
}
