import java.util.Scanner;

public class OperatorDemo6 {
    public static void main(String[] args){
        // 键盘录入一个三位数，判断是否能被三整除
        // 1.键盘录入一个三位数
        Scanner sc = new Scanner(System.in);
        System.out.print("请输入一个三位数：");
        int num = sc.nextInt();

        // 2.拆分
        int ge = num % 10;
        int shi = num / 10 % 10;
        int bai = num / 100;

        // 3.求和
        int sum = ge + shi + bai;

        // 4.判断是否能被三整除
        boolean result = sum % 3 == 0;
        System.out.println(num + "能被3整除吗？" + result);
    }

}
