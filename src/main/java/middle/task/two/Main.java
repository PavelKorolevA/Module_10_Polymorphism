package middle.task.two;

public class Main {
    public static void main(String[] args) {
        new Payroll().printMonthlyPay(
                new Employee("Ирина", 50_000, 5_000),
                new Manager("Виктор", 80_000),
                new Cleaner("Людмила", 40_000)
        );
    }
}
