import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static final ArrayList<Assignment> assignments = new ArrayList<>();
    static final ArrayList<TimeSlot> availableSlots = new ArrayList<>();

    static void printMenu() {
        String ret = "\n<== Assignment Scheduler ==>\n";
        ret += "1. Add assignment\n";
        ret += "2. View assignments\n";
        ret += "3. Edit assignment\n";
        ret += "4. Remove assignment\n";
        ret += "5. Add availability\n";
        ret += "6. View availability\n";
        ret += "7. Remove availability\n";
        ret += "8. Generate schedule\n";
        ret += "9. Complete assignment\n";
        ret += "0. Exit\n";
        ret += "Choice: ";
        System.out.println(ret);
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while(true) {
            printMenu();

            switch(scanner.nextLine().trim()) {
                case "1" -> System.out.println("Add assignments");
                case "2" -> System.out.println("View assignments");
                case "3" -> System.out.println("Edit assignments");
                case "4" -> System.out.println("Remove assignment");
                case "5" -> System.out.println("Add availability");
                case "6" -> System.out.println("View availability");
                case "7" -> System.out.println("Remove availability");
                case "8" -> System.out.println("Generate schedule");
                case "9" -> System.out.println("Complete assignment");
                case "0" -> {
                    scanner.close();
                    return;
                }
                default -> System.out.println("Invalid choice");
            }
        }
    }
}