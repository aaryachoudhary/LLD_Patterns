package ProxyDesignPattern;

public class EmployeeDo {
    private int id;
    private String name;
    private String department;

    public EmployeeDo(){ }

    public EmployeeDo(int id, String name, String dept) {
        this.id = id;
        this.name = name;
        this.department = dept;
    }

    //getters and setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
}
