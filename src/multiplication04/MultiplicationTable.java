package multiplication04;
public class MultiplicationTable {
    public static void printTable() {
        for (int i = 1; i <= 9; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j + "×" + i + "=" + (i * j) + "\t");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("     99乘法表");
        System.out.println("========================================\n");
        printTable();
        System.out.println("\n========================================");
        System.out.println("     程序结束");
        System.out.println("========================================");
    }
}
