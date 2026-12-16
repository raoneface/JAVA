interface l1 {
    default  void show() {
        System.out.println("Show in l1");
    }
    default void ok(){
        show();
    }
}

interface l2 {
    default void show() {
        System.out.println("Show in l2");
    }
}

class Hello implements l1, l2 {
    public void show() {
        System.out.println("Show in Hello");
    }
    
    public void showAll() {
        System.out.println("Show in Hello");
        show();
        l1.super.show();
        l2.super.show();
    }

}

public class Demo2 {
    public static void main(String[] args) {
        Hello h = new Hello();
        h.showAll();
    }
}
