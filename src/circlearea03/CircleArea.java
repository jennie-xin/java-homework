package circlearea03;
import java.util.Scanner;
public class CircleArea {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double r = scanner.nextDouble();
        double area = Math.PI * r * r;
        System.out.println(area);
        scanner.close();
    }
}
