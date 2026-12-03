public class OperatorDemo1 {
    public static void main(String[] args){
        int a = 10;
        int b= 3;

        System.out.println(a + b);
        System.out.println(a - b);
        System.out.println(a * b);
        System.out.println(a / b);
        System.out.println(a % b);

        double c = 10.0;
        double d = 3.0;

        //小数直接参与计算，结果有可能不精确
        System.out.println(c + d);
        System.out.println(c - d);
        System.out.println(c * d);
        System.out.println(c / d);
        System.out.println(c % d);

    }
}