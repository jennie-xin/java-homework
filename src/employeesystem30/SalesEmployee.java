package employeesystem30;

/**
 * 销售员工类
 */
public class SalesEmployee extends Employee {
    private double baseSalary;
    private double salesAmount;
    private double commissionRate;
    
    public SalesEmployee(String employeeId, String name, double baseSalary, double salesAmount) {
        super(employeeId, name);
        this.baseSalary = baseSalary;
        this.salesAmount = salesAmount;
        this.commissionRate = 0.05; // 5% commission
    }
    
    @Override
    public double calculateSalary() {
        return baseSalary + (salesAmount * commissionRate);
    }
    
    @Override
    public String getEmployeeType() {
        return "销售员工";
    }
}
