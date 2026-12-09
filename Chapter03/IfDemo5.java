public class IfDemo5 {
    public static void main(String[] args){

        // 1.定义一个小数表示考试成绩
        double score = 60.5;

        // 2.判断学生的考试成绩，如果大于60就通过，否则不通过（还需要判断成绩是否合理）
        if(score >=0 && score <=100){
            if(score >= 60){
                System.out.println("通过");
                }else{
                System.out.println("不通过");
            }
        }else{
            System.out.println("成绩不合理");
        }



    }
}
