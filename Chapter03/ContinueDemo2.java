import java.util.Random;
import java.util.Scanner;

public class ContinueDemo2 {
    public static void main(String[] args) {

        int A = 0;
        int B = 0;

        Random r = new Random();
        int number = r.nextInt(101);

        while(true){
            Scanner sc = new Scanner(System.in);
            System.out.println("请输入一个数字：");
            int guessnumber = sc.nextInt();

            A++;
            B++;
            if(B == 10){
                number = guessnumber;
            }
            if(guessnumber > number){
                System.out.println("太大了");
            }else if(guessnumber < number){
                System.out.println("太小了");
            }else{
                System.out.println("恭喜你，猜对了");
                break;
            }
            if (A % 3 == 0){
                System.out.println("数字的范围在"+(number-10)+"到"+(number+10));
            }

        }
    }
}
