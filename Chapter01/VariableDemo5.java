public class VariableDemo5 {
    public static void main(String[] args) {
        // 练习一：
        byte b = 100;
        short s = 200;
        double d = 20.3;
        /*  b+s 会先把byte和short都先转换成int300
            int类型300再和double类型20.3进行计算，会先把int类型300转换成double类型300.0进行计算



        * */
        double result = b + s + d;

        System.out.println(result);
    }
}
