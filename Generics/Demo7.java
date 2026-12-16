interface Printable {
    public abstract void print();
}
class MyNumber extends Number implements Printable {
    private final int value;
    public MyNumber(int value) {
        this.value = value;
    }

    public void print() {
        System.out.println("Mynumber " + value);
    }

    @Override
    public double doubleValue() {
        return value;
    }

    @Override
    public float floatValue() {
        return value;
    }

    @Override
    public int intValue() {
        return value;
    }

    @Override
    public long longValue() {
        return value;
    }
}
class Box<T extends  Number & Printable> {
    private T item;

    public Box(T item) {
        this.item = item;
    }

    public void display() {
        item.print();
    }

    public T getItem() {
        return item;
    }
}

public class Demo7 {
    public static void main(String[] args) {
        MyNumber myNumber = new MyNumber(12);
        Box<MyNumber> j = new Box<>(myNumber);
        j.display();
    }
}
