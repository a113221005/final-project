package Membership;

import java.time.LocalDate;

public interface Renewable {

    void renew(int months);
    LocalDate getExpirationDate();
    boolean isExpired();

    // --- 新增符合架構圖的方法 ---
    long getDaysUntilExpiration(); // 計算距離到期還有幾天
}