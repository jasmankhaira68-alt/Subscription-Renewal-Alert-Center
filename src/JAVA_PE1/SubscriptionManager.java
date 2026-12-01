package JAVA_PE1;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class SubscriptionManager {
    private SubscriptionStorage storage = new SubscriptionStorage();

    public boolean isValidFrequency(String frequency) {
        return frequency.equals("MONTHLY") || frequency.equals("QUARTERLY") || frequency.equals("YEARLY");
    }

    public boolean isValidPreference(String preference) {
        return preference.equals("AUTO") || preference.equals("MANUAL");
    }

    public int getMonths(String frequency) {
        if (frequency.equals("MONTHLY")) {
            return 1;
        }
        if (frequency.equals("QUARTERLY")) {
            return 3;
        }
        return 12;
    }

    public double getMonthlyCost(Subscription s) {
        return s.getCharge() / getMonths(s.getFrequency());
    }

    public long getDaysLeft(Subscription s) {
        return ChronoUnit.DAYS.between(LocalDate.now(), s.getExpiryDate());
    }

    public Subscription addSubscription(String name, String plan, String frequency,
                                        double charge, LocalDate activationDate, String preference) {
        int id = storage.getNextId();
        LocalDate expiry = activationDate.plusMonths(getMonths(frequency));
        Subscription s = new Subscription(id, name, plan, frequency, charge, activationDate, expiry, preference);
        storage.saveSubscription(s);
        addLog(id, "REGISTERED", "Charge Rs." + charge + ", expiry " + expiry);
        return s;
    }

    public String recordRenewal(int id) {
        Subscription s = storage.findById(id);
        if (s == null) {
            return "Subscription not found.";
        }
        if (s.getStatus().equals("CANCELLED")) {
            return "Cannot renew a cancelled subscription.";
        }
        LocalDate oldExpiry = s.getExpiryDate();
        LocalDate newExpiry = oldExpiry.plusMonths(getMonths(s.getFrequency()));
        s.setExpiryDate(newExpiry);
        storage.updateSubscription(s);
        addLog(id, "RENEWED", "Expiry " + oldExpiry + " -> " + newExpiry);
        return "Renewed. New expiry date: " + newExpiry;
    }

    public String cancelSubscription(int id) {
        Subscription s = storage.findById(id);
        if (s == null) {
            return "Subscription not found.";
        }
        if (s.getStatus().equals("CANCELLED")) {
            return "Already cancelled.";
        }
        s.setStatus("CANCELLED");
        storage.updateSubscription(s);
        addLog(id, "CANCELLED", "Subscription cancelled");
        return "Subscription cancelled.";
    }

    public String changeCost(int id, double newCharge) {
        Subscription s = storage.findById(id);
        if (s == null) {
            return "Subscription not found.";
        }
        if (newCharge <= 0) {
            return "Charge must be greater than 0.";
        }
        double oldCharge = s.getCharge();
        s.setCharge(newCharge);
        storage.updateSubscription(s);
        addLog(id, "COST CHANGED", "Rs." + oldCharge + " -> Rs." + newCharge);
        return "Cost updated.";
    }

    private void addLog(int id, String action, String details) {
        LogEntry entry = new LogEntry(id, LocalDate.now(), action, details);
        storage.saveLog(entry);
    }

    public List<Subscription> getActiveSubscriptions() {
        List<Subscription> active = storage.getAllSubscriptions().stream()
                .filter(s -> s.getStatus().equals("ACTIVE"))
                .toList();
        return active;
    }

    public void showExpiringWithin(int days) {
        LocalDate limit = LocalDate.now().plusDays(days);
        List<Subscription> expiring = getActiveSubscriptions().stream()
                .filter(s -> !s.getExpiryDate().isAfter(limit))
                .toList();

        if (expiring.isEmpty()) {
            System.out.println("No subscriptions expiring within " + days + " days.");
            return;
        }
        System.out.println("--- Expiring within " + days + " days ---");
        for (Subscription s : expiring) {
            s.display();
            System.out.println("   Days left: " + getDaysLeft(s));
        }
    }

    public void showMonthlyExpenseReport() {
        List<Subscription> active = getActiveSubscriptions();
        System.out.println("--- Monthly Recurring Expenses ---");
        for (Subscription s : active) {
            System.out.printf("%s (%s, Rs.%.2f) -> Rs.%.2f per month%n",
                    s.getServiceName(), s.getFrequency(), s.getCharge(), getMonthlyCost(s));
        }
        double total = active.stream()
                .mapToDouble(s -> getMonthlyCost(s))
                .sum();
        System.out.printf("TOTAL per month: Rs.%.2f%n", total);
        System.out.printf("TOTAL per year : Rs.%.2f%n", total * 12);
    }

    public void showRenewalSchedule() {
        ArrayList<Subscription> sorted = new ArrayList<>(getActiveSubscriptions());
        sorted.sort(Comparator.comparing(Subscription::getExpiryDate));
        System.out.println("--- Renewal Schedule (earliest first) ---");
        for (Subscription s : sorted) {
            System.out.println(s.getExpiryDate() + " | " + s.getServiceName()
                    + " | Rs." + s.getCharge() + " | " + s.getRenewalPreference()
                    + " | Days left: " + getDaysLeft(s));
        }
    }

    public void showActiveSubscriptions() {
        ArrayList<Subscription> sorted = new ArrayList<>(getActiveSubscriptions());
        sorted.sort(Comparator.comparingDouble(Subscription::getCharge));
        System.out.println("--- Active Subscriptions (lowest charge first) ---");
        for (Subscription s : sorted) {
            s.display();
        }
    }

    public void showAllSubscriptions() {
        System.out.println("--- All Subscriptions ---");
        for (Subscription s : storage.getAllSubscriptions()) {
            s.display();
        }
    }

    public void showHistory() {
        System.out.println("--- History Log ---");
        for (LogEntry entry : storage.getAllLogs()) {
            entry.display();
        }
    }

    public void loadSampleData() {
        LocalDate today = LocalDate.now();
        addSubscription("Netflix", "Premium", "MONTHLY", 649, today.minusDays(25), "AUTO");
        addSubscription("Spotify", "Individual", "MONTHLY", 119, today.minusDays(10), "AUTO");
        addSubscription("Amazon Prime", "Standard", "YEARLY", 1499, today.minusMonths(11), "MANUAL");
        addSubscription("Hotstar", "Super", "QUARTERLY", 299, today.minusMonths(2), "MANUAL");
        addSubscription("Gym Membership", "Gold", "QUARTERLY", 2400, today.minusDays(40), "MANUAL");
        cancelSubscription(5);
    }
    public boolean hasData() {
        return !storage.getAllSubscriptions().isEmpty();
    }
}
