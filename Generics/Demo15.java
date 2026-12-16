import java.util.Arrays;
import java.util.List;

public class Demo15 {
    public static void main(String[] args) {
        List<? super Integer> numbers =Arrays.asList(1, 2, 3, 48);
        numbers.add(12);
        numbers.add(null);
    
    }


    // upper bound // number ke uper baound nahi jaegi  
    public static double sum(List<? extends Number> numbers) {
        int sum = 0;
        for (Number o : numbers) {
            sum += o.doubleValue();
        }
        return sum;
    }
    // lower bound  integer ke niche wali class nahi jaegi
    public static void printNumber(List<? super Integer> list) {
        for (Object obj : list) {
            System.out.println(obj);
        }
    }

}
