package middle.task.three;

public class Bmw extends Car {
    public Bmw(int mileage, int age) {
        super(mileage, age);
    }

    @Override
    public String brand() {
        return "BMW";
    }

    @Override
    protected int coefficient() {
        return 8;
    }
}
