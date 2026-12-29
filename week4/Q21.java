import java.io.FileWriter;
import java.io.IOException;

public class Q21 {
    public static void main(String[] args) {
        FileWriter writer = null;
        try {
            writer = new FileWriter("output.txt");
            writer.write("Data saved");
            System.out.println("Data written to file");
        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        } finally {
            try {
                if (writer != null) {
                    writer.close();
                    System.out.println("File closed in finally");
                }
            } catch (IOException e) {
                System.out.println("Could not close file");
            }
        }
    }
}
