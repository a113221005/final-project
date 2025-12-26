package classsystem;

import java.time.LocalDateTime;

// 1. 這是抽象父類別，實作 Bookable 介面
public abstract class GymClass implements Bookable {

    protected String name;            // 課程名稱 (如：瑜珈、重訓)
    protected LocalDateTime startTime; // 上課時間

    public GymClass(String name, LocalDateTime startTime) {
        this.name = name;
        this.startTime = startTime;
    }

    public String getName() {
        return name;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    // book, cancel, getAvailableCapacity 等方法由子類別自己實作
}