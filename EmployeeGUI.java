import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class EmployeeGUI extends JFrame {
    // 定义所有组件
    private JTextField nameField;
    private JTextField idField;
    private JTextField deptField;
    private JTextField salaryField;
    private JTextField searchIdField;
    private JTextField newSalaryField;
    private JTextArea showArea;

    // 业务管理器
    private EmployeeManager manager;

    // 构造方法：创建窗口
    public EmployeeGUI(EmployeeManager manager) {
        this.manager = manager;

        // 设置窗口标题
        setTitle("员工信息管理系统");
        // 关闭窗口就退出程序
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // 窗口大小
        setSize(600, 780);
        // 窗口居中
        setLocationRelativeTo(null);

        // 顶部大面板，垂直摆放
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));

        // ==========【1 添加员工区域】==========
        JPanel addPanel = new JPanel();
        addPanel.add(new JLabel("姓名："));
        nameField = new JTextField(8);
        addPanel.add(nameField);

        addPanel.add(new JLabel("工号："));
        idField = new JTextField(6);
        addPanel.add(idField);

        addPanel.add(new JLabel("部门："));
        deptField = new JTextField(8);
        addPanel.add(deptField);

        addPanel.add(new JLabel("工资："));
        salaryField = new JTextField(6);
        addPanel.add(salaryField);
        topPanel.add(addPanel);

        JButton addBtn = new JButton("添加员工");
        topPanel.add(addBtn);

        // ==========【2 查询删除区域】==========
        JPanel searchPanel = new JPanel();
        searchPanel.add(new JLabel("输入工号："));
        searchIdField = new JTextField(6);
        searchPanel.add(searchIdField);

        JButton findBtn = new JButton("查询");
        searchPanel.add(findBtn);

        JButton delBtn = new JButton("删除");
        searchPanel.add(delBtn);
        topPanel.add(searchPanel);

        // ==========【3 修改工资区域】==========
        JPanel updatePanel = new JPanel();
        updatePanel.add(new JLabel("新工资："));
        newSalaryField = new JTextField(6);
        updatePanel.add(newSalaryField);

        JButton updateBtn = new JButton("修改工资");
        updatePanel.add(updateBtn);
        topPanel.add(updatePanel);

        JButton showAllBtn = new JButton("显示全部员工");
        topPanel.add(showAllBtn);

        // ==========【下方展示文本区域】==========
        showArea = new JTextArea();
        showArea.setEditable(false); //不能手动编辑
        JScrollPane scrollPane = new JScrollPane(showArea); //滚动条

        // 把面板放到窗口
        getContentPane().add(topPanel, BorderLayout.NORTH);
        getContentPane().add(scrollPane, BorderLayout.CENTER);

        // ==========【按钮点击事件】==========
        // 添加员工按钮
        addBtn.addActionListener((ActionEvent e) -> {
            try {
                String name = nameField.getText().trim();
                String empId = idField.getText().trim();
                String dept = deptField.getText().trim();
                String salStr = salaryField.getText().trim();
                double sal = Double.parseDouble(salStr);

                if (name.isEmpty() || empId.isEmpty() || dept.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "请填全所有信息！");
                    return;
                }
                manager.addEmployee(new Employee(name, empId, dept, sal));
                JOptionPane.showMessageDialog(this, "员工添加成功！");
                clearAddInput();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "工资必须输入数字！");
            }
        });

        // 查询按钮
        findBtn.addActionListener((ActionEvent e) -> {
            String sid = searchIdField.getText().trim();
            Employee emp = manager.findByEmpId(sid);
            if (emp != null) {
                showArea.setText("====查询结果====\n" + emp.toString());
            } else {
                showArea.setText("没有找到该工号的员工");
            }
        });

        // 删除按钮
        delBtn.addActionListener((ActionEvent e) -> {
            String sid = searchIdField.getText().trim();
            boolean ok = manager.deleteEmployee(sid);
            if (ok) {
                JOptionPane.showMessageDialog(this, "删除成功！");
            } else {
                JOptionPane.showMessageDialog(this, "删除失败，未找到该员工");
            }
        });

        // 修改工资按钮
        updateBtn.addActionListener((ActionEvent e) -> {
            String sid = searchIdField.getText().trim();
            String newSalStr = newSalaryField.getText().trim();
            try {
                double newSal = Double.parseDouble(newSalStr);
                boolean ok = manager.updateSalary(sid, newSal);
                if (ok) {
                    JOptionPane.showMessageDialog(this, "工资修改成功！");
                } else {
                    JOptionPane.showMessageDialog(this, "修改失败，找不到该员工");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "工资请输入数字！");
            }
        });

        // 显示全部按钮
        showAllBtn.addActionListener((ActionEvent e) -> {
            StringBuilder sb = new StringBuilder();
            sb.append("====全部员工信息====\n");
            for (Employee emp : manager.getAll()) {
                sb.append(emp.toString()).append("\n");
            }
            showArea.setText(sb.toString());
        });
    }

    // 清空添加区域输入框的工具方法
    private void clearAddInput() {
        nameField.setText("");
        idField.setText("");
        deptField.setText("");
        salaryField.setText("");
    }
}