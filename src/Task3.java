import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter email: ");
        String email = sc.nextLine();

        if (email.endsWith("@university.edu")) {
            System.out.println("This is a university email");
        } else {
            System.out.println("This is not a university email");
        }
    }
}
