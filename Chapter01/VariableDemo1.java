public class VariableDemo1 {
    public static void main(String[] args) {

        //1. 定义一个变量记录微信的余额
        double a = 100;
        //2. 定义一个变量记录支付宝的余额
        double b = 10;
        //3. 定义一个变量记录银行卡的余额
        double c = 20;
        //输出现在总共有多少钱？
        System.out.println("现在总共有多少钱？" + (a + b + c));

        //5. 微信收了10元红包
        //原来的余额 + 10元红包 =  新的余额
        //让变量a记录新的余额

        a = a + 10;
        System.out.println("微信的余额是：" + a);
    }
}
