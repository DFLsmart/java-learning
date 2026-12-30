public class LooploopDemo4 {
    public static void main(String[] args) {
        //打印九九乘法表，外循环控制行数，内循环控制列数，内循环次数小于外循环次数
        for(int i = 1; i <= 9; i++) {
            for(int j = 1; j <= i; j++) {
                System.out.print(j + "*" + i + "=" + i*j + "\t");
            }
            System.out.println();
        }
    }
}
