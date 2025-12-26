package classsystem;

import core.Member;
import java.time.LocalDateTime;
import java.util.ArrayList;

public class PrivateTraining extends GymClass {

    private Member student; // 私人課只有一個學生

    public PrivateTraining(LocalDateTime startTime) {
        super("私人教練課 (1對1)", startTime);
    }

    @Override
    public BookingResult book(Member member) {
        // 規則 1: 只有 VIP 能上私人課
        if (!member.getMembership().getType().equals("VIP")) {
            throw new IllegalStateException("Only VIP members can book Private Training");
        }

        // 規則 2: 檢查是否已經被預約
        if (student != null) {
            throw new IllegalStateException("This slot is already booked");
        }

        // 規則 3: 衝堂檢查
        // --- 錯誤修正：這裡要把 GroupClass 改成 GymClass ---
        for (GymClass existing : member.getBookings()) {  // <--- 改這裡！
            if (existing.getStartTime().isEqual(this.startTime)) {
                throw new IllegalStateException("Time conflict with another booking");
            }
        }

        // 預約成功
        this.student = member;
        // 這裡因為 Member 的 bookings 已經支援 GymClass 了，所以可以加進去了！
        member.getBookings().add(this);

        return new BookingResult(BookingResult.Status.SUCCESS, 1);
    }

    @Override
    public boolean cancel(Member member) {
        if (student != null && student.equals(member)) {
            student = null;
            // 記得也要從會員清單移除
            member.getBookings().remove(this);
            return true;
        }
        return false;
    }

    @Override
    public int getAvailableCapacity() {
        return (student == null) ? 1 : 0;
    }

    @Override
    public ArrayList<Member> getWaitlist() {
        return new ArrayList<>(); // 私人課沒有候補
    }
}