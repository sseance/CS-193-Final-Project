import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;

public class Main {
    static final ArrayList<Assignment> assignments = new ArrayList<>();
    static final ArrayList<TimeSlot> availableSlots = new ArrayList<>();
    static final Scanner scanner = new Scanner(System.in);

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
        System.out.print(ret);
    }

    static String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    static int readInt(String prompt, int min, int max) {
        while(true) {
            try {
                int value = Integer.parseInt(readString(prompt));
                if(value >= min && value <= max) {
                    return value;
                }
            } catch(NumberFormatException e) {
                // Invalid input is handled by the shared error message below.
            }
            System.out.println("Enter an integer between " + min + " and " + max + ".");
        } 
    }

    static LocalDateTime readDateTime(String prompt) {
        while(true) {
            try {
                return LocalDateTime.parse(readString(prompt).replace(" ", "T")).withSecond(0).withNano(0);
            } catch(DateTimeParseException e) {
                System.out.println("Use YYYY-MM-DD HH:MM.");
            }
        }
    }

    static Assignment readAssignment() {
        String name = readField("Name: ");
        String category = readField("Category: ");
        LocalDateTime deadline = readDateTime("Deadline (YYYY-MM-DD HH:MM): ");
        int difficulty = readInt("Difficulty (1-5): ", 1, 5);
        int estimatedMinutes = readInt("Estimated minutes: ", 1, Integer.MAX_VALUE);

        return new Assignment(name, category, deadline, difficulty, estimatedMinutes);
    }

    static void addAssignment() {
        assignments.add(readAssignment());
        System.out.println("Assignment added.");
    }

    static void viewAssignments() {
        if(assignments.isEmpty()) {
            System.out.println("No assignments.");
            return;
        }
        for(int i = 0; i < assignments.size(); i++) {
            System.out.println((i + 1) + ". " + assignments.get(i));
        }
    }

    static int selectAssignment() {
        viewAssignments();

        if(assignments.isEmpty()) {
            return -1;
        }
        // Displays using first index being 1, internally converts to 0 indexed
        return readInt("Assignment number (0 to cancel): ", 0, assignments.size()) - 1;
    }

    static void editAssignment() {
        int index = selectAssignment();
        if(index == -1) {
            return;
        }
        Assignment updated = readAssignment();
        // Preserve completion history when editing assignment details.
        updated.actualMinutes = assignments.get(index).actualMinutes;
        assignments.set(index, updated);
        System.out.println("Assignment updated.");
    }

    static void removeAssignment() {
        int index = selectAssignment();
        if(index == -1) {
            return;
        }
        assignments.remove(index);
        System.out.println("Assignment removed.");
    }

    static void addAvailability() {
        LocalDateTime start = readDateTime("Start (YYYY-MM-DD HH:MM): ");
        LocalDateTime end = readDateTime("End (YYYY-MM-DD HH:MM): ");
        if(!end.isAfter(start)) {
            System.out.println("End must be after start.");
            return;
        }
        availableSlots.add(new TimeSlot(start, end));
        System.out.println("Availability added.");
    }

    static void viewAvailability() {
        if(availableSlots.isEmpty()) {
            System.out.println("No availability.");
            return;
        }
        for(int i = 0; i < availableSlots.size(); i++) {
            System.out.println((i + 1) + ". " + availableSlots.get(i));
        }
    }

    static void removeAvailability() {
        viewAvailability();
        if(availableSlots.isEmpty()) {
            return;
        }
        int index = readInt("Time slot number (0 to cancel): ", 0, availableSlots.size()) - 1;
        if(index == -1) {
            return;
        }
        availableSlots.remove(index);
        System.out.println("Availability removed.");
    }

    static void completeAssignment() {
        int index = selectAssignment();
        if(index == -1) {
            return;
        }
        Assignment assignment = assignments.get(index);
        if(assignment.isCompleted()) {
            System.out.println("Assignment is already completed.");
            return;
        }
        assignment.actualMinutes = readInt("Actual minutes taken: ", 1, Integer.MAX_VALUE);
        System.out.println("Assignment completed.");
    }

    static String readField(String prompt) {
        while(true) {
            String value = readString(prompt);
            // restrict delimiters so CSV records can be parsed without escaping
            if(!value.isEmpty() && !value.contains(",") && !value.contains("\"")) {
                return value;
            }
            System.out.println("Input cannot be empty or contains commas or quotes");
        }
    }

    public static void main(String[] args) {
        DataManager.load(assignments, availableSlots);
        while(true) {
            printMenu();

            switch(scanner.nextLine().trim()) {
                case "1" -> addAssignment();
                case "2" -> viewAssignments();
                case "3" -> editAssignment();
                case "4" -> removeAssignment();
                case "5" -> addAvailability();
                case "6" -> viewAvailability();
                case "7" -> removeAvailability();
                case "8" -> Scheduler.generateSchedule(assignments, availableSlots);
                case "9" -> completeAssignment();
                case "0" -> {
                    scanner.close();
                    return;
                }
                default -> System.out.println("Invalid choice");
            }
            DataManager.save(assignments, availableSlots);
        }
    }
}