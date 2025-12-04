package reflection19;

import java.lang.reflect.*;
import java.util.Scanner;

/**
 * 示例类（用于反射测试）
 */
class Person {
    private String name;
    private int age;
    public String address;
    
    public Person() {
    }
    
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public int getAge() {
        return age;
    }
    
    public void setAge(int age) {
        this.age = age;
    }
    
    private void privateMethod() {
        System.out.println("这是一个私有方法");
    }
    
    public void sayHello() {
        System.out.println("Hello, I'm " + name);
    }
}

/**
 * 反射演示程序
 */
public class ReflectionDemo {
    
    /**
     * 获取类的所有字段
     */
    public static void displayFields(Class<?> clazz) {
        System.out.println("\n========== 字段信息 ==========");
        Field[] fields = clazz.getDeclaredFields();
        
        System.out.println("字段数量: " + fields.length);
        for (Field field : fields) {
            String modifier = Modifier.toString(field.getModifiers());
            String type = field.getType().getSimpleName();
            String name = field.getName();
            
            System.out.println("- " + modifier + " " + type + " " + name);
        }
    }
    
    /**
     * 获取类的所有方法
     */
    public static void displayMethods(Class<?> clazz) {
        System.out.println("\n========== 方法信息 ==========");
        Method[] methods = clazz.getDeclaredMethods();
        
        System.out.println("方法数量: " + methods.length);
        for (Method method : methods) {
            String modifier = Modifier.toString(method.getModifiers());
            String returnType = method.getReturnType().getSimpleName();
            String name = method.getName();
            
            // 获取参数
            Parameter[] params = method.getParameters();
            StringBuilder paramStr = new StringBuilder();
            for (int i = 0; i < params.length; i++) {
                paramStr.append(params[i].getType().getSimpleName());
                if (i < params.length - 1) {
                    paramStr.append(", ");
                }
            }
            
            System.out.println("- " + modifier + " " + returnType + " " + 
                             name + "(" + paramStr + ")");
        }
    }
    
    /**
     * 获取类的所有构造方法
     */
    public static void displayConstructors(Class<?> clazz) {
        System.out.println("\n========== 构造方法信息 ==========");
        Constructor<?>[] constructors = clazz.getDeclaredConstructors();
        
        System.out.println("构造方法数量: " + constructors.length);
        for (Constructor<?> constructor : constructors) {
            String modifier = Modifier.toString(constructor.getModifiers());
            String name = constructor.getName();
            
            // 获取参数
            Parameter[] params = constructor.getParameters();
            StringBuilder paramStr = new StringBuilder();
            for (int i = 0; i < params.length; i++) {
                paramStr.append(params[i].getType().getSimpleName());
                if (i < params.length - 1) {
                    paramStr.append(", ");
                }
            }
            
            System.out.println("- " + modifier + " " + name + "(" + paramStr + ")");
        }
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("========================================");
        System.out.println("     反射获取类信息");
        System.out.println("========================================\n");
        
        // 示例1: 分析Person类
        System.out.println("========== 分析Person类 ==========");
        Class<?> personClass = Person.class;
        
        System.out.println("类名: " + personClass.getName());
        System.out.println("简单类名: " + personClass.getSimpleName());
        System.out.println("包名: " + personClass.getPackage().getName());
        
        displayFields(personClass);
        displayMethods(personClass);
        displayConstructors(personClass);
        
        // 示例2: 分析String类
        System.out.println("\n\n========== 分析String类 ==========");
        Class<?> stringClass = String.class;
        
        System.out.println("类名: " + stringClass.getName());
        System.out.println("简单类名: " + stringClass.getSimpleName());
        
        System.out.println("\n部分方法:");
        Method[] stringMethods = stringClass.getDeclaredMethods();
        int count = 0;
        for (Method method : stringMethods) {
            if (count < 10) {  // 只显示前10个方法
                System.out.println("- " + method.getName());
                count++;
            }
        }
        System.out.println("... (共 " + stringMethods.length + " 个方法)");
        
        // 示例3: 用户输入类名
        System.out.println("\n\n========== 示例3: 分析用户指定的类 ==========");
        System.out.print("请输入类名 (如: java.util.ArrayList): ");
        String className = scanner.nextLine();
        
        try {
            Class<?> userClass = Class.forName(className);
            
            System.out.println("\n类名: " + userClass.getName());
            System.out.println("简单类名: " + userClass.getSimpleName());
            
            displayFields(userClass);
            displayMethods(userClass);
            displayConstructors(userClass);
            
        } catch (ClassNotFoundException e) {
            System.err.println("错误: 找不到类 '" + className + "'");
        }
        
        scanner.close();
        
        System.out.println("\n========================================");
        System.out.println("     程序结束");
        System.out.println("========================================");
    }
}
