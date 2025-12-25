import java.util.Scanner;

public class MainProgram {
    public void runProgram() {
        Scanner x = new Scanner(System.in);
        Group5 group = new Group5();

        System.out.println("\nGroup 5");
        System.out.println("[1] Main Form");
        System.out.println("[2] Show group members");
        System.out.print("Enter your choice: ");

        int choice = x.nextInt();

        switch (choice) {
            case 1:
                x.close();
                return;
            case 2:
                group.displayGroupMembers();
                break;
            default:
                System.out.println("Invalid choice. Please enter 1 or 2.");
                break;
        }
    }
}
