class Box<T extends Number> {
    private T value;

    public T getValue() {
        return value;
    }

    public void setValue(T value) {
        this.value = value;
    }
}

public class Demo6 {
    public static void main(String[] args) {
        Box<Integer> a = new Box<>();
        Box<Double> b = new Box<>();
        a.setValue(15);
        System.out.println(a.getValue());
        b.setValue(99.66);
        System.out.println(b.getValue());
    }

}
