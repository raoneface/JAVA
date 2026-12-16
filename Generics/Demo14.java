import java.util.ArrayList;

public class Demo14 {
    public static void main(String[] args) {
       // 
        ArrayList<?> list = new ArrayList<String>();
       
    }

    public <T> T getFirst(ArrayList<T> list) {
        return list.get(0);
    }

    public <T> void copy(ArrayList<T> source, ArrayList<T> destination) {
        for (T item : source) {
            destination.add(item);
        }
        // read only ke liye ? use kar sakte ho(wild card)
        // modify nahi kar sakte
    }
}
