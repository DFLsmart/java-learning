public class WhileDemo2 {
    public static void main(String[] args) {
        double money = 100000;
        double expectmoney = 200000;
        int year = 0;
        while (money < expectmoney) {
            money = money * 1.05;
            year++;
        }
        System.out.println(year);
    }
}
