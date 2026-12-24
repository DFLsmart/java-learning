public class ForDemo7 {
    public static void main(String[] args){

        int a = 0;
        int b = 1;
        int c = 0;
        for(int i = 3; i <= 10; i++){

            c = a + b;
            a = b;
            b = c;
        }
        System.out.println("The 10th Fibonacci number is " + c);
    }
}
