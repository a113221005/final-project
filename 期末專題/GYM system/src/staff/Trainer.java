package staff;

public class Trainer extends Staff {
    public Trainer(String name, String id) {
        super(name, id);
    }

    @Override
    public void work() {
        System.out.println("教練 " + name + " 正在指導學員重訓動作...");
    }

    public void teachClass() {
        System.out.println("教練 " + name + " 開始帶團體課程！");
    }
}