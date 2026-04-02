import java.util.*;

class User {
    protected String username;
    protected String password;

    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }
}

class Vault extends User {
    private String[] secrets = new String[5];
    private int count = 0;

    
    public Vault(String username, String password) {
        super(username, password);
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
        System.out.println("Password updated successfully.");
    }

    public void addSecret(String secret) {
        if (count < secrets.length) {
            secrets[count] = secret;
            count++;
            System.out.println("Secret saved.");
        } else {
            System.out.println("Vault is full.");
        }
    }

    public void showSecrets() {
        if (count == 0) {
            System.out.println("No secrets stored.");
        } else {
            System.out.println("Stored Secrets:");
            for (int i = 0; i < count; i++) {
                System.out.println((i + 1) + ". " + secrets[i]);
            }
        }
    }
}

class Security {
    public boolean login(String input, String actual) {
        if (input.equals(actual)) {
            System.out.println("Login successful.");
            return true;
        } else {
            System.out.println("Incorrect password.");
            return false;
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Vault vault = new Vault("admin", "1234");
        Security security = new Security();

        boolean isLoggedIn = false;
        int choice;

        while (true) {
            System.out.println("\n=== CyberVault Menu ===");
            System.out.println("1. Login");
            System.out.println("2. Add Secret");
            System.out.println("3. View Secrets");
            System.out.println("4. Change Password");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter password: ");
                    String pass = sc.next();
                    isLoggedIn = security.login(pass, vault.getPassword());
                    break;

                case 2:
                    if (isLoggedIn) {
                        System.out.print("Enter secret: ");
                        String sec = sc.next();
                        vault.addSecret(sec);
                    } else {
                        System.out.println("Please login first.");
                    }
                    break;

                case 3:
                    if (isLoggedIn) {
                        vault.showSecrets();
                    } else {
                        System.out.println("Please login first.");
                    }
                    break;

                case 4:
                    if (isLoggedIn) {
                        System.out.print("Enter new password: ");
                        String newPass = sc.next();
                        vault.setPassword(newPass);
                    } else {
                        System.out.println("Please login first.");
                    }
                    break;

                case 5:
                    System.out.println("Exiting program.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

            if (choice == 5) {
                break;
            }
        }
    }
}
