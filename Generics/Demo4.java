interface Container<T> {
    void add(T item);
    T get();
}

class StringContainer implements Container<String> {
    private String item;

    @Override
    public void add(String item) {
        this.item = item;
    }
    @Override
    public String get() {
        return item;
    }
}

public class Demo4 {
    public static void main(String[] args) {
        StringContainer a = new StringContainer();
        a.add("Shubham");
        System.out.print(a.get());
    }
}
