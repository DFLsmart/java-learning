import java.util.Scanner;

public class ForDemo6 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个整数：");
        int numb1 = sc.nextInt();
        System.out.println("请输入另一个整数：");
        int numb2 = sc.nextInt();

        int max = numb1 > numb2 ? numb1 : numb2;
        int min = numb1 < numb2 ? numb1 : numb2;

        int count = 0;
        for(int i = min; i <= max; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                count++;

            }
        }
        if (count == 0) {
            System.out.println("在" + min + "到" + max + "之间没有同时被3和5整除的数");
        }else{
            System.out.println("在" + min + "到" + max + "之间有" + count + "个同时被3和5整除的数");
        }



    }
}
