package lesson02.task2;

public class Main {
    public static void main(String[] args) {
        BankAccount a = new BankAccount("1001", "Анна", 1000);
        BankAccount b = new BankAccount("1002", "Иван", 500);

        System.out.println(a);
        System.out.println(b);

        try {
            a.deposit(-100);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка пополнения: " + e.getMessage());
        }

        try {
            a.withdraw(-50);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка снятия (сумма <= 0): " + e.getMessage());
        } catch (InsufficientFundsException e) {
            System.out.println("Ошибка снятия: " + e.getMessage());
        }

        try {
            a.withdraw(5000);
        } catch (IllegalArgumentException | InsufficientFundsException e) {
            System.out.println("Ошибка снятия: " + e.getMessage());
        }

        System.out.println("До перевода: a=" + a.getBalance() + ", b=" + b.getBalance());
        try {
            a.transfer(b, 5000);
        } catch (InsufficientFundsException e) {
            System.out.println("Ошибка перевода: " + e.getMessage());
        }
        System.out.println("После неудачного перевода: a=" + a.getBalance()
                + ", b=" + b.getBalance());

        try {
            a.transfer(b, 200);
            System.out.println("Успешный перевод: a=" + a.getBalance()
                    + ", b=" + b.getBalance());
        } catch (InsufficientFundsException e) {
            System.out.println("Ошибка перевода: " + e.getMessage());
        }
    }
}