public class IfDemo8 {
    public static void main(String[] args) {

       /* 需求：很多App都有不同的优惠券
        假设，现在有以下优惠券
                全场商品满10减8
        全场商品满50减30
                全场商品满100减50
        全场商品满200减90

        会员卡：全场8折*/

        double price = 200;

        double discountprice = 0;

        if (price > 0) {
            if (price < 10) discountprice = price;
            else if (price < 50) discountprice = 8;
            else if (price < 100) discountprice = price - 30;
            else if (price < 200) discountprice = price - 30;
            else discountprice = price - 90;
        } else {
            System.out.println("商品价格有误");
        }
        System.out.println("使用优惠券后可优惠的价钱：" + discountprice);


        double memberprice = price * 0.2;

        if (discountprice < memberprice) {
            System.out.print("使用优惠券价格更优惠");
        } else {
            System.out.print("使用会员卡更优惠");
        }
    }
}


