import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first name: ");
        String first = sc.next();
        System.out.print("Enter last name: ");
        String last = sc.next();

        String initials = first.charAt(0) + "." + last.charAt(0) + ".";
        System.out.println(initials.toUpperCase());
    }
}
