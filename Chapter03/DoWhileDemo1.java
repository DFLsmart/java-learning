public class DoWhileDemo1 {
    public static void main(String[] args) {

        // 先循环后判断，循环体至少循环一次
        int i = 0;
        do {
            System.out.println("Hello, World!");
            i++;
        } while (i < 5);
    }
}
