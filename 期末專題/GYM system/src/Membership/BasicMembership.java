package Membership;

import core.Facility;

public class BasicMembership extends Membership {

    public BasicMembership() {
        this.type = "Basic";
    }

    @Override
    public boolean canAccess(Facility facility) {
        // 限制：Basic 會員不能使用游泳池
        if (facility.getName().contains("Swimming Pool") || facility.getName().contains("游泳池")) {
            return false;
        }
        // 只能使用基礎設施 (這裡假設除了游泳池以外都可以，或是你可以只列出正面表列)
        return true;
    }
}