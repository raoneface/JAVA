import java.util.ArrayList;

public class Demo13 {
    public static void main(String[] args) {
        ArrayList<Integer> a = new ArrayList<>();
        a.add(15);
        a.add(25);

        System.out.println(Demo13.getFirst(a));
        ArrayList<String> b = new ArrayList<>();
        b.add("AShish");
        System.out.println(Demo13.getFirst(b));
    }

    public static <T> T getFirst(ArrayList<T> list){
        return list.get(0);
    }
  
}
