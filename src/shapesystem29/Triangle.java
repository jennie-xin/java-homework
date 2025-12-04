package shapesystem29;

/**
 * 三角形类
 * 实现Shape接口
 */
public class Triangle implements Shape {
    private double sideA;  // 边a
    private double sideB;  // 边b
    private double sideC;  // 边c
    
    public Triangle(double sideA, double sideB, double sideC) {
        if (sideA <= 0 || sideB <= 0 || sideC <= 0) {
            throw new IllegalArgumentException("三角形的边长必须大于0");
        }
        
        // 验证三角形三边关系：任意两边之和大于第三边
        if (sideA + sideB <= sideC || sideA + sideC <= sideB || sideB + sideC <= sideA) {
            throw new IllegalArgumentException("不满足三角形三边关系");
        }
        
        this.sideA = sideA;
        this.sideB = sideB;
        this.sideC = sideC;
    }
    
    @Override
    public double calculateArea() {
        // 使用海伦公式计算面积
        // s = (a + b + c) / 2
        // area = √[s(s-a)(s-b)(s-c)]
        double s = (sideA + sideB + sideC) / 2;
        return Math.sqrt(s * (s - sideA) * (s - sideB) * (s - sideC));
    }
    
    @Override
    public double calculatePerimeter() {
        // 周长 = a + b + c
        return sideA + sideB + sideC;
    }
    
    @Override
    public String getShapeName() {
        return "三角形";
    }
    
    @Override
    public void displayInfo() {
        System.out.println("========================================");
        System.out.println("图形类型: " + getShapeName());
        System.out.println("边a: " + String.format("%.2f", sideA));
        System.out.println("边b: " + String.format("%.2f", sideB));
        System.out.println("边c: " + String.format("%.2f", sideC));
        System.out.println("面积: " + String.format("%.2f", calculateArea()));
        System.out.println("周长: " + String.format("%.2f", calculatePerimeter()));
        System.out.println("========================================");
    }
    
    public double getSideA() {
        return sideA;
    }
    
    public double getSideB() {
        return sideB;
    }
    
    public double getSideC() {
        return sideC;
    }
}
