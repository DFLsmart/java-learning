import java.util.Scanner;

public class VariableDemo4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("请键盘输入第一个整数：");
        int num1 = sc.nextInt();
        System.out.println(num1);

        System.out.println("请键盘输入第二个整数：");
        int num2 = sc.nextInt();
        System.out.println(num2);

        int result = num1 +num2;
        System.out.println("结果是：" + result);

    }
}
