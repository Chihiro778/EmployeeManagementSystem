import java.util.ArrayList;

public class EmployeeManager {
    // 存放所有员工的集合
    private ArrayList<Employee> empList;

    // 构造方法：初始化空列表
    public EmployeeManager() {
        empList = new ArrayList<>();
    }

    // 1. 添加员工
    public void addEmployee(Employee employee) {
        empList.add(employee);
    }

    // 2. 根据工号查找员工
    public Employee findByEmpId(String id) {
        // 循环遍历每一个员工
        for (Employee e : empList) {
            if (e.getEmpId().equals(id)) {
                // 找到，返回这个员工对象
                return e;
            }
        }
        // 循环结束还没找到，返回 null（空）
        return null;
    }

    // 3. 删除员工
    public boolean deleteEmployee(String id) {
        Employee emp = findByEmpId(id);
        if (emp != null) {
            empList.remove(emp);
            return true; // 删除成功
        }
        return false; // 没找到，失败
    }

    // 4. 修改工资
    public boolean updateSalary(String id, double newSalary) {
        Employee emp = findByEmpId(id);
        if (emp != null) {
            emp.setSalary(newSalary);
            return true;
        }
        return false;
    }

    // 5. 获取全部员工
    public ArrayList<Employee> getAll() {
        return empList;
    }
}