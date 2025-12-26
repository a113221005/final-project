package core;

import java.time.LocalDate;

public class Payment {
    private String title;       // 繳費項目 (例：月費、教練課)
    private int amount;         // 金額
    private LocalDate date;     // 繳費日期
    private boolean isPaid;     // 是否已繳清

    public Payment(String title, int amount, LocalDate date, boolean isPaid) {
        this.title = title;
        this.amount = amount;
        this.date = date;
        this.isPaid = isPaid;
    }

    @Override
    public String toString() {
        String status = isPaid ? "已繳費" : "未繳費";
        return date + " | " + title + " | $" + amount + " (" + status + ")";
    }
}
