package core;

import Membership.Membership;
import classsystem.GroupClass;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import classsystem.GymClass;

// 加上 implements Trackable
public class Member implements Trackable {

    private String name;
    private Membership membership;
    private List<GymClass> bookings = new ArrayList<>();
    private List<Payment> paymentHistory = new ArrayList<>();
    private List<UsageRecord> usageHistory = new ArrayList<>();

    public Member(String name, Membership membership) {
        this.name = name;
        this.membership = membership;
    }

    // ... (Getter Methods 保持不變) ...
    public String getName() { return name; }
    public Membership getMembership() { return membership; }
    public List<GymClass> getBookings() {return bookings;}
    public List<Payment> getPaymentHistory() { return paymentHistory; }

    // --- 實作 Trackable 介面 ---

    @Override
    public void logUsage(Facility facility, Duration duration) {
        // 簡單模擬：建立一個 UsageRecord 並加入歷史
        // 這裡簡化了 checkIn/checkOut 時間，直接用 duration 示意
        LocalDateTime now = LocalDateTime.now();
        UsageRecord record = new UsageRecord(facility, now.minus(duration), now);
        this.usageHistory.add(record);
    }

    @Override
    public List<UsageRecord> getUsageHistory() {
        return usageHistory;
    }

    @Override
    public Duration getTotalUsageThisMonth() {
        Duration total = Duration.ZERO;
        // 這裡需要遍歷 usageHistory 並計算本月的總時數
        // 為了不讓程式太複雜，先回傳 0 或寫簡單邏輯
        return total;
    }

    // 保留原本的 helper 方法
    public void addPayment(Payment payment) {
        this.paymentHistory.add(payment);
    }
    public void addUsageRecord(UsageRecord usage) {
        this.usageHistory.add(usage);
    }
}