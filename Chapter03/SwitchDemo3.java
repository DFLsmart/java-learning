public class SwitchDemo3 {
    public static void main(String[] args){
        /*
        *  Switch新特性：JDK12预览版 JDK14正式版
        *              一，箭头标签 ->
        *              二，case 后面可以写多个值
        *              三，Switch可以有运行结果，需要配合yield关键字*/

        /*  int number = 8;
        * String name = switch(number){
        *     case 1 ，2，3，4 -> "一";
        *     case 5,6 -> "二";
        *     default -> "其他";
        * }；
        * //如果我下面想继续用switch的结果就没法使用
        * // 利用switch模拟计算器
        * */
        int a = 10;
        int b = 20;
        String operator = "*";

        int result = switch (operator) {
            case "+" -> a + b;
            case "-" -> a - b;
            case "*" -> a * b;
            case "/" -> a / b;
            default -> 0; // 兜底，满足完备性
        };
        System.out.println(result);
    }
}
