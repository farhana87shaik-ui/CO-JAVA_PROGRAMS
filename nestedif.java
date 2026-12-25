public class NestedIf {
    public static void main(String[] args) {
        int x = 1;

        if (x < 10) {
            if (x == 1) {
                System.out.println("Hi");
            } else {
                System.out.println("Hello");
            }
        }
    }
}