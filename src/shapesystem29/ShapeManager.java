package shapesystem29;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * 图形管理类
 * 管理多个图形对象，展示接口的多态特性
 */
public class ShapeManager {
    private List<Shape> shapes;
    
    public ShapeManager() {
        this.shapes = new ArrayList<>();
    }
    
    /**
     * 添加图形
     */
    public void addShape(Shape shape) {
        shapes.add(shape);
        System.out.println("添加图形成功: " + shape.getShapeName());
    }
    
    /**
     * 显示所有图形信息（多态调用）
     */
    public void displayAllShapes() {
        if (shapes.isEmpty()) {
            System.out.println("暂无图形");
            return;
        }
        
        System.out.println("\n========== 所有图形信息 ==========");
        for (Shape shape : shapes) {
            // 多态：通过接口引用调用不同实现类的方法
            shape.displayInfo();
        }
        System.out.println("==================================\n");
    }
    
    /**
     * 计算所有图形的总面积
     */
    public double calculateTotalArea() {
        double total = 0;
        for (Shape shape : shapes) {
            // 多态调用
            total += shape.calculateArea();
        }
        return total;
    }
    
    /**
     * 计算所有图形的总周长
     */
    public double calculateTotalPerimeter() {
        double total = 0;
        for (Shape shape : shapes) {
            // 多态调用
            total += shape.calculatePerimeter();
        }
        return total;
    }
    
    /**
     * 按面积从小到大排序显示
     */
    public void displayShapesSortedByArea() {
        if (shapes.isEmpty()) {
            System.out.println("暂无图形");
            return;
        }
        
        List<Shape> sortedShapes = new ArrayList<>(shapes);
        sortedShapes.sort(Comparator.comparingDouble(Shape::calculateArea));
        
        System.out.println("\n========== 按面积排序（从小到大） ==========");
        for (Shape shape : sortedShapes) {
            System.out.println(String.format("%s - 面积: %.2f", 
                shape.getShapeName(), shape.calculateArea()));
        }
        System.out.println("==========================================\n");
    }
    
    /**
     * 按周长从小到大排序显示
     */
    public void displayShapesSortedByPerimeter() {
        if (shapes.isEmpty()) {
            System.out.println("暂无图形");
            return;
        }
        
        List<Shape> sortedShapes = new ArrayList<>(shapes);
        sortedShapes.sort(Comparator.comparingDouble(Shape::calculatePerimeter));
        
        System.out.println("\n========== 按周长排序（从小到大） ==========");
        for (Shape shape : sortedShapes) {
            System.out.println(String.format("%s - 周长: %.2f", 
                shape.getShapeName(), shape.calculatePerimeter()));
        }
        System.out.println("==========================================\n");
    }
    
    /**
     * 找出面积最大的图形
     */
    public Shape findLargestAreaShape() {
        if (shapes.isEmpty()) {
            return null;
        }
        
        return shapes.stream()
                .max(Comparator.comparingDouble(Shape::calculateArea))
                .orElse(null);
    }
    
    /**
     * 找出面积最小的图形
     */
    public Shape findSmallestAreaShape() {
        if (shapes.isEmpty()) {
            return null;
        }
        
        return shapes.stream()
                .min(Comparator.comparingDouble(Shape::calculateArea))
                .orElse(null);
    }
    
    /**
     * 统计各类图形数量
     */
    public void displayStatistics() {
        if (shapes.isEmpty()) {
            System.out.println("暂无图形");
            return;
        }
        
        long circleCount = shapes.stream()
                .filter(s -> s instanceof Circle)
                .count();
        
        long rectangleCount = shapes.stream()
                .filter(s -> s instanceof Rectangle)
                .count();
        
        long triangleCount = shapes.stream()
                .filter(s -> s instanceof Triangle)
                .count();
        
        System.out.println("\n========== 图形统计 ==========");
        System.out.println("圆形: " + circleCount + " 个");
        System.out.println("矩形: " + rectangleCount + " 个");
        System.out.println("三角形: " + triangleCount + " 个");
        System.out.println("总计: " + shapes.size() + " 个");
        System.out.println("总面积: " + String.format("%.2f", calculateTotalArea()));
        System.out.println("总周长: " + String.format("%.2f", calculateTotalPerimeter()));
        System.out.println("================================\n");
    }
    
    /**
     * 获取图形数量
     */
    public int getShapeCount() {
        return shapes.size();
    }
    
    /**
     * 删除图形
     */
    public boolean removeShape(int index) {
        if (index >= 0 && index < shapes.size()) {
            shapes.remove(index);
            return true;
        }
        return false;
    }
    
    /**
     * 按面积排序
     */
    public void sortByArea() {
        shapes.sort(Comparator.comparingDouble(Shape::calculateArea));
    }
    
    /**
     * 显示总面积
     */
    public void displayTotalArea() {
        System.out.println("\n总面积: " + String.format("%.2f", calculateTotalArea()));
    }
    
    /**
     * 显示总周长
     */
    public void displayTotalPerimeter() {
        System.out.println("\n总周长: " + String.format("%.2f", calculateTotalPerimeter()));
    }
}
