package Membership;

import core.Facility;               // <--- 這裡！一定要補上這一行！
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class PremiumMembership extends Membership implements Renewable {

    public PremiumMembership() {
        this.type = "Premium";
        // 這裡 expirationDate 不會紅字，是因為繼承自 Membership (前提是 Membership 要沒錯)
        this.expirationDate = LocalDate.now().plusMonths(1);
    }

    @Override
    public boolean canAccess(Facility facility) { // 如果沒 import core.Facility，這裡的 Facility 就會報錯
        return true; // Premium 全區通行
    }

    @Override
    public void renew(int months) {
        expirationDate = expirationDate.plusMonths(months);
    }

    @Override
    public LocalDate getExpirationDate() {
        return expirationDate;
    }

    @Override
    public boolean isExpired() {
        return LocalDate.now().isAfter(expirationDate);
    }

    // --- 實作 Renewable 新方法 ---
    @Override
    public long getDaysUntilExpiration() {
        return ChronoUnit.DAYS.between(LocalDate.now(), expirationDate);
    }
}