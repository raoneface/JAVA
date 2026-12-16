interface Container<T>{
    public void add(T item);
    T get();
}
class GenericContainer<T> implements Container<T> {
    private T item;

    @Override
    public void add(T item){
        this.item=item;
    }
    @Override
    public T get(){
        return item;
    }
}

public class Demo5 {
    public static void main(String[] args) {
        GenericContainer<String> a1 = new GenericContainer<>();
        a1.add("shubham");
        System.out.println(a1.get());
    }
}
