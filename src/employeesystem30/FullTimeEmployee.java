package employeesystem30;

/**
 * 全职员工类
 */
public class FullTimeEmployee extends Employee {
    private double monthlySalary;
    private double bonus;
    
    public FullTimeEmployee(String employeeId, String name, double monthlySalary, double bonus) {
        super(employeeId, name);
        this.monthlySalary = monthlySalary;
        this.bonus = bonus;
    }
    
    @Override
    public double calculateSalary() {
        return monthlySalary + bonus;
    }
    
    @Override
    public String getEmployeeType() {
        return "全职员工";
    }
}
