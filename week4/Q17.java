class LowBalanceException extends Exception {
    LowBalanceException(String message) {
        super(message);
    }
}

public class Q17 {
    static void withdraw(int balance, int amount) throws LowBalanceException {
        if (amount > balance) {
            throw new LowBalanceException("Not enough balance");
        }
        System.out.println("Withdraw successful");
    }

    public static void main(String[] args) {
        try {
            withdraw(500, 1000);
        } catch (LowBalanceException e) {
            System.out.println("Checked: " + e.getMessage());
        }

        try {
            Integer.parseInt("xyz");
        } catch (NumberFormatException e) {
            System.out.println("Unchecked: " + e.getMessage());
        }
    }
}
