public class BankAccount {
    String owner;
    double balance;

    public BankAccount(String owner, double balance) {
        if (owner == null || owner.trim().isEmpty()) {
            throw new IllegalArgumentException("Имя владельца не может быть пустым");
        }
        if (balance < 0) {
            throw new IllegalArgumentException("Начальный баланс не может быть отрицательным");
        }

        this.owner = owner;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Сумма для внесения должна быть положительной");
        balance += amount;
        System.out.println("Внесено: " + amount + ". Новый баланс: " + balance);
    }

    public void withdraw(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Сумма для снятия должна быть положительной");
        if (amount > balance) throw new IllegalArgumentException("Недостаточно средств на счете");
        balance -= amount;
        System.out.println("Снято: " + amount + ". Новый баланс: " + balance);
    }

    public void printInfo(){
        System.out.println("Владелец: " + owner);
        System.out.println("Баланс: " + balance);
    }
}
