public class Staff {
    private int id;
    private String name, dept, shift;

    public Staff(int id, String name, String dept, String shift) {
        this.id = id;
        this.name = name;
        this.dept = dept;
        this.shift = shift;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getDept() { return dept; }
    public String getShift() { return shift; }

    public void setName(String name) { this.name = name; }
    public void setDept(String dept) { this.dept = dept; }
    public void setShift(String shift) { this.shift = shift; }
}