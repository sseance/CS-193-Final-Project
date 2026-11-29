import java.time.LocalDateTime;

public class Assignment {
    String name, category;
    LocalDateTime deadline;
    int difficulty, estimatedMinutes;
    int actualMinutes = -1;
    //-1 represents an incomplete assignment (so we don't need a completion variable)
    
    public Assignment(String name, String category, LocalDateTime deadline, int difficulty, int estimatedMinutes) {
        this.name = name;
        this.category = category;
        this.deadline = deadline;
        this.difficulty = difficulty;
        this.estimatedMinutes = estimatedMinutes;
    }

    public boolean isCompleted() {
        return actualMinutes >= 0;
    }

    @Override 
    public String toString() {
        String ret = name;
        ret += " | " + category;
        ret += " | Due: " + deadline;
        ret += " | " + estimatedMinutes + " min";
        ret += (isCompleted() ? " | Completed :" : "");
        return ret;
    }
}
