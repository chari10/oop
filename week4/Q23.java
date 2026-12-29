class InvalidNameException extends Exception {
    InvalidNameException(String message) {
        super(message);
    }
}

class InvalidMarksException extends Exception {
    InvalidMarksException(String message) {
        super(message);
    }
}

public class Q23 {
    static void register(String name, int marks)
            throws InvalidNameException, InvalidMarksException {
        if (name.isEmpty()) {
            throw new InvalidNameException("Name cannot be empty");
        }
        if (marks < 0 || marks > 100) {
            throw new InvalidMarksException("Marks must be 0 to 100");
        }
        System.out.println(name + " registered");
    }

    static void test(String name, int marks) {
        try {
            register(name, marks);
        } catch (InvalidNameException e) {
            System.out.println("Name error: " + e.getMessage());
        } catch (InvalidMarksException e) {
            System.out.println("Marks error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        test("Ram", 80);
        test("", 70);
        test("Sita", 150);
    }
}
