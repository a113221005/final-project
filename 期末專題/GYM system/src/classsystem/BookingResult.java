package classsystem;

public class BookingResult {

    public enum Status {
        SUCCESS,
        WAITLISTED
    }

    private Status status;
    private int position;

    public BookingResult(Status status, int position) {
        this.status = status;
        this.position = position;
    }

    @Override
    public String toString() {
        if (status == Status.SUCCESS) {
            return "預約成功（名額序號：" + position + "）";
        } else {
            return "已加入候補（候補順位：" + position + "）";
        }
    }

}
