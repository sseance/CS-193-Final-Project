import java.time.LocalDateTime;
import java.time.Duration;

public class TimeSlot {
    LocalDateTime start, end;
    
    public TimeSlot(LocalDateTime start, LocalDateTime end) {
        this.start = start;
        this.end = end;
    }

    public long minutes() {
        return Duration.between(start, end).toMinutes();
    }

    @Override 
    public String toString() {
        return start + " - " + end;
    }
}
