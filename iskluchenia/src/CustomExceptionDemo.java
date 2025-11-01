// Пользовательское исключение для ошибок недостатка средств
class InsufficientFundsException extends Exception {
    private double currentBalance;
    private double requiredAmount;

    public InsufficientFundsException(String message, double currentBalance, double requiredAmount) {
        super(message);
        this.currentBalance = currentBalance;
        this.requiredAmount = requiredAmount;
    }

    public String getDetails() {
        return String.format("Баланс: %.2f, Необходимо: %.2f", currentBalance, requiredAmount);
    }
}

// Класс банковского счета
class BankAccount {
    private String accountNumber;
    private double balance;

    public BankAccount(String accountNumber, double initialBalance) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
    }

    // Метод, который может выбросить наше исключение
    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount > balance) {
            throw new InsufficientFundsException(
                    "Недостаточно средств", balance, amount);
        }
        balance -= amount;
        System.out.println("Снято: " + amount);
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Пополнено: " + amount);
    }

    public void printBalance() {
        System.out.printf("Баланс: %.2f%n", balance);
    }
}

// Демонстрационная программа
public class CustomExceptionDemo {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("123456", 1000.0);

        // Успешная операция
        try {
            account.withdraw(500.0);
        } catch (InsufficientFundsException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        // Операция с ошибкой
        try {
            account.withdraw(2000.0);
        } catch (InsufficientFundsException e) {
            System.out.println("Поймано исключение: " + e.getMessage());
            System.out.println("Детали: " + e.getDetails());
        }

        account.printBalance();
    }
}