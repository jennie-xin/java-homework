package personsort28;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

/**
 * 人员排序系统 - 交互式版本
 */
public class PersonSortDemo {
    private static List<Person> persons = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {

        System.out.println("          人员排序系统");

        
        boolean running = true;
        while (running) {
            displayMenu();
            int choice = getIntInput("请输入您的选择: ");
            
            switch (choice) {
                case 1:
                    addPerson();
                    break;
                case 2:
                    displayAllPersons();
                    break;
                case 3:
                    sortByAge();
                    break;
                case 4:
                    sortByName();
                    break;
                case 5:
                    searchPerson();
                    break;
                case 6:
                    removePerson();
                    break;
                case 0:
                    running = false;
                    System.out.println("\n感谢使用人员排序系统！");
                    break;
                default:
                    System.out.println("无效的选择！请重新输入。\n");
            }
        }
        
        scanner.close();
    }
    
    private static void displayMenu() {
        System.out.println("\n========== 功能菜单 ==========");
        System.out.println("1. 添加人员");
        System.out.println("2. 显示所有人员");
        System.out.println("3. 按年龄排序");
        System.out.println("4. 按姓名排序");
        System.out.println("5. 搜索人员");
        System.out.println("6. 删除人员");
        System.out.println("0. 退出系统");
        System.out.println("==============================");
    }
    
    private static void addPerson() {
        System.out.println("\n--- 添加人员 ---");
        System.out.print("请输入姓名: ");
        String name = scanner.nextLine();
        int age = getIntInput("请输入年龄: ");
        
        Person person = new Person(name, age);
        persons.add(person);
        System.out.println("人员添加成功！");
    }
    
    private static void displayAllPersons() {
        System.out.println("\n========== 所有人员 ==========");
        if (persons.isEmpty()) {
            System.out.println("暂无人员记录。");
        } else {
            for (int i = 0; i < persons.size(); i++) {
                System.out.println((i + 1) + ". " + persons.get(i));
            }
        }
        System.out.println("==============================");
    }
    
    private static void sortByAge() {
        if (persons.isEmpty()) {
            System.out.println("\n暂无人员可排序。");
            return;
        }
        
        Collections.sort(persons, Comparator.comparingInt(Person::getAge));
        System.out.println("\n人员已按年龄排序（从小到大）。");
        displayAllPersons();
    }
    
    private static void sortByName() {
        if (persons.isEmpty()) {
            System.out.println("\n暂无人员可排序。");
            return;
        }
        
        Collections.sort(persons, Comparator.comparing(Person::getName));
        System.out.println("\n人员已按姓名排序（字母顺序）。");
        displayAllPersons();
    }
    
    private static void searchPerson() {
        System.out.println("\n--- 搜索人员 ---");
        System.out.print("请输入要搜索的姓名: ");
        String name = scanner.nextLine();
        
        boolean found = false;
        for (Person person : persons) {
            if (person.getName().toLowerCase().contains(name.toLowerCase())) {
                System.out.println("找到: " + person);
                found = true;
            }
        }
        
        if (!found) {
            System.out.println("未找到包含 \"" + name + "\" 的人员");
        }
    }
    
    private static void removePerson() {
        if (persons.isEmpty()) {
            System.out.println("\n暂无人员可删除。");
            return;
        }
        
        displayAllPersons();
        int index = getIntInput("\n请输入要删除的人员编号（输入0取消）: ");
        
        if (index == 0) {
            System.out.println("操作已取消。");
            return;
        }
        
        if (index > 0 && index <= persons.size()) {
            Person removed = persons.remove(index - 1);
            System.out.println("已删除: " + removed);
        } else {
            System.out.println("无效的人员编号！");
        }
    }
    
    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = Integer.parseInt(scanner.nextLine());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("输入无效！请输入数字。");
            }
        }
    }
}
