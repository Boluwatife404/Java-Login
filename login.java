import java.util.Scanner;
// import java.util.HashMap;


public class login {
public static void main(String[] args) {

    Scanner scanner = new Scanner(System.in);
    // HashMap<String, String> users = new HashMap<>();
    String userName, password, newPassword;
    int answer;


    System.out.println("Welcome to the Login System");
    System.out.print("Enter your username: ");
    userName = scanner.nextLine();
    System.out.print("Enter your password: ");
    password = scanner.nextLine();

    if (userName.equals("admin") && password.equals("password")) {
        System.out.println("Login successful!");
    } else {
        System.out.println("Login failed!");
        System.out.print("Do you want to reset your password? (1 for Yes, 2 for No): ");
        answer = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        if (answer == 1) {
            System.out.print("Enter your new password: ");
            newPassword = scanner.nextLine();
            if (newPassword.equals("password")) {
                System.out.println("New password cannot be the same as the old password. Password reset failed.");
            } else {
                // users.put(userName, newPassword); // In a real application, save the new password
                System.out.println("Password reset successful!");
            }
        } else {
            System.out.println("Password reset canceled.");
        }
        
    }
    // System.out.println("Hello, World!");
}
}
// javac login.java && java login