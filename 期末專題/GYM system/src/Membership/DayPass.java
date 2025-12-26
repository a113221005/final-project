package Membership;

import core.Facility;
import java.time.LocalDate;

public class DayPass extends Membership {

    public DayPass() {
        this.type = "Day Pass (單日體驗)";
        this.expirationDate = LocalDate.now(); // 只限當天有效
    }

    @Override
    public boolean canAccess(Facility facility) {
        // 單日券只能使用基本設施，不能去游泳池
        if (facility.getName().contains("Swimming Pool")) {
            return false;
        }
        return true;
    }

    // 注意：DayPass 沒有實作 Renewable，所以沒有 renew() 方法
}