package middle.task.three;

public class Lada extends Car {
    public Lada(int mileage, int age) {
        super(mileage, age);
    }

    @Override
    public String brand() {
        return "Жигули";
    }

    @Override
    protected int coefficient() {
        return 1;
    }
}
