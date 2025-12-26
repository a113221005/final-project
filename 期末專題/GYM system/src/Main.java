import core.*;
import Membership.*;
import classsystem.*;
import staff.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static List<Member> allMembers = new ArrayList<>();
    private static List<GymClass> allClasses = new ArrayList<>();
    private static List<Staff> allStaff = new ArrayList<>();

    public static void main(String[] args) {
        initData(); // 載入 10 人大數據

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n=== 健身房管理系統 (含自動註冊功能) ===");
            System.out.println("1. 查詢會員資料 (若無此人可立即新增)");
            System.out.println("2. 查看課程列表");
            System.out.println("3. 查看員工列表");
            System.out.println("4. 列出所有會員名單");
            System.out.println("0. 離開系統");
            System.out.print("輸入選項：");

            String choice = scanner.next();

            switch (choice) {
                case "1":
                    doSearchMember(scanner);
                    break;
                case "2":
                    listAllClasses();
                    break;
                case "3":
                    showStaffWork();
                    break;
                case "4":
                    listAllMembers();
                    break;
                case "0":
                    System.out.println("Bye!");
                    running = false;
                    break;
                default:
                    System.out.println("無效輸入");
            }
        }
    }

    // --- 修改過的核心搜尋方法 ---
    private static void doSearchMember(Scanner scanner) {
        System.out.print("請輸入會員姓名：");
        String name = scanner.next();
        boolean found = false;

        for (Member m : allMembers) {
            if (m.getName().equalsIgnoreCase(name)) {
                found = true;
                // --- 顯示詳細資料 (保持原樣) ---
                System.out.println("\n========= 會員資料 =========");
                System.out.println("姓名: " + m.getName());
                System.out.println("會籍: " + m.getMembership().getType());

                if (m.getMembership() instanceof Renewable) {
                    Renewable r = (Renewable) m.getMembership();
                    System.out.println("到期日: " + r.getExpirationDate());
                    if (r.isExpired()) System.out.println("🔴 狀態: 已過期！");
                    else System.out.println("🟢 狀態: 有效");
                } else if (m.getMembership() instanceof DayPass) {
                    System.out.println("備註: 單日體驗票 (不可續約)");
                }

                System.out.println("\n--- [預約課程] ---");
                if (m.getBookings().isEmpty()) System.out.println("無預約");
                for (GymClass gc : m.getBookings()) {
                    System.out.println("• " + gc.getName());
                }

                System.out.println("\n--- [繳費紀錄] ---");
                if (m.getPaymentHistory().isEmpty()) System.out.println("無紀錄");
                for (Payment p : m.getPaymentHistory()) {
                    System.out.println("• " + p.toString());
                }

                System.out.println("\n--- [場館使用紀錄] ---");
                if (m.getUsageHistory().isEmpty()) System.out.println("無紀錄");
                for (UsageRecord u : m.getUsageHistory()) {
                    System.out.println("• " + u.toString());
                }
                return; // 找到人就結束
            }
        }

        // --- 如果迴圈跑完還是沒找到 (found == false) ---
        if (!found) {
            System.out.println("❌ 查無此人：" + name);
            System.out.print("👉 請問要幫 [" + name + "] 註冊新會員嗎？(y/n): ");
            String ans = scanner.next();

            if (ans.equalsIgnoreCase("y") || ans.equalsIgnoreCase("yes")) {
                registerNewMember(name, scanner); // 呼叫註冊流程
            } else {
                System.out.println("已取消操作。");
            }
        }
    }

    // --- 新增：註冊新會員的流程 ---
    private static void registerNewMember(String name, Scanner scanner) {
        System.out.println("\n=== 新會員註冊流程 ===");
        System.out.println("請選擇會籍種類：");
        System.out.println("1. Basic (基礎會員)");
        System.out.println("2. Premium (進階會員)");
        System.out.println("3. VIP (尊榮會員)");
        System.out.println("4. DayPass (單日體驗)");
        System.out.print("輸入選項 (1-4): ");

        String typeChoice = scanner.next();
        Membership membership = null;

        switch (typeChoice) {
            case "1": membership = new BasicMembership(); break;
            case "2": membership = new PremiumMembership(); break;
            case "3": membership = new VIPMembership(); break;
            case "4": membership = new DayPass(); break;
            default:
                System.out.println("選項無效，預設為 Basic 會員。");
                membership = new BasicMembership();
        }

        // 建立新會員物件
        Member newMember = new Member(name, membership);

        // 加入系統名單
        allMembers.add(newMember);

        // 幫他加入一筆入會費紀錄 (模擬真實感)
        newMember.addPayment(new Payment("入會費 & 首期會費", 1000, LocalDate.now(), false));

        System.out.println("✅ 註冊成功！[" + name + "] 已加入會員名單。");
        System.out.println("提示：您現在可以重新查詢 [" + name + "] 來查看他的資料。");
    }

    // --- 其他輔助方法 (保持不變) ---
    private static void listAllMembers() {
        System.out.println("\n=== 會員名冊 (" + allMembers.size() + "人) ===");
        for (Member m : allMembers) {
            System.out.printf("- %-10s [%s]\n", m.getName(), m.getMembership().getType());
        }
        System.out.println("============================");
    }

    private static void listAllClasses() {
        System.out.println("\n=== 目前開課列表 ===");
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("MM/dd HH:mm");
        for (int i = 0; i < allClasses.size(); i++) {
            GymClass gc = allClasses.get(i);
            System.out.println((i+1) + ". [" + gc.getName() + "] 時間: " + gc.getStartTime().format(fmt));
            System.out.println("    (剩餘名額: " + gc.getAvailableCapacity() + ")");
        }
    }

    private static void showStaffWork() {
        System.out.println("\n=== 員工工作狀態 ===");
        for (Staff s : allStaff) {
            s.work();
        }
    }

    // --- 初始化資料 (保持 10 人設定) ---
    private static void initData() {
        // ... (這裡跟上一版一模一樣，為了版面整潔我簡寫，請用你上一版完整內容，或是直接執行程式它會跑下面的) ...
        // 為了確保你直接複製能跑，我還是貼上精簡版的 initData

        Facility gym = new Facility("重訓區");
        Facility pool = new Facility("游泳池");

        // 快速建立 10 人
        allMembers.add(new Member("Alice", new VIPMembership()));
        allMembers.add(new Member("Eve", new VIPMembership()));
        allMembers.add(new Member("Ivan", new VIPMembership()));
        allMembers.add(new Member("Charlie", new PremiumMembership()));
        allMembers.add(new Member("David", new PremiumMembership()));
        allMembers.add(new Member("Grace", new PremiumMembership()));
        allMembers.add(new Member("Helen", new PremiumMembership()));
        allMembers.add(new Member("Jack", new BasicMembership()));
        allMembers.add(new Member("Frank", new BasicMembership()));
        allMembers.add(new Member("Bob", new DayPass()));

        // 補上 Alice 的資料 (為了讓查詢好看)
        Member m1 = allMembers.get(0); // Alice
        m1.addPayment(new Payment("VIP年費", 12000, LocalDate.of(2023, 1, 1), true));
        m1.addUsageRecord(new UsageRecord(pool, LocalDateTime.now().minusDays(1).withHour(19), LocalDateTime.now().minusDays(1).withHour(21)));

        // 建立幾堂課
        GymClass yoga = new GroupClass("晨間瑜珈", 10, LocalDateTime.now().plusDays(1).withHour(8));
        GymClass workshop = new WorkshopClass("營養學研習", LocalDateTime.now().plusDays(2).withHour(14), 500.0);
        GymClass online = new OnlineClass("線上燃脂", LocalDateTime.now().plusDays(3).withHour(20), "zoom.us/live");
        GymClass pt = new PrivateTraining(LocalDateTime.now().plusDays(1).withHour(15));

        allClasses.add(yoga); allClasses.add(workshop); allClasses.add(online); allClasses.add(pt);

        // 預約
        pt.book(m1);
        workshop.book(allMembers.get(9)); // Bob

        // 員工
        allStaff.add(new Trainer("Tom", "T01"));
        allStaff.add(new FrontDesk("Sara", "F01"));
        allStaff.add(new Manager("Boss", "M01"));
    }
}