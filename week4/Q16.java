public class Q16 {
    static void process() {
        try {
            System.out.println(10 / 0);
        } catch (ArithmeticException e) {
            System.out.println("Caught in process(), rethrowing...");
            throw e;
        }
    }

    public static void main(String[] args) {
        try {
            process();
        } catch (ArithmeticException e) {
            System.out.println("Caught again in main: " + e.getMessage());
        }
    }
}
