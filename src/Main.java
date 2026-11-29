import java.time.LocalDateTime;
public class Main {
    public static void main(String[] args) {
        Assignment a = new Assignment("Homework 10", "Math", LocalDateTime.parse("2026-12-03T23:59"), 3, 90);
        TimeSlot t = new TimeSlot(LocalDateTime.parse("2026-12-01T14:00"), LocalDateTime.parse("2026-12-01T16:00"));
        System.out.println(a);
        System.out.println(t);
        System.out.println(t.minutes());        
    }
}