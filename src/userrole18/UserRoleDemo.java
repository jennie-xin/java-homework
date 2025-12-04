package userrole18;

import java.util.Scanner;

/**
 * 用户角色枚举
 */
enum UserRole {
    ADMIN("管理员", "拥有所有权限：增删改查、用户管理、系统配置"),
    USER("普通用户", "拥有基本权限：查看、修改个人信息"),
    GUEST("访客", "拥有只读权限：仅可查看公开内容");
    
    private String name;
    private String permissions;
    
    UserRole(String name, String permissions) {
        this.name = name;
        this.permissions = permissions;
    }
    
    public String getName() {
        return name;
    }
    
    public String getPermissions() {
        return permissions;
    }
    
    /**
     * 显示角色信息
     */
    public void displayInfo() {
        System.out.println("========================================");
        System.out.println("角色: " + name);
        System.out.println("权限: " + permissions);
        System.out.println("========================================");
    }
}

/**
 * 用户角色演示程序
 */
public class UserRoleDemo {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("     用户角色权限管理系统");


        // 示例2: 显示每个角色的详细信息
        System.out.println("========== 角色详细信息 ==========\n");

        System.out.println("【管理员角色】");
        UserRole.ADMIN.displayInfo();
        System.out.println();

        System.out.println("【普通用户角色】");
        UserRole.USER.displayInfo();
        System.out.println();

        System.out.println("【访客角色】");
        UserRole.GUEST.displayInfo();
        System.out.println();
        
        // 示例3: 用户选择角色
        System.out.println("========== 角色选择 ==========");
        System.out.println("请选择角色:");
        System.out.println("1. 管理员 (ADMIN)");
        System.out.println("2. 普通用户 (USER)");
        System.out.println("3. 访客 (GUEST)");
        System.out.print("请输入选项 (1-3): ");
        
        int choice = scanner.nextInt();
        System.out.println();
        
        UserRole selectedRole = null;
        switch (choice) {
            case 1:
                selectedRole = UserRole.ADMIN;
                break;
            case 2:
                selectedRole = UserRole.USER;
                break;
            case 3:
                selectedRole = UserRole.GUEST;
                break;
            default:
                System.out.println("无效选项！");
                scanner.close();
                return;
        }
        
        System.out.println("您选择的角色:");
        selectedRole.displayInfo();
        
        // 示例4: 角色权限检查
        System.out.println("\n========== 权限检查 ==========");
        checkPermission(selectedRole, "查看内容");
        checkPermission(selectedRole, "修改内容");
        checkPermission(selectedRole, "删除内容");
        checkPermission(selectedRole, "用户管理");
        checkPermission(selectedRole, "系统配置");
        
        scanner.close();
        System.out.println("     程序结束");

    }
    
    /**
     * 检查角色权限
     */
    private static void checkPermission(UserRole role, String action) {
        boolean hasPermission = false;
        
        switch (role) {
            case ADMIN:
                hasPermission = true;  // 管理员拥有所有权限
                break;
            case USER:
                // 普通用户只能查看和修改
                hasPermission = action.equals("查看内容") || action.equals("修改内容");
                break;
            case GUEST:
                // 访客只能查看
                hasPermission = action.equals("查看内容");
                break;
        }
        
        String result = hasPermission ? "✓ 允许" : "✗ 拒绝";
        System.out.println(action + ": " + result);
    }
}
