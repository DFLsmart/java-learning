import java.util.Scanner;

public class OperatorDemo2 {

    public static void main(String[] args){
        //如果是AI 自动生成下面的代码，需要点击Scanner,ait + enter，选择第一个import即可
        Scanner sc = new Scanner(System.in);
        /*
        * 需求：键盘录入一个三位数，分别将其拆分成个位数、十位数、百位数，然后打印到控制台

         */
        System.out.println("请输入一个三位数");
        // alt + p :让AI自动生成代码
        int number = sc.nextInt();
        System.out.print(number);

        //拆分
        int ge = number % 10;
        System.out.println(ge);

        int shi = number / 10 % 10;
        System.out.println(shi);

        int bai = number / 100;
        System.out.println(bai);
        /*
        * 数值拆分
        * 个位：数字 % 10
        * 十位：数字 / 10 % 10
        * 百位：数字 / 100 % 10
        * 千位：数字 / 1000 % 10

         */

    }
}
