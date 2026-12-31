
package studentgradingmanagementsystem;

import controller.UserController;
import java.util.Scanner;

public class CreateAdmin {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("CREATE ADMINISTRATOR ACCOUNT");

        System.out.print("Username: ");
        String username = input.nextLine();

        System.out.print("Password: ");
        char[] password = input.nextLine().toCharArray();

        UserController controller = new UserController();

        boolean success = controller.createUser(
                username,
                password,
                "ADMIN",
                null
        );

        java.util.Arrays.fill(password, ' ');

        if (success) {
            System.out.println("Administrator account created successfully!");
        } else {
            System.out.println("Account creation failed!");
        }

        input.close();
    }
}
