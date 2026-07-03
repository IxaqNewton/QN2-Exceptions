public class Wallet {
    private double balance;
 
    public Wallet(double balance) {
        this.balance = balance;
    }
 
    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount > balance) {
            throw new InsufficientFundsException("Balance too low for this withdrawal");
        }
        balance -= amount;
    }
}

