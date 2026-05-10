import service.AuthService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        AuthService authService =
                new AuthService();

        while (true) {

            System.out.println("\n=== MENU ===");

            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Username: ");
                    String regUser =
                            scanner.nextLine();

                    System.out.print("Password: ");
                    String regPass =
                            scanner.nextLine();

                    boolean registered =
                            authService.register(
                                    regUser,
                                    regPass
                            );

                    if (registered) {
                        System.out.println(
                                "Register successful!"
                        );
                    } else {
                        System.out.println(
                                "Register failed!"
                        );
                    }

                    break;

                case 2:

                    System.out.print("Username: ");
                    String logUser =
                            scanner.nextLine();

                    System.out.print("Password: ");
                    String logPass =
                            scanner.nextLine();

                    boolean logged =
                            authService.login(
                                    logUser,
                                    logPass
                            );

                    if (logged) {
                        System.out.println(
                                "Login successful!"
                        );
                    } else {
                        System.out.println(
                                "Invalid credentials!"
                        );
                    }

                    break;

                case 3:
                    System.exit(0);

                default:
                    System.out.println(
                            "Invalid option"
                    );
            }
        }
    }
}