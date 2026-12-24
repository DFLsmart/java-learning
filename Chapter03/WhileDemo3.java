public class WhileDemo3 {
    public static void main(String[] args) {

        double paper = 0.1;

        double height = 8848860;

        int count = 0;
        while (paper <= height) {
            paper *= 2;
            count++;
        }
        System.out.println("The paper is " + count + " times.");
    }
}
