package solid.ocp;

public class PermanentEmployeeSalary implements SalaryCalculator {
    @Override
    public double calculateSalary(double baseSalary) {
        return baseSalary * 1.2;
    }
}
