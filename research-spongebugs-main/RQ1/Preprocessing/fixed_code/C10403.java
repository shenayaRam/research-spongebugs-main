import java.util.Scanner;

class C10403 {
    private C10403() {}

    public static final String txtUserName = "txtUserName";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your username: ");
        String userName = scanner.nextLine();
        System.out.println("Hello, " + userName + "!");
    }
}