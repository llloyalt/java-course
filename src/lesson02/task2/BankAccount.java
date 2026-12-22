package lesson02.task2;

public class BankAccount {
    private final String number;
    private final String owner;
    private double balance;

    public BankAccount(String number, String owner, double balance) {
        this.number = number;
        this.owner = owner;
        this.balance = balance;
    }

    public String getNumber() {
        return number;
    }

    public String getOwner() {
        return owner;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Сумма должна быть больше нуля: " + amount);
        }
        balance += amount;
    }

    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Сумма должна быть больше нуля: " + amount);
        }
        if (amount > balance) {
            throw new InsufficientFundsException(
                    "Недостаточно средств: на счёте " + balance + ", запрошено " + amount);
        }
        balance -= amount;
    }

    public void transfer(BankAccount to, double amount)
            throws InsufficientFundsException {
        this.withdraw(amount);
        to.deposit(amount);
    }

    @Override
    public String toString() {
        return "BankAccount{number=" + number + ", owner=" + owner
                + ", balance=" + balance + "}";
    }
}