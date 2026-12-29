public class Q10 {
    static void checkNumber(int n) throws Exception {
        if (n == 0) {
            throw new Exception("Zero is not allowed");
        }
        System.out.println("Number is " + n);
    }

    public static void main(String[] args) {
        try {
            checkNumber(5);
            checkNumber(0);
        } catch (Exception e) {
            System.out.println("Handled in main: " + e.getMessage());
        }
    }
}
