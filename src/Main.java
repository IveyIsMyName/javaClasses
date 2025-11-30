
void main() {

    // Task 1
    Point point = new Point(10, 20);

    point.print();

    //Task 2
    Rectangle rect1 = new Rectangle(5, 10);
    Rectangle rect2 = new Rectangle();

    System.out.println(rect1.area());
    System.out.println(rect1.perimeter());

    System.out.println(rect2.area());
    System.out.println(rect2.perimeter());

    //Task 3
    BankAccount account1 = new BankAccount("Ivanov Ivan", 1000.0);
    account1.printInfo();

    account1.deposit(500.0);
    account1.withdraw(200.0);
    account1.printInfo();

    try {
        BankAccount invalidAccount = new BankAccount("", 100.0);
    } catch (IllegalArgumentException e) {
        System.out.println("Ошибка при создании счета: " + e.getMessage());
    }

    try {
        BankAccount negativeBalance = new BankAccount("Petrov", -100.0);
    } catch (IllegalArgumentException e) {
        System.out.println("Ошибка при создании счета: " + e.getMessage());
    }
}
