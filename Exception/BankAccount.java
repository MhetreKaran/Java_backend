
public class BankAccount {

    private double balance = 10000;
    
    public void deposit(double amount) {
        try {
            balance += amount;
        } catch (Exception e) {
            throw new IllegalArgumentException("Deposit amount must be positive.");
        }
    }

    public void withdraw(double amount) {
        try {
            if (amount > 0 && amount <= balance) {
                balance -= amount;
                System.out.println("Withdrawn: " + amount);
            } else {
                throw new IllegalArgumentException("Invalid withdrawal amount.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void main(String []args){
        BankAccount account = new BankAccount();
        account.deposit(2000);
        account.withdraw(3000);
        account.withdraw(20000); // This will trigger an exception
        account.deposit(-500); // This will trigger an exception
        System.out.println("Final balance: " + account.balance);
    }
}
