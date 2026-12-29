public class Q12 {
    static String fromTry() {
        try {
            return "Returned from try";
        } finally {
            System.out.println("finally runs before return (try)");
        }
    }

    static String fromCatch() {
        try {
            int x = 1 / 0;
            return "No error";
        } catch (ArithmeticException e) {
            return "Returned from catch";
        } finally {
            System.out.println("finally runs before return (catch)");
        }
    }

    public static void main(String[] args) {
        System.out.println(fromTry());
        System.out.println(fromCatch());
    }
}
