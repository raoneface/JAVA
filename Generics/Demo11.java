public class Demo11 {
    public static void main(String[] args) {
        Integer[] arr = { 1, 2, 3, 4 };
        Demo11.printArray(arr);
        String[] arr1 = { "Hello", "Ashish" };
        Demo11.printArray(arr1);
        display("Shubham");
        display(44);
    }

    public static <T> void printArray(T[] parameter) {
        for (T t : parameter) {
            System.out.print(t + " ");
        }
        System.out.println();
    }

    public static void display(Integer element) {
        System.out.println("Integer display: " + element);
    }

    public static <T> void display(T element) {
        System.out.println("Generic dispaly: " + element);
    }

}
