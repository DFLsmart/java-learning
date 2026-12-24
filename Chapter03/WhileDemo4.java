import java.util.Scanner;

public class WhileDemo4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个整数：");
        int num = sc.nextInt();

        if(num <= 0) {
            num = -num;
        }


        int sum = 0;
        while(num != 0){
            sum = sum + num % 10;
            num = num /= 10;
        }
        System.out.println("sum = " + sum);


    }
}
