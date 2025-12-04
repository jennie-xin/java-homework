package shapesystem29;

/**
 * 圆形类
 * 实现Shape接口
 */
public class Circle implements Shape {
    private double radius;  // 半径
    
    public Circle(double radius) {
        if (radius <= 0) {
            throw new IllegalArgumentException("半径必须大于0");
        }
        this.radius = radius;
    }
    
    @Override
    public double calculateArea() {
        // 面积 = π * r²
        return Math.PI * radius * radius;
    }
    
    @Override
    public double calculatePerimeter() {
        // 周长 = 2 * π * r
        return 2 * Math.PI * radius;
    }
    
    @Override
    public String getShapeName() {
        return "圆形";
    }
    
    @Override
    public void displayInfo() {
        System.out.println("========================================");
        System.out.println("图形类型: " + getShapeName());
        System.out.println("半径: " + String.format("%.2f", radius));
        System.out.println("面积: " + String.format("%.2f", calculateArea()));
        System.out.println("周长: " + String.format("%.2f", calculatePerimeter()));
        System.out.println("========================================");
    }
    
    public double getRadius() {
        return radius;
    }
    
    public void setRadius(double radius) {
        if (radius <= 0) {
            throw new IllegalArgumentException("半径必须大于0");
        }
        this.radius = radius;
    }
}
