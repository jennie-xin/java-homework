package genericmax14;
public class GenericMax {
    public static <T extends Comparable<T>> T findMax(T[] array) {
        if (array == null || array.length == 0) {
            return null;
        }
        T max = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i].compareTo(max) > 0) {
                max = array[i];
            }
        }
        return max;
    }
    
    public static void main(String[] args) {
        System.out.println("     泛型查找最大值");
        //  Integer数组
        System.out.println("==========  Integer数组 ==========");
        Integer[] intArray = {3, 7, 2, 9, 1, 5};
        System.out.print("数组: ");
        for (Integer num : intArray) {
            System.out.print(num + " ");
        }
        System.out.println("\n最大值: " + findMax(intArray));
        
        //  Double数组
        System.out.println("\n==========  Double数组 ==========");
        Double[] doubleArray = {3.5, 7.2, 2.1, 9.8, 1.3};
        System.out.print("数组: ");
        for (Double num : doubleArray) {
            System.out.print(num + " ");
        }
        System.out.println("\n最大值: " + findMax(doubleArray));
        
        // 示例3: String数组
        System.out.println("\n==========  String数组 ==========");
        String[] strArray = {"apple", "orange", "banana", "grape"};
        System.out.print("数组: ");
        for (String str : strArray) {
            System.out.print(str + " ");
        }
        System.out.println("\n最大值: " + findMax(strArray));
        
        // 示例4: Character数组
        System.out.println("\n========== Character数组 ==========");
        Character[] charArray = {'A', 'Z', 'M', 'B', 'X'};
        System.out.print("数组: ");
        for (Character ch : charArray) {
            System.out.print(ch + " ");
        }
        System.out.println("\n最大值: " + findMax(charArray));
        System.out.println("     程序结束");

    }
}
