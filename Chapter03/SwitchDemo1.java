import java.util.Scanner;

public class SwitchDemo1 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入星期数：");
        int week = sc.nextInt();


        switch (week){
            case 1:
                System.out.println("跑步");
                break;
            case 2:
                System.out.println("游泳");
                break;
            case 3:
                System.out.println("学习");
                break;
            case 4:
                System.out.println("郊游");
                break;
            case 5:
                System.out.println("看电影");
                break;
            case 6:
                System.out.println("做饭");
                break;
            case 7:
                System.out.println("休息");
                break;
            default:
                System.out.println("输入错误");
                break;
        }




    }
}
