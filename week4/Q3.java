public class Q3 {
    public static void main(String[] args) {
        System.out.println("Throwable");
        System.out.println("  Error (unchecked)");
        System.out.println("    OutOfMemoryError");
        System.out.println("    StackOverflowError");
        System.out.println("  Exception");
        System.out.println("    IOException (checked)");
        System.out.println("      FileNotFoundException");
        System.out.println("    SQLException (checked)");
        System.out.println("    RuntimeException (unchecked)");
        System.out.println("      ArithmeticException");
        System.out.println("      NullPointerException");
        System.out.println("      IndexOutOfBoundsException");
        System.out.println("        ArrayIndexOutOfBoundsException");

        System.out.println("Example:");
        Class<?> c = ArithmeticException.class;
        while (c != null) {
            System.out.println(c.getSimpleName());
            c = c.getSuperclass();
        }
    }
}
