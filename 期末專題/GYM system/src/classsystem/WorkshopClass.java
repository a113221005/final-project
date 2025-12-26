package classsystem;

import core.Member;
import java.time.LocalDateTime;
import java.util.ArrayList;

public class WorkshopClass extends GymClass {

    private double extraFee; // 額外費用
    private ArrayList<Member> participants = new ArrayList<>();

    public WorkshopClass(String name, LocalDateTime startTime, double extraFee) {
        super(name + " (需付費 $" + extraFee + ")", startTime);
        this.extraFee = extraFee;
    }

    @Override
    public BookingResult book(Member member) {
        // 研習營沒有人數上限 (假設)，但會提示需要付費
        participants.add(member);
        member.getBookings().add(this);

        System.out.println("💰 系統提示：會員 " + member.getName() + " 報名了研習營，請至櫃檯繳費 $" + extraFee);

        return new BookingResult(BookingResult.Status.SUCCESS, participants.size());
    }

    @Override
    public boolean cancel(Member member) {
        return participants.remove(member);
    }

    @Override
    public int getAvailableCapacity() {
        return 999; // 假設無上限
    }

    @Override
    public ArrayList<Member> getWaitlist() {
        return new ArrayList<>();
    }
}