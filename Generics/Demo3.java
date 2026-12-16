class Pair<K, V> {
    private K key;
    private V value;

    public Pair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    public K getKey() {
        return key;
    }

    public void setKey(K key) {
        this.key = key;
    }

    public V getValue() {
        return value;
    }

    public void setValue(V value) {
        this.value = value;
    }

  
}

public class Demo3 {
    public static void main(String[] args) {
        Pair<Integer,String> a = new Pair<>(1,"Shubham"); 
        System.out.println(a.getKey());
        System.out.println(a.getValue());
        
    }
}
