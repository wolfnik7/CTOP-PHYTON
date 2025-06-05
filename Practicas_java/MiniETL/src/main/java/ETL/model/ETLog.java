package ETL.model;

import java.time.LocalDateTime;

public class ETLog {
    private String level;
    private String message;
    private LocalDateTime timestamp;
    private String process;
    private String exception;

    public ETLog(String level, String message, String process) {
        this.level = level;
        this.message = message;
        this.process = process;
        this.timestamp = LocalDateTime.now();
    }

    public ETLog(String level, String message, String process, Throwable throwable) {
        this(level, message, process);
        this.exception = throwable != null ? throwable.getMessage() : null;
    }


    public String getLevel() { return level; }
    public void setLevel(String level) { this.level = level; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }

    public String getProcess() { return process; }
    public void setProcess(String process) { this.process = process; }

    public String getException() { return exception; }
    public void setException(String exception) { this.exception = exception; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("[%s] %s - %s: %s",
                level, timestamp.toString(), process, message));
        if (exception != null) {
            sb.append(" | Exception: ").append(exception);
        }
        return sb.toString();
    }
}
