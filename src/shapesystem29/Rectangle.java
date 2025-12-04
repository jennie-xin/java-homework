package shapesystem29;

/**
 * 矩形类
 * 实现Shape接口
 */
public class Rectangle implements Shape {
    private double width;   // 宽度
    private double height;  // 高度
    
    public Rectangle(double width, double height) {
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("宽度和高度必须大于0");
        }
        this.width = width;
        this.height = height;
    }
    
    @Override
    public double calculateArea() {
        // 面积 = 宽 × 高
        return width * height;
    }
    
    @Override
    public double calculatePerimeter() {
        // 周长 = 2 × (宽 + 高)
        return 2 * (width + height);
    }
    
    @Override
    public String getShapeName() {
        return "矩形";
    }
    
    @Override
    public void displayInfo() {
        System.out.println("========================================");
        System.out.println("图形类型: " + getShapeName());
        System.out.println("宽度: " + String.format("%.2f", width));
        System.out.println("高度: " + String.format("%.2f", height));
        System.out.println("面积: " + String.format("%.2f", calculateArea()));
        System.out.println("周长: " + String.format("%.2f", calculatePerimeter()));
        System.out.println("========================================");
    }
    
    public double getWidth() {
        return width;
    }
    
    public void setWidth(double width) {
        if (width <= 0) {
            throw new IllegalArgumentException("宽度必须大于0");
        }
        this.width = width;
    }
    
    public double getHeight() {
        return height;
    }
    
    public void setHeight(double height) {
        if (height <= 0) {
            throw new IllegalArgumentException("高度必须大于0");
        }
        this.height = height;
    }
}
