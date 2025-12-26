package classsystem;

import core.Member;
import java.time.LocalDateTime;
import java.util.ArrayList;

public class OnlineClass extends GymClass {

    private String meetingUrl;
    private ArrayList<Member> participants = new ArrayList<>();

    public OnlineClass(String name, LocalDateTime startTime, String meetingUrl) {
        super("🔴 直播: " + name, startTime);
        this.meetingUrl = meetingUrl;
    }

    @Override
    public BookingResult book(Member member) {
        participants.add(member);
        member.getBookings().add(this);
        // 回傳成功並附帶連結 (模擬)
        System.out.println("💻 " + member.getName() + " 預約線上課成功！會議連結：" + meetingUrl);
        return new BookingResult(BookingResult.Status.SUCCESS, participants.size());
    }

    @Override
    public boolean cancel(Member member) {
        return participants.remove(member);
    }

    @Override
    public int getAvailableCapacity() {
        return 1000; // 線上課容量很大
    }

    @Override
    public ArrayList<Member> getWaitlist() {
        return new ArrayList<>();
    }
}