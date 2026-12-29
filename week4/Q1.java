public class Q1 {
    static void recurse() {
        recurse();
    }

    public static void main(String[] args) {
        try {
            int a = 10 / 0;
        } catch (Exception e) {
            System.out.println("Exception: " + e);
        }

        try {
            recurse();
        } catch (Error e) {
            System.out.println("Error: " + e.getClass().getName());
        }
    }
}
