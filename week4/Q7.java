public class Q7 {
    public static void main(String[] args) {
        String[] inputs = {"5", "0", "abc"};

        for (String input : inputs) {
            try {
                int n = Integer.parseInt(input);
                System.out.println("100 / " + n + " = " + (100 / n));
            } catch (NumberFormatException e) {
                System.out.println("Not a number: " + input);
            } catch (ArithmeticException e) {
                System.out.println("Cannot divide by zero");
            } catch (Exception e) {
                System.out.println("Other error: " + e);
            }
        }
    }
}
