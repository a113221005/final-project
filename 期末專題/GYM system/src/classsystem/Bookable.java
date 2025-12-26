package classsystem;

import core.Member;
import java.util.ArrayList;

public interface Bookable {

    BookingResult book(Member member);

    boolean cancel(Member member);

    // --- 新增符合架構圖的方法 ---
    int getAvailableCapacity();           // 取得剩餘名額
    ArrayList<Member> getWaitlist();      // 取得候補名單
}