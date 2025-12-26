package classsystem;

import core.Member;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;

// 修改：繼承 GymClass
public class GroupClass extends GymClass {

    private int capacity;
    // private LocalDateTime startTime; // 刪除這行！因為爸爸已經有了

    private ArrayList<Member> participants = new ArrayList<>();
    private ArrayList<Member> waitlist = new ArrayList<>();

    // 修改建構子：加上 name 並呼叫 super
    public GroupClass(String name, int capacity, LocalDateTime startTime) {
        super(name, startTime); // 呼叫父類別 GymClass
        this.capacity = capacity;
    }

    @Override
    public BookingResult book(Member member) {
        // --- 1. 驗證資格 (團體課僅限 Premium/VIP) ---
        if (!member.getMembership().getType().equals("Premium")
                && !member.getMembership().getType().equals("VIP")) {
            throw new IllegalStateException("Membership type does not include group classes");
        }

        // --- 2. 驗證重複 ---
        if (participants.contains(member)) {
            throw new IllegalStateException("Already booked for this class");
        }

        // --- 3. 驗證衝堂 ---
        // 注意：這裡 member.getBookings() 回傳的是 GroupClass，但未來可能會改成 GymClass
        // 目前先維持原狀，邏輯不變
        for (GymClass existing : member.getBookings()) { // <--- 這裡改成 GymClass
            if (existing.getStartTime().isEqual(this.startTime)) { // 這裡也要確保用 GymClass 的方法
                throw new IllegalStateException("Time conflict with another booking");
            }
        }

        // --- 4. 額滿/候補 ---
        if (participants.size() < capacity) {
            participants.add(member);
            member.getBookings().add(this);
            return new BookingResult(BookingResult.Status.SUCCESS, participants.size());
        } else {
            waitlist.add(member);
            return new BookingResult(BookingResult.Status.WAITLISTED, waitlist.size());
        }
    }

    @Override
    public boolean cancel(Member member) {
        long hoursLeft = Duration.between(LocalDateTime.now(), startTime).toHours();
        if (hoursLeft < 2) {
            throw new IllegalStateException("Cannot cancel within 2 hours of class start");
        }

        if (participants.contains(member)) {
            participants.remove(member);
            member.getBookings().remove(this);
        } else if (waitlist.contains(member)) {
            waitlist.remove(member);
            return true;
        } else {
            return false;
        }

        if (!waitlist.isEmpty()) {
            Member next = waitlist.remove(0);
            participants.add(next);
            next.getBookings().add(this);
            System.out.println("🔔 候補遞補通知：" + next.getName());
        }
        return true;
    }

    @Override
    public int getAvailableCapacity() {
        return capacity - participants.size();
    }

    @Override
    public ArrayList<Member> getWaitlist() {
        return waitlist;
    }
}