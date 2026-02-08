package solid.ocp;

public class InternEmployeeSalary implements SalaryCalculator {
    @Override
    public double calculateSalary(double baseSalary) {
        return baseSalary * 0.8;
    }
}
