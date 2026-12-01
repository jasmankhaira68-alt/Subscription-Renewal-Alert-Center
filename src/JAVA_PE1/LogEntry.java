package JAVA_PE1;

import java.time.LocalDate;

public class LogEntry {
    private int subscriptionId;
    private LocalDate date;
    private String action;
    private String details;

    public LogEntry(int subscriptionId, LocalDate date, String action, String details) {
        this.subscriptionId = subscriptionId;
        this.date = date;
        this.action = action;
        this.details = details;
    }

    public int getSubscriptionId() {
        return subscriptionId;
    }

    public void display() {
        System.out.println(date + " | Sub ID " + subscriptionId + " | " + action + " | " + details);
    }
    public LocalDate getDate() {
        return date;
    }

    public String getAction() {
        return action;
    }

    public String getDetails() {
        return details;
    }
}
