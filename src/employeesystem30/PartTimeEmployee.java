package employeesystem30;

/**
 * 兼职员工类
 */
public class PartTimeEmployee extends Employee {
    private double hourlyRate;
    private double hoursWorked;
    
    public PartTimeEmployee(String employeeId, String name, double hourlyRate, double hoursWorked) {
        super(employeeId, name);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }
    
    @Override
    public double calculateSalary() {
        return hourlyRate * hoursWorked;
    }
    
    @Override
    public String getEmployeeType() {
        return "兼职员工";
    }
}
