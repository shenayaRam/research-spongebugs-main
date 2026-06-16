import java.util.Scanner;

class C300999 {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Enter your name:");
        String userName = scanner.nextLine();
        System.out.println("Welcome, " + userName);
    }
}