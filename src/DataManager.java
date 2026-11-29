import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.time.LocalDateTime;

public class DataManager {
    static final String ASSIGNMENTS_FILE = "data/assignments.csv";
    static final String AVAILABILITY_FILE = "data/availability.csv";

    static void saveAssignments(ArrayList<Assignment> assignments) {
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(ASSIGNMENTS_FILE))) {
            writer.write("name,category,deadline,difficulty,estimatedMinutes,actualMinutes\n");

            for(Assignment assignment : assignments) {
                String ret = assignment.name;
                ret += "," + assignment.category;
                ret += "," + assignment.deadline;
                ret += "," + assignment.difficulty;
                ret += "," + assignment.estimatedMinutes;
                ret += "," + assignment.actualMinutes;
                writer.write(ret);
                writer.newLine();
            }
        } catch(IOException e) {
            System.out.println("Could not save assignments: " + e.getMessage());
        }
    }

    static void saveAvailability(ArrayList<TimeSlot> availableSlots) {
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(AVAILABILITY_FILE))) {
            writer.write("start,end\n");

            for(TimeSlot slot : availableSlots) {
                writer.write(slot.start + "," + slot.end);
                writer.newLine();
            }
        } catch(IOException e) {
            System.out.println("Could not save availability: " + e.getMessage());
        }
    }

    static void loadAssignments(ArrayList<Assignment> assignments) {
        if(!new File(ASSIGNMENTS_FILE).exists()) {
            return;
        }

        try(BufferedReader reader = new BufferedReader(new FileReader(ASSIGNMENTS_FILE))) {
            reader.readLine();
            String line;

            while((line = reader.readLine()) != null) {
                try {
                    String[] fields = line.split(",", -1);
                    if(fields.length != 6) {
                        throw new IllegalArgumentException("Invalid assignment format");
                    }

                    String name = fields[0];
                    String category = fields[1];
                    LocalDateTime deadline = LocalDateTime.parse(fields[2]);
                    int difficulty = Integer.parseInt(fields[3]);
                    int estimatedMinutes = Integer.parseInt(fields[4]);
                    int actualMinutes = Integer.parseInt(fields[5]);

                    Assignment assignment = new Assignment(name, category, deadline, difficulty, estimatedMinutes);
                    assignment.actualMinutes = actualMinutes;
                    assignments.add(assignment);
                } catch(RuntimeException e) {
                    // Skip malformed records so valid assignments can still be loaded.
                    System.out.println("Skipping invalid assignment: " + line);
                }
            }
        } catch(IOException e) {
            System.out.println("Could not load assignments: " + e.getMessage());
        }
    }

    static void loadAvailability(ArrayList<TimeSlot> availableSlots) {
        if(!new File(AVAILABILITY_FILE).exists()) {
            return;
        }

        try(BufferedReader reader = new BufferedReader(new FileReader(AVAILABILITY_FILE))) {
            reader.readLine();
            String line;

            while((line = reader.readLine()) != null) {
                try {
                    String[] fields = line.split(",", -1);
                    if(fields.length != 2) {
                        throw new IllegalArgumentException("Invalid time slot format");
                    }

                    LocalDateTime start = LocalDateTime.parse(fields[0]);
                    LocalDateTime end = LocalDateTime.parse(fields[1]);
                    availableSlots.add(new TimeSlot(start, end));
                } catch(RuntimeException e) {
                    System.out.println("Skipping invalid time slot: " + line);
                }
            }
        } catch(IOException e) {
            System.out.println("Could not load availability: " + e.getMessage());
        }
    }

    static void save(ArrayList<Assignment> assignments, ArrayList<TimeSlot> availableSlots) {
        new File("data").mkdirs();
        saveAssignments(assignments);
        saveAvailability(availableSlots);
    }

    static void load(ArrayList<Assignment> assignments, ArrayList<TimeSlot> availableSlots) {
        loadAssignments(assignments);
        loadAvailability(availableSlots);
    }
}