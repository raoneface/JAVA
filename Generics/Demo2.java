class Box<T> {
    private T value;

    public T getValue() {
        return value;
    }

    public void setValue(T value) {
        this.value = value;
    }
}

public class Demo2 {
    public static void main(String[] args) {
        Box<String> a = new Box<>();
        a.setValue("Shubham");
        System.out.println(a.getValue());
        Box<Integer> b = new Box<>();
        b.setValue(55);
        System.out.println(b.getValue());
    }
}
