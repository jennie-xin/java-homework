package employeesystem30;

import java.util.Objects;

/**
 * 员工抽象类
 */
public abstract class Employee {
    private String employeeId;
    private String name;
    
    public Employee(String employeeId, String name) {
        this.employeeId = employeeId;
        this.name = name;
    }
    
    public String getEmployeeId() {
        return employeeId;
    }
    
    public String getName() {
        return name;
    }
    
    /**
     * 计算工资（抽象方法，由子类实现）
     */
    public abstract double calculateSalary();
    
    /**
     * 获取员工类型
     */
    public abstract String getEmployeeType();
    
    /**
     * 获取员工信息
     */
    public String getEmployeeInfo() {
        return String.format("ID: %s, 姓名: %s, 类型: %s, 工资: ¥%.2f", 
            employeeId, name, getEmployeeType(), calculateSalary());
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        return Objects.equals(employeeId, employee.employeeId);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(employeeId);
    }
}
