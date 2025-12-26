package core;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.Duration;

public class UsageRecord {
    private Facility facility;
    private LocalDateTime checkInTime;
    private LocalDateTime checkOutTime;

    // 定價策略常數
    private static final int PEAK_PRICE_PER_HOUR = 200; // 尖峰時段 (17-22點)
    private static final int OFF_PEAK_PRICE_PER_HOUR = 100; // 離峰時段

    public UsageRecord(Facility facility, LocalDateTime checkInTime, LocalDateTime checkOutTime) {
        this.facility = facility;
        this.checkInTime = checkInTime;
        this.checkOutTime = checkOutTime;
    }

    // --- 核心邏輯：差別定價計算 ---
    public int calculateCost() {
        if (checkOutTime == null) return 0; // 還沒離場無法計算

        long hours = Duration.between(checkInTime, checkOutTime).toHours();
        if (hours < 1) hours = 1; // 不足一小時以一小時計

        int hourOfDay = checkInTime.getHour();

        // 判斷是否為尖峰時段 (17:00 ~ 21:59)
        boolean isPeak = (hourOfDay >= 17 && hourOfDay < 22);

        int price = (int) (hours * (isPeak ? PEAK_PRICE_PER_HOUR : OFF_PEAK_PRICE_PER_HOUR));
        return price;
    }

    @Override
    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        String outTimeStr = (checkOutTime == null) ? "使用中..." : checkOutTime.format(fmt);

        // 顯示時順便計算費用
        int cost = calculateCost();
        String priceTag = (cost > 0) ? " [費用: $" + cost + "]" : "";

        return facility.getName() + " | " + checkInTime.format(fmt) + " ~ " + outTimeStr + priceTag;
    }
}