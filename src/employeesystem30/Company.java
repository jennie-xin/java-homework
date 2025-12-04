package employeesystem30;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * 公司类 - 管理所有员工
 */
public class Company {
    private List<Employee> employees;
    
    public Company() {
        this.employees = new ArrayList<>();
    }
    
    /**
     * 添加员工
     */
    public void addEmployee(Employee employee) {
        if (!employees.contains(employee)) {
            employees.add(employee);
            System.out.println("员工添加成功: " + employee.getName());
        } else {
            System.out.println("员工已存在: " + employee.getEmployeeId());
        }
    }
    
    /**
     * 删除员工
     */
    public boolean removeEmployee(String employeeId) {
        return employees.removeIf(emp -> emp.getEmployeeId().equals(employeeId));
    }
    
    /**
     * 查找员工
     */
    public Employee findEmployee(String employeeId) {
        return employees.stream()
            .filter(emp -> emp.getEmployeeId().equals(employeeId))
            .findFirst()
            .orElse(null);
    }
    
    /**
     * 显示所有员工
     */
    public void displayAllEmployees() {
        System.out.println("\n========== 所有员工 ==========");
        if (employees.isEmpty()) {
            System.out.println("暂无员工");
        } else {
            employees.forEach(emp -> System.out.println(emp.getEmployeeInfo()));
        }
        System.out.println("===================================\n");
    }
    
    /**
     * 计算总工资
     */
    public double calculateTotalSalary() {
        return employees.stream()
            .mapToDouble(Employee::calculateSalary)
            .sum();
    }
    
    /**
     * 计算平均工资
     */
    public double calculateAverageSalary() {
        if (employees.isEmpty()) return 0;
        return calculateTotalSalary() / employees.size();
    }
    
    /**
     * 按工资排序
     */
    public void sortBySalary() {
        Collections.sort(employees, Comparator.comparingDouble(Employee::calculateSalary));
    }
    
    /**
     * 获取员工数量
     */
    public int getEmployeeCount() {
        return employees.size();
    }
    
    /**
     * 获取工资最高的员工
     */
    public Employee getHighestPaidEmployee() {
        return employees.stream()
            .max(Comparator.comparingDouble(Employee::calculateSalary))
            .orElse(null);
    }
    
    /**
     * 获取工资最低的员工
     */
    public Employee getLowestPaidEmployee() {
        return employees.stream()
            .min(Comparator.comparingDouble(Employee::calculateSalary))
            .orElse(null);
    }
}
