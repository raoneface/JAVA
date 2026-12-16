
import java.util.ArrayList;
import java.util.HashMap;
import java.util.ListIterator;

class Student<T> {
    T name;
    void showStudent(){
        System.out.println("Show Student");
        System.out.println(name);
    }
}

public class Demo1 {
    // introduce in java 5

    public static void main(String[] args) {
        ArrayList<String> a1 = new ArrayList<>();
        a1.add("Shubham");
        a1.add("Kumar");

       ListIterator<String> itr= a1.listIterator();
        while (itr.hasNext()) {
            Object a = itr.next();
            System.out.println(a);
        }
        HashMap<Integer, String> hm = new HashMap<>();
        hm.put(1, "Shubham Kumar");
        hm.put(2, "Shubham Kumar");
        
        // Student s1 = new Student();
        // s1.name="Shubham";
        // s1.showStudent();
        
        // s1.name=123;
        // s1.showStudent();
        Student<Integer> k = new Student<>();
        k.name=125;
        k.showStudent();
    }
}
