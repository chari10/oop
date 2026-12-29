public class Q20 {
    static void loadData() throws Exception {
        try {
            Integer.parseInt("abc");
        } catch (NumberFormatException cause) {
            throw new Exception("Could not load data", cause);
        }
    }

    public static void main(String[] args) {
        try {
            loadData();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            System.out.println("Cause: " + e.getCause());
        }
    }
}
