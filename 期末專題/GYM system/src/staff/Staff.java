package staff;

public abstract class Staff {
    protected String name;
    protected String id;

    public Staff(String name, String id) {
        this.name = name;
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public abstract void work(); // 每個員工的工作內容不同
}