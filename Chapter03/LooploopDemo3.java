public class LooploopDemo3 {
    public static void main(String[] args) {
        for(int i = 1; i <= 3; i++) {
            for(int j = i; j <= 2; j++) {
                System.out.print(" ");
            }
            for(int j = i; j <= 6; j++){
                System.out.print("*");

            }
            System.out.println();
        }
    }
}
