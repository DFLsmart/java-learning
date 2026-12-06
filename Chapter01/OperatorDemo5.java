import java.util.Scanner;

public class OperatorDemo5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("请输入我的身高：");
        double myheight = sc.nextDouble();
        System.out.print("请输入朋友的体重：");
        double friendweight = sc.nextDouble();
        // 对比
        boolean result = myheight >= friendweight;
        System.out.println("我的身高大于等于朋友的体重：" + result);
    }

}
