import java.util.Scanner;

public class oops1 {
    String name;
    int Roll_no;

    public void printdata() {
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + Roll_no);
    }

    public static void main(String[] args) {
        oops1 std1 = new oops1();
        oops1 std2 = new oops1();

        std1.name = "Ram";
        std1.Roll_no = 646;
        std1.printdata();

        std2.name = "Shyam";
        std2.Roll_no = 20;
        std2.printdata();

        int code = 832101;

        Scanner sc = new Scanner(System.in);

        System.out.println("\nChoose input method:");
        System.out.println("1. Enter code manually");
        System.out.println("2. Use camera (simulated)");

        int choice = sc.nextInt();

        int inputCode;

        if (choice == 1) {
            System.out.println("Enter your code:");
            inputCode = sc.nextInt();
        } else if (choice == 2) {
            // Simulate camera scan by auto-filling correct code
            System.out.println("Scanning via camera...");
            inputCode = code; // simulate correct code from camera
        } else {
            System.out.println("Invalid choice. Exiting.");
            sc.close();
            return;
        }

        if (inputCode == code) {
            System.out.println("✅ Access Granted: GO INSIDE");
        } else {
            System.out.println("❌ YOU ARE WRONG");
            System.out.println("⚠️ THIS IS YOUR LAST CHANCE");
            System.out.println("PROVE YOURSELF");
            System.out.println("ENTER THE RIGHT CODE:");
            int retryCode = sc.nextInt();

            if (retryCode == code) {
                System.out.println("✅ Access Granted: GOO");
            } else {
                System.out.println("🔥 FIREEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEE");
            }
        }

        sc.close();
    }
}