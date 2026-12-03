public class Employee {
    // 私有属性
    private String name;        //姓名
    private String empId;       //工号
    private String department;  //部门
    private double salary;      //工资

    // 构造方法：新建员工的时候自动调用
    public Employee(String name, String empId, String department, double salary) {
        this.name = name;
        this.empId = empId;
        this.department = department;
        this.salary = salary;
    }

    // Get 获取方法
    public String getName() {
        return name;
    }
    public String getEmpId() {
        return empId;
    }
    public String getDepartment() {
        return department;
    }
    public double getSalary() {
        return salary;
    }

    // 设置工资，用来修改工资
    public void setSalary(double salary) {
        this.salary = salary;
    }

    // toString：转换成文字，用于显示
    @Override
    public String toString() {
        return "姓名：" + name
                + "，工号：" + empId
                + "，部门：" + department
                + "，工资：" + salary + " 元";
    }
}