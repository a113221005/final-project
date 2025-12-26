package staff;

public class FrontDesk extends Staff {
    public FrontDesk(String name, String id) {
        super(name, id);
    }

    @Override
    public void work() {
        System.out.println("櫃台 " + name + " 正在處理會員報到與繳費...");
    }
}