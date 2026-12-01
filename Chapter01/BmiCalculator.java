import java.util.Scanner;

public class BmiCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("请输入体重(kg): ");
        double weight = sc.nextDouble();

        System.out.print("请输入身高(m): ");
        double height = sc.nextDouble();

        double bmi = weight / (height * height);
        System.out.printf("你的BMI是: %.2f%n", bmi);

        if (bmi < 18.5) {
            System.out.println("偏瘦");
        } else if (bmi < 24) {
            System.out.println("正常");
        } else if (bmi < 28) {
            System.out.println("超重");
        } else {
            System.out.println("肥胖");
        }

        sc.close();
    }
}
