public class VariableDemo6 {
    public static void main(String[] args) {
        short s1 = 100;
        short s2 = 200;
        //修改方案一：    强制类型转换
        byte result = (byte)(s1 + s2);
        System.out.println(result);

        //修改方案二：    不进行类型转换void
        int result2 = s1+ s2;
        System.out.println(result2);
    }
    }
