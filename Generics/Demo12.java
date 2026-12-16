enum Operation {
    ADD, SUBTRACT, MULTIPLY, DIVIDE;

    public <T extends Number>  double asihewarmaharaj(T a, T b ){
        switch (this) {
            case ADD:
                return a.doubleValue() + b.doubleValue();
            case SUBTRACT:
                return a.doubleValue() - b.doubleValue();    
            case MULTIPLY:
                return a.doubleValue() * b.doubleValue();
            case DIVIDE:
                return a.doubleValue() /b.doubleValue();    
            default:
                throw new AssertionError("unknowon operation: " + this);
        }
    }
}

public class Demo12 {
    public static void main(String[] args) {
        System.out.println(Operation.ADD.asihewarmaharaj(15, 55));
    }
}
