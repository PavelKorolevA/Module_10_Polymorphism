package middle.task.three;

import java.math.BigDecimal;

public abstract class Car {
    private static final int MAX_MILEAGE = 10_000;
    private static final int MAX_AGE = 20;
    private final int mileage;
    private final int age;

    protected Car(int mileage, int age) {
        if (mileage < 0 || mileage > MAX_MILEAGE || age < 0 || age > MAX_AGE) {
            throw new IllegalArgumentException("Возраст или пробег за пределами допустимых значений.");
        }
        this.mileage = mileage;
        this.age = age;
    }

    public abstract String brand();
    protected abstract int coefficient();

    public final BigDecimal rentalPrice(int hours) {
        if (hours <= 0) {
            throw new IllegalArgumentException("Время аренды должно быть положительным.");
        }
        long numerator = (long) (MAX_MILEAGE - mileage) * (MAX_AGE - age) * coefficient() * hours;
        return BigDecimal.valueOf(numerator, 3);
    }
}
