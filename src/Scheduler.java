import java.util.ArrayList;
import java.util.Comparator;
import java.time.LocalDateTime;
import java.time.Duration;
import java.time.temporal.ChronoUnit;

public class Scheduler {
    static ArrayList<TimeSlot> mergeSlots(ArrayList<TimeSlot> availableSlots) {
        ArrayList<TimeSlot> sorted = new ArrayList<>(availableSlots);
        sorted.sort(Comparator.comparing(slot -> slot.start));
        ArrayList<TimeSlot> merged = new ArrayList<>();
        LocalDateTime now = LocalDateTime.now();
        // round up to avoid scheduling work in a partially elapsed minute
        if(now.getSecond() != 0 || now.getNano() != 0) {
            now = now.truncatedTo(ChronoUnit.MINUTES).plusMinutes(1);
        }
        for(TimeSlot slot : sorted) {
            if(!slot.end.isAfter(now)) {
                continue;
            }
            LocalDateTime start = slot.start.isBefore(now) ? now : slot.start;
            TimeSlot last = merged.isEmpty() ? null : merged.get(merged.size() - 1);
            // Create independent slots so scheduling does not modify original availability.
            if(last == null || start.isAfter(last.end)) {
                merged.add(new TimeSlot(start, slot.end));
            } else if(slot.end.isAfter(last.end)) {
                last.end = slot.end;
            }
        }
        return merged;
    }
    static void generateSchedule(ArrayList<Assignment> assignments, ArrayList<TimeSlot> availableSlots) {
        ArrayList<Assignment> pending = new ArrayList<>(assignments);
        pending.removeIf(Assignment::isCompleted);
        // Prevent flexible assignments from consuming time needed by urgent ones.
        pending.sort(Comparator.comparing(assignment -> assignment.deadline));
        ArrayList<TimeSlot> slots = mergeSlots(availableSlots);
        int slotIndex = 0;
        System.out.println("\n<== Generated Schedule ==>");
        for(Assignment assignment : pending) {
            long remainingMinutes = DurationPredictor.predictDuration(assignment, assignments);
            while(remainingMinutes > 0 && slotIndex < slots.size()) {
                TimeSlot slot = slots.get(slotIndex);
                if(!slot.start.isBefore(assignment.deadline)) {
                    break;
                }
                LocalDateTime end = slot.end.isBefore(assignment.deadline) ? slot.end : assignment.deadline;
                long minutes = Math.min(remainingMinutes, Duration.between(slot.start, end).toMinutes());
                if(minutes == 0) {
                    break;
                }
                LocalDateTime finish = slot.start.plusMinutes(minutes);
                System.out.println(assignment.name + " | " + slot.start + " - " + finish);
                remainingMinutes -= minutes;
                slot.start = finish;
                if(slot.minutes() == 0) {
                    slotIndex++;
                }
            }
            if(remainingMinutes > 0) {
                System.out.println("Warning: " + assignment.name + " has " + remainingMinutes + " unscheduled minutes.");
            }
        }

        if(pending.isEmpty()) {
            System.out.println("No pending assignments.");
        }
    }
}
