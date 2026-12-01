package JAVA_PE1;

import java.time.LocalDate;

public class Subscription {
    private int id;
    private String serviceName;
    private String planType;
    private String frequency;
    private double charge;
    private LocalDate activationDate;
    private LocalDate expiryDate;
    private String renewalPreference;
    private String status;

    public Subscription(int id, String serviceName, String planType, String frequency,
                        double charge, LocalDate activationDate, LocalDate expiryDate,
                        String renewalPreference) {
        this.id = id;
        this.serviceName = serviceName;
        this.planType = planType;
        this.frequency = frequency;
        this.charge = charge;
        this.activationDate = activationDate;
        this.expiryDate = expiryDate;
        this.renewalPreference = renewalPreference;
        this.status = "ACTIVE";
    }

    public int getId() {
        return id;
    }

    public String getServiceName() {
        return serviceName;
    }

    public String getPlanType() {
        return planType;
    }

    public String getFrequency() {
        return frequency;
    }

    public double getCharge() {
        return charge;
    }

    public LocalDate getActivationDate() {
        return activationDate;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public String getRenewalPreference() {
        return renewalPreference;
    }

    public String getStatus() {
        return status;
    }

    public void setCharge(double charge) {
        this.charge = charge;
    }

    public void setExpiryDate(LocalDate expiryDate) {
        this.expiryDate = expiryDate;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void display() {
        System.out.println("ID: " + id
                + " | " + serviceName
                + " | " + planType
                + " | " + frequency
                + " | Rs." + charge
                + " | Start: " + activationDate
                + " | Expiry: " + expiryDate
                + " | " + renewalPreference
                + " | " + status);
    }
}
