package core;

import java.time.Duration;
import java.util.List;

public interface Trackable {

    // 記錄使用 (進場/離場)
    void logUsage(Facility facility, Duration duration);

    // 取得歷史紀錄
    List<UsageRecord> getUsageHistory();

    // 計算本月使用總時數
    Duration getTotalUsageThisMonth();
}