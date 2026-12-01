package JAVA_PE1;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class SubscriptionStorage {

    public void saveSubscription(Subscription s) {
        String sql = "INSERT INTO subscriptions (id, service_name, plan_type, frequency, charge, "
                + "activation_date, expiry_date, renewal_preference, status) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, s.getId());
            ps.setString(2, s.getServiceName());
            ps.setString(3, s.getPlanType());
            ps.setString(4, s.getFrequency());
            ps.setDouble(5, s.getCharge());
            ps.setDate(6, Date.valueOf(s.getActivationDate()));
            ps.setDate(7, Date.valueOf(s.getExpiryDate()));
            ps.setString(8, s.getRenewalPreference());
            ps.setString(9, s.getStatus());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error saving subscription: " + e.getMessage());
        }
    }

    public void updateSubscription(Subscription s) {
        String sql = "UPDATE subscriptions SET charge = ?, expiry_date = ?, status = ? WHERE id = ?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDouble(1, s.getCharge());
            ps.setDate(2, Date.valueOf(s.getExpiryDate()));
            ps.setString(3, s.getStatus());
            ps.setInt(4, s.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error updating subscription: " + e.getMessage());
        }
    }

    public Subscription findById(int id) {
        String sql = "SELECT * FROM subscriptions WHERE id = ?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return makeSubscription(rs);
            }
        } catch (SQLException e) {
            System.out.println("Error finding subscription: " + e.getMessage());
        }
        return null;
    }

    public ArrayList<Subscription> getAllSubscriptions() {
        ArrayList<Subscription> list = new ArrayList<>();
        String sql = "SELECT * FROM subscriptions ORDER BY id";
        try (Connection con = DatabaseConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(makeSubscription(rs));
            }
        } catch (SQLException e) {
            System.out.println("Error loading subscriptions: " + e.getMessage());
        }
        return list;
    }

    public void saveLog(LogEntry entry) {
        String sql = "INSERT INTO history (subscription_id, log_date, action, details) VALUES (?, ?, ?, ?)";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, entry.getSubscriptionId());
            ps.setDate(2, Date.valueOf(entry.getDate()));
            ps.setString(3, entry.getAction());
            ps.setString(4, entry.getDetails());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error saving history: " + e.getMessage());
        }
    }

    public ArrayList<LogEntry> getAllLogs() {
        ArrayList<LogEntry> list = new ArrayList<>();
        String sql = "SELECT * FROM history ORDER BY log_id";
        try (Connection con = DatabaseConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                LogEntry entry = new LogEntry(
                        rs.getInt("subscription_id"),
                        rs.getDate("log_date").toLocalDate(),
                        rs.getString("action"),
                        rs.getString("details"));
                list.add(entry);
            }
        } catch (SQLException e) {
            System.out.println("Error loading history: " + e.getMessage());
        }
        return list;
    }

    public int getNextId() {
        String sql = "SELECT MAX(id) FROM subscriptions";
        try (Connection con = DatabaseConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            if (rs.next()) {
                return rs.getInt(1) + 1;
            }
        } catch (SQLException e) {
            System.out.println("Error getting next id: " + e.getMessage());
        }
        return 1;
    }

    private Subscription makeSubscription(ResultSet rs) throws SQLException {
        Subscription s = new Subscription(
                rs.getInt("id"),
                rs.getString("service_name"),
                rs.getString("plan_type"),
                rs.getString("frequency"),
                rs.getDouble("charge"),
                rs.getDate("activation_date").toLocalDate(),
                rs.getDate("expiry_date").toLocalDate(),
                rs.getString("renewal_preference"));
        s.setStatus(rs.getString("status"));
        return s;
    }
}