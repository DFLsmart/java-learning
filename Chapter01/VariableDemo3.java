import java.util.Scanner;

public class VariableDemo3 {
    public static void main(String[] args) {
    /*
     键盘录入：
    *     第一步：找到Scanner 这个打工人
    *     第二部： 让Scanner干活
    * */
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入你的姓名：");
        String name = sc.nextLine();
        System.out.println("请输入你的年龄：");
        int age = sc.nextInt();
        System.out.println("请输入你的身高：");
        double height = sc.nextDouble();
        System.out.println("请输入你的性别：");
        char gender = sc.next().charAt(0);
        System.out.println("请输入你的是否 married：");
        boolean isMarried = sc.nextBoolean();

        System.out.println("姓名：" + name + ", 年龄：" + age + ", 身高：" + height + ", 性别：" + gender + ", 是否 married：" + isMarried);

    }

}
