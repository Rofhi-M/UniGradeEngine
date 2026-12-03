import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class GradeAuditLog {
    private final LocalDateTime timestamp;
    private final String action;
    private final String moduleCode;
    private final String assessmentTitle;
    private final double score;

    public GradeAuditLog(String action, String moduleCode, String assessmentTitle, double score) {
        this.timestamp = LocalDateTime.now();
        this.action = action;
        this.moduleCode = moduleCode;
        this.assessmentTitle = assessmentTitle;
        this.score = score;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public String getAction() {
        return action;
    }

    public String getModuleCode() {
        return moduleCode;
    }

    public String getAssessmentTitle() {
        return assessmentTitle;
    }

    public double getScore() {
        return score;
    }

    @Override
    public String toString() {
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return "[" + timestamp.format(dtf) + "] " + action + " | " + moduleCode + " - " + assessmentTitle + " (" + score + "%)";
    }

}
