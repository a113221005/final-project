package Membership;

import core.Facility;
import java.time.LocalDate;        // 關鍵：一定要有這行！
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

// 加上 implements AccessControlled
public abstract class Membership implements AccessControlled {

    protected String type;
    protected LocalDate expirationDate; // 如果上面沒 import，這裡就會報錯

    public String getType() {
        return type;
    }

    public LocalDate getExpirationDate() {
        return expirationDate;
    }

    // 定義抽象方法 (子類別必須實作)
    public abstract boolean canAccess(Facility facility);

    // --- 實作 AccessControlled 的共用邏輯 ---

    @Override
    public boolean canAccessAt(LocalDateTime time) {
        // 預設所有會員 24 小時皆可進場 (子類別可覆寫)
        return true;
    }

    @Override
    public List<Facility> getAccessibleFacilities() {
        // 這裡簡單回傳一個清單示意
        List<Facility> list = new ArrayList<>();
        list.add(new Facility("Gym Area"));

        // 利用抽象方法 canAccess 來判斷是否加游泳池
        if (canAccess(new Facility("Swimming Pool"))) {
            list.add(new Facility("Swimming Pool"));
        }
        return list;
    }
}