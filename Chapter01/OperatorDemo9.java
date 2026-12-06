public class OperatorDemo9 {
    public static void main(String[] args) {
        //寻找像7的有缘数 定义一个两位数，只要该数字包含7或是7的倍数。
        // 1.定义一个两位整数
        int num = 18;

        // 2.获取个位和十位
        int ge = num % 10;
        int shi = num / 10;

        // 3.判断当前数字是否是7的有缘数
        boolean result = ge == 7 || shi == 7 || num % 7 == 0;
        System.out.println(result);
    }
}
