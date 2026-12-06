import java.util.Scanner;

public class OperatorDemo7 {

    public static void main(String[] args) {
        // 键盘录入一个整数，判断这个整数是否在1~10之间
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个整数");
        int num = sc.nextInt();

        // 判断这个整数是否在1~10之间
        boolean result = num >= 1 & num <= 10;
        System.out.println(result);

    }
}
