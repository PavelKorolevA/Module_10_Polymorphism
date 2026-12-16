package middle.task.three;

public class Porsche extends Car {
    public Porsche(int mileage, int age) {
        super(mileage, age);
    }

    @Override
    public String brand() {
        return "Porsche";
    }

    @Override
    protected int coefficient() {
        return 10;
    }
}
