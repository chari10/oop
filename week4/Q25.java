public class Q25 {
    static void useThrow(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Age cannot be negative");
        }
    }

    static void useThrows() throws InterruptedException {
        Thread.sleep(500);
        System.out.println("Done waiting");
    }

    public static void main(String[] args) {
        try {
            useThrow(-1);
        } catch (IllegalArgumentException e) {
            System.out.println("throw: " + e.getMessage());
        }

        try {
            useThrows();
        } catch (InterruptedException e) {
            System.out.println("throws: " + e.getMessage());
        }
    }
}
