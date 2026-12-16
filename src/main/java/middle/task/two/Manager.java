package middle.task.two;

public class Manager extends Employee {
    private static final long DEFAULT_BONUS = 15_000;

    public Manager(String name, long salary) {
        super(name, salary, DEFAULT_BONUS);
    }
}
