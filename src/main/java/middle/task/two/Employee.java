package middle.task.two;

public class Employee implements Payable {
    private final String name;
    private final long salary;
    private final long bonus;

    public Employee(String name, long salary, long bonus) {
        if (salary < 0 || bonus < 0) {
            throw new IllegalArgumentException("Зарплата и бонус должны быть неотрицательными.");
        }
        this.name = name;
        this.salary = salary;
        this.bonus = bonus;
    }

    @Override
    public final String getName() {
        return name;
    }

    @Override
    public final long monthlyPay() {
        return Math.addExact(salary, bonus);
    }
}
