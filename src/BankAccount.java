public class BankAccount {
    //accountNumber, balance

    String accountNumber;
    double balance;
    public BankAccount(String accountNumber , double balance){
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    void deposit(double amount){
        System.out.println("your balance before " + balance);
        balance += amount;
        System.out.println("after add money : " + balance);
    }

    void withdraw(double amount){
        System.out.println("your balance before withdraw " + balance);
        balance -= amount;
        System.out.println("after add money : " + balance);
    }
}
