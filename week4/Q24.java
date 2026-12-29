public class Q24 {
    public static void main(String[] args) {
        String[] data = {"10", "hello", "20"};
        int sum = 0;

        for (String item : data) {
            try {
                sum += Integer.parseInt(item);
            } catch (NumberFormatException e) {
                System.out.println("Skipping bad value: " + item);
            }
        }
        System.out.println("Sum = " + sum);
        System.out.println("Program finished normally");
    }
}
