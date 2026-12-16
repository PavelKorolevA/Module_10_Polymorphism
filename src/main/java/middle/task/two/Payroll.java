package middle.task.two;

public class Payroll {
    public void printMonthlyPay(Payable... members) {
        for (Payable member : members) {
            System.out.printf("%s — %d руб.%n", member.getName(), member.monthlyPay());
        }
    }
}
