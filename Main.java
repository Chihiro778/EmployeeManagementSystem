public class Main {
    public static void main(String[] args) {
        // 1. 创建管理对象
        EmployeeManager manager = new EmployeeManager();
        // 2. 创建界面，把管理器传给窗口
        EmployeeGUI gui = new EmployeeGUI(manager);
        // 3. 显示窗口
        gui.setVisible(true);
    }
}