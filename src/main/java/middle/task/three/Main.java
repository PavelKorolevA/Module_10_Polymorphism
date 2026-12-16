package middle.task.three;

import java.math.RoundingMode;

public class Main {
    public static void main(String[] args) {
        Car[] fleet = {new Lada(5_000, 12), new Bmw(4_000, 7), new Porsche(1_000, 2)};
        for (Car car : fleet) {
            System.out.printf("%s — %s руб. за час.%n",
                    car.brand(), car.rentalPrice(1).setScale(2, RoundingMode.HALF_UP).toPlainString());
        }
    }
}
