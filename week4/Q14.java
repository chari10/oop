public class Q14 {
    public static void main(String[] args) {
        try {
            String s = null;
            System.out.println(s.length());
        } catch (ArithmeticException | NullPointerException e) {
            System.out.println("Caught: " + e.getClass().getSimpleName());
        }

        try {
            System.out.println(10 / 0);
        } catch (ArithmeticException | NullPointerException e) {
            System.out.println("Caught: " + e.getClass().getSimpleName());
        }
    }
}
