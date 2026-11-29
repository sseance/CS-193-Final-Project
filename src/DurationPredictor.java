import java.util.ArrayList;

public class DurationPredictor {
    static int predictDuration(Assignment assignment, ArrayList<Assignment> assignments) {
        double totalRatio = 0;
        int count = 0;

        for(Assignment previous : assignments) {
            if(previous.isCompleted() && previous.category.equalsIgnoreCase(assignment.category)
                    && previous.difficulty == assignment.difficulty && previous.estimatedMinutes > 0) {
                totalRatio += (double) previous.actualMinutes / previous.estimatedMinutes;
                count++;
            }
        }

        // Fall back to the user's estimate when no comparable history exists.
        if(count == 0) {
            return assignment.estimatedMinutes;
        }

        // Learn relative estimation errors rather than assuming all tasks have the same length.
        return Math.max(1, (int) Math.round(assignment.estimatedMinutes * (totalRatio / count)));
    }
}