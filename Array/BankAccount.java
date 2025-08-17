public class BankAccount {
    private String accountNumber;
    private String accountHolderName;
    private double balance;

    
    public BankAccount(String accountNumber, String accountHolderName) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = 0.0;
    }

    
    public void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    
    public void withdraw(double amount) {
        if (amount <= balance) {
            balance = balance - amount;
        } else {
            System.out.println("Insufficient funds");
        }
    }

   
    public double getBalance() {
        return balance;
    }

    
    public static void main(String[] args) {
        BankAccount account = new BankAccount("1234567890", "John Doe");
        account.deposit(1000);
        account.withdraw(500);
        System.out.println(account.getBalance());  

        account.withdraw(600);  
    }
}
