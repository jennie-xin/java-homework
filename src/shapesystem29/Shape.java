package shapesystem29;

/**
 * Shape接口
 * 定义所有图形必须实现的功能
 */
public interface Shape {
    /**
     * 计算面积
     */
    double calculateArea();
    
    /**
     * 计算周长
     */
    double calculatePerimeter();
    
    /**
     * 获取图形名称
     */
    String getShapeName();
    
    /**
     * 显示图形信息
     */
    void displayInfo();
}
