import java.util.Scanner;

public class VariableDemo3 {
    public static void main(String[] args) {

        /*
         * 键盘录入：
         * 第一步：找到 Scanner 这个打工人
         * 第二步：让 Scanner 干活
         */

        // 第一步：找到打工人（创建 Scanner 对象）
        Scanner sc = new Scanner(System.in);

        // 第二步：让打工人干活
        System.out.println("请输入你的姓名：");
        String name = sc.next();

        System.out.println("请输入你的年龄：");
        int age = sc.nextInt();

        System.out.println("你好，" + name + "，你今年 " + age + " 岁");
    }
}