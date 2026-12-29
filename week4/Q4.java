public class Q4 {
    static void test(int choice) {
        try {
            if (choice == 1) {
                System.out.println(10 / 0);
            } else if (choice == 2) {
                int[] arr = new int[3];
                System.out.println(arr[5]);
            } else {
                String s = null;
                System.out.println(s.length());
            }
        } catch (ArithmeticException e) {
            System.out.println("Arithmetic error: divide by zero");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array index is out of range");
        } catch (NullPointerException e) {
            System.out.println("Object is null");
        }
    }

    public static void main(String[] args) {
        test(1);
        test(2);
        test(3);
    }
}
