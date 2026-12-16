class Box<T extends Number> {
    private T value;

    // generic constructor
    Box(T value) {
        this.value = value;
    }

    public T getValue() {
        return value;
    }

    public void setValue(T value) {
        this.value = value;
    }
}

public class Demo9 {
    public static void main(String[] args) {
        Box<Integer> a = new Box<>(11);
        System.out.println(a.getValue());
        a.setValue(55);
        System.out.println(a.getValue());

    }
}
