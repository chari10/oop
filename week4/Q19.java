import java.util.Scanner;

public class Q19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("Enter a number: ");
            if (!sc.hasNextLine()) {
                break;
            }
            try {
                int n = Integer.parseInt(sc.nextLine().trim());
                System.out.println("You entered: " + n);
                break;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input, try again");
            }
        }
    }
}
