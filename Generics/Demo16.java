class MyException extends Exception {
    public <T> MyException(T value) {
        super("Exception related to value: " + value.toString() + " of type: " + value.getClass().getName());
    }
}

public class Demo16 {
    public static void main(String[] args) {
        try {
            throw new MyException(123);
        } catch (Exception e) {
            System.out.println("Cought Exception: " + e.getMessage());
        }

        try {
            throw new MyException("String");
        } catch (Exception e) {
            System.out.println("Cought Exception: " + e.getMessage());
        }
    }   
}
