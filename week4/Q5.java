import java.io.FileReader;
import java.io.IOException;

public class Q5 {
    public static void main(String[] args) {
        try (FileReader fr = new FileReader("missing.txt")) {
            System.out.println("File opened");
        } catch (IOException e) {
            System.out.println("Checked exception: " + e.getMessage());
        }

        try {
            int[] a = new int[2];
            a[3] = 5;
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Unchecked exception: " + e.getMessage());
        }
    }
}
