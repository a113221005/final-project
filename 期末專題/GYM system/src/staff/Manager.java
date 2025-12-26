package staff;

public class Manager extends Staff {
    public Manager(String name, String id) {
        super(name, id);
    }

    @Override
    public void work() {
        System.out.println("經理 " + name + " 正在巡視場館並處理客訴...");
    }
}