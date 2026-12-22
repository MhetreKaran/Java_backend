class BankAccount {
    private int accountNumber;
    private String accountHolderName;
    private double balance;

    public BankAccount(int accountNumber, String accountHolderName, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }

    public int getAccountNumber() {
        return accountNumber;
    }
    public String getAccountHolderName() {
        return accountHolderName;
    }
    public double getBalance() {
        return balance;
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Invalid withdrawal amount.");
        }
    }

    public void displayAccount() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Balance: " + balance);
    }
public static void main(String []args){
        BankAccount acc1 = new BankAccount(101,"Karan",25000);
        BankAccount acc2 = new BankAccount(102,"Rahul",35000);
        acc1.displayAccount();
        acc1.deposit(5000);
        System.out.println("Karan's updated balance "+acc1.getBalance());
        acc2.withdraw(10000);
        System.out.println("Rahul's updated balance "+acc2.getBalance());
        acc1.displayAccount();
        acc2.displayAccount();
        System.out.println("Karan's final account balance: "+acc1.getBalance());
        System.out.println("Rahul's final account balance: "+acc2.getBalance());
    }
}