import java.util.Scanner;

public class IfDemo6 {
    public static void main(String[] args) {

    /*
        需求：小明在每次订外卖都会在多家平台对比，看谁的优惠力度更大
        已知：
            饱了么App：全场9折优惠
            美单App：满30减10元

            小明买了一吨烧烤，在哪家下单更划算
            价格不确定，数据由键盘录入而来呢？

    */
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入烧烤的价格：");
        double price = sc.nextDouble();

        // 分别计算两个平台的价格，然后进行比较
        double price1 = price * 0.9;
        System.out.println("饱了么App的价格为：" + price1);

        double price2 = 0;
        if(price>30){
            price2 = price - 10;
        }else{price2 = price;}
        System.out.println("美单App的价格为：" + price2);

        if(price1>price2){
            System.out.println("饱了么App更划算");
        }else{
            System.out.println("美单App更划算");
        }



    }
}