import java.util.Scanner;

public class IfDemo7 {
    public static void main(String[] args){
        /*
    需求：很多App都有不同的优惠券
    假设，现在有以下优惠券
        全场商品满10减8
        全场商品满50减30
        全场商品满100减50
        全场商品满200减90

        会员卡：全场8折
    请问：会员卡和优惠券不能同时使用，最优惠的价格是多少？

*/
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入全场商品的价格：");
        double price = sc.nextDouble();

        double discountprice = 0;
        if(price > 0 ) {
            if (price < 10) {
                discountprice = price;
                System.out.println("折后价格为:" + discountprice);
            } else if (price < 50) {
                discountprice = price - 8;
                System.out.println("折后价格为:" + discountprice);
            } else if (price < 100) {
                discountprice = price - 30;
                System.out.println("折后价格为:" + discountprice);
            } else if (price < 200) {
                discountprice = price - 50;
                System.out.println("折后价格为:" + discountprice);
            } else {
                discountprice = price - 90;
                System.out.println("折后价格为:" + discountprice);
            }
        }else{
            System.out.println("商品价格有误");
        }
        double memberprice = price * 0.8;

        if(discountprice < memberprice){
            System.out.print("使用优惠券价格更优惠");
        }else{
            System.out.print("使用会员卡更优惠");
        }

    }
}
