package middle.task.two;

public class Cleaner extends Employee {
    private static final long DEFAULT_BONUS = 3_000;

    public Cleaner(String name, long salary) {
        super(name, salary, DEFAULT_BONUS);
    }
}
